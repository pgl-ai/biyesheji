<template>
  <el-container style="height:100vh">
    <el-aside width="200px" style="background:#2f4050">
      <el-menu router active-text-color="#ffd04b" background-color="#2f4050" text-color="#fff">
        <el-menu-item index="/home">首页</el-menu-item>
        <el-sub-menu title="用户管理">
          <el-menu-item index="/user/list">用户列表</el-menu-item>
        </el-sub-menu>
        <el-sub-menu title="课程管理">
          <el-menu-item index="/course/list">课程列表</el-menu-item>
        </el-sub-menu>
        <el-sub-menu title="学习管理">
          <el-menu-item index="/study/record">学习记录</el-menu-item>
        </el-sub-menu>
        <el-menu-item @click="logout">退出登录</el-menu-item>
      </el-menu>
    </el-aside>
    
    <el-container>
      <el-header style="background:#fff;border-bottom:1px solid #e6e6e6">欢迎使用智能学习系统</el-header>
      <el-main><router-view /></el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
const router = useRouter()
const logout = () => {
  localStorage.clear()
  ElMessage.success('退出成功')
  router.push('/login')
}
</script>