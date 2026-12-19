-- 启动时自动插入的测试数据(答辩演示就是这几条)
INSERT INTO todo (id, title, done) VALUES
  (1, '完成课程设计报告', true),
  (2, '录制答辩演示视频', false),
  (3, '给流水线加个测试阶段', false),
  (4, '把镜像推到 GHCR', false),
  (5, 'docker run 启动容器验证', false);
