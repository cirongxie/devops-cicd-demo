<template>
  <div class="container">
    <h1>📋 待办事项管理(CI/CD 演示)</h1>
    <p class="tip">后端地址:http://localhost:8080/api/todos</p>

    <!-- 新增 -->
    <div class="add-row">
      <input v-model="newTitle" placeholder="输入新的待办事项..." @keyup.enter="addTodo" />
      <button @click="addTodo">添加</button>
    </div>

    <!-- 列表 -->
    <ul class="todo-list">
      <li v-for="todo in todos" :key="todo.id" :class="{ done: todo.done }">
        <input type="checkbox" :checked="todo.done" @change="toggle(todo.id)" />
        <span>{{ todo.title }}</span>
        <button class="del" @click="remove(todo.id)">删除</button>
      </li>
    </ul>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const todos = ref([])
const newTitle = ref('')

// 加载列表
async function load() {
  const res = await axios.get('/api/todos')
  todos.value = res.data
}

// 新增
async function addTodo() {
  if (!newTitle.value.trim()) return
  await axios.post('/api/todos', { title: newTitle.value })
  newTitle.value = ''
  load()
}

// 切换完成状态
async function toggle(id) {
  await axios.put(`/api/todos/${id}/toggle`)
  load()
}

// 删除
async function remove(id) {
  await axios.delete(`/api/todos/${id}`)
  load()
}

onMounted(load)
</script>

<style scoped>
.container {
  max-width: 600px;
  margin: 40px auto;
  font-family: 'Microsoft YaHei', sans-serif;
}
h1 { font-size: 22px; color: #333; }
.tip { color: #999; font-size: 13px; margin-bottom: 20px; }
.add-row { display: flex; gap: 8px; margin-bottom: 20px; }
.add-row input {
  flex: 1; padding: 8px 12px;
  border: 1px solid #ddd; border-radius: 4px; font-size: 14px;
}
.add-row button {
  padding: 8px 20px; background: #409eff; color: #fff;
  border: none; border-radius: 4px; cursor: pointer;
}
.todo-list { list-style: none; padding: 0; }
.todo-list li {
  display: flex; align-items: center; gap: 10px;
  padding: 10px; border-bottom: 1px solid #eee;
}
.todo-list li.done span { text-decoration: line-through; color: #aaa; }
.del {
  margin-left: auto; background: none; border: none;
  color: #f56c6c; cursor: pointer; font-size: 13px;
}
</style>
