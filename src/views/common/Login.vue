<template>
  <div class="login-container">
    <el-card class="login-box">
      <h2 class="title">智能学习系统</h2>
      <el-form v-model="form" label-width="80px">
        <el-form-item label="账号">
          <el-input v-model="form.username" placeholder="请输入账号" />
        </el-form-item>
        <el-form-item label="密码">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="login" class="btn">登录</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
const router = useRouter()
const form = ref({ username: '', password: '' })

const login = () => {
  // 模拟登录
  if (!form.value.username || !form.value.password) {
    ElMessage.warning('请输入账号密码')
    return
  }
  localStorage.setItem('token', 'smart-learn-token')
  ElMessage.success('登录成功')
  router.push('/home')
}
</script>

<style scoped>
.login-container { display: flex; justify-content: center; align-items: center; height: 100vh; background: #f5f5f5; }
.login-box { width: 400px; padding: 20px; }
.title { text-align: center; margin-bottom: 20px; }
.btn { width: 100%; }
</style>