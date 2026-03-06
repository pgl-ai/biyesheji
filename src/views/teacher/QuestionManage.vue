<template>
  <div class="page">
    <h3>教师 - 题目管理</h3>
    <el-button type="primary">发布题目</el-button>
    <el-table :data="list" border width="90%" style="margin-top:20px">
      <el-table-column prop="title" label="题目" />
      <el-table-column label="操作">
        <template #default>
          <el-button type="text">编辑</el-button>
          <el-button type="text">查看</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const list = ref([{ title:'Java选择题' }])
</script>