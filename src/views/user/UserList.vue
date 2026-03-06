<template>
  <div>
    <el-card>
      <el-button type="primary" @click="add">新增用户</el-button>
      <el-table :data="tableData" border style="width:100%;margin-top:20px">
        <el-table-column prop="id" label="ID" />
        <el-table-column prop="username" label="账号" />
        <el-table-column prop="name" label="姓名" />
        <el-table-column prop="role" label="角色" />
        <el-table-column label="操作">
          <template #default="scope">
            <el-button @click="edit(scope.row)">编辑</el-button>
            <el-button type="danger" @click="del(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
const tableData = ref([
  { id:1, username:'admin', name:'管理员', role:'admin' },
  { id:2, username:'student', name:'学生', role:'user' }
])
const add = () => ElMessage.success('新增功能待对接接口')
const edit = () => ElMessage.success('编辑功能待对接接口')
const del = () => ElMessage.success('删除功能待对接接口')
</script>