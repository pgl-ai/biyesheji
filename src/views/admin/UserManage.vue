<template>
  <div class="page">
    <h3>管理员 - 用户管理</h3>
    <el-button type="primary">新增用户</el-button>
    <el-table :data="tableData" border style="width:90%;margin-top:20px;">
      <el-table-column prop="id" label="ID" />
      <el-table-column prop="username" label="账号" />
      <el-table-column prop="role" label="角色" />
      <el-table-column label="操作">
        <template #default><el-button type="text">编辑</el-button><el-button type="text" danger>删除</el-button></template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const tableData = ref([{ id:1, username:'admin', role:'管理员' }])
</script>