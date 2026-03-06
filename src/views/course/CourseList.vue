<template>
  <div>
    <el-card>
      <el-button type="primary">添加课程</el-button>
      <el-table :data="tableData" border style="width:100%;margin-top:20px">
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="name" label="课程名称" />
        <el-table-column prop="teacher" label="讲师" />
        <el-table-column prop="time" label="时长(分钟)" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button>编辑</el-button>
            <el-button type="danger">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const tableData = ref([
  { id:1, name:'Vue3 入门', teacher:'张老师', time:120 },
  { id:2, name:'SpringBoot 实战', teacher:'李老师', time:180 }
])
</script>