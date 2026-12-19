# ============================================================
# 多阶段构建 Dockerfile
# 阶段1:构建前端
# 阶段2:构建后端,并把前端 dist 嵌入后端 jar
# 阶段3:运行时镜像(只保留 JRE,体积最小)
# ============================================================

# ---------- 阶段1:构建前端 ----------
FROM node:20-alpine AS frontend-builder
WORKDIR /build/frontend
COPY frontend/package.json frontend/package-lock.json* ./
RUN npm install --registry=https://registry.npmmirror.com
COPY frontend/ ./
RUN npm run build
# 构建产物在 /build/frontend/dist

# ---------- 阶段2:构建后端 ----------
FROM maven:3.9-eclipse-temurin-17 AS backend-builder
WORKDIR /build/backend
COPY backend/pom.xml ./
RUN mvn dependency:go-offline -B
COPY backend/src ./src
# 把前端静态资源塞进 SpringBoot 的 static 目录,一个 jar 同时托管前后端
COPY --from=frontend-builder /build/frontend/dist ./src/main/resources/static
RUN mvn package -DskipTests -B

# ---------- 阶段3:运行时 ----------
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=backend-builder /build/backend/target/devops-cicd-demo-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
