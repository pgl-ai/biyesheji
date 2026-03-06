<template>
  <div>
    <el-card>
      <el-table :data="tableData" border style="width:100%;margin-top:20px">
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="username" label="用户" />
        <el-table-column prop="course" label="课程" />
        <el-table-column prop="progress" label="学习进度" />
        <el-table-column prop="time" label="学习时间" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const tableData = ref([
  { id:1, username:'student', course:'Vue3 入门', progress:'50%', time:'2026-03-06' },
  { id:2, username:'tom', course:'SpringBoot 实战', progress:'80%', time:'2026-03-05' }
])
</script>