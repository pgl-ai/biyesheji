<template>
  <div class="login-container">
    <div class="login-box">
      <div class="login-title">智能学习辅助系统</div>
      <el-form :model="loginForm" :rules="loginRules" ref="loginRef" label-width="80px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="loginForm.username" placeholder="请输入账号"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="loginForm.password" type="password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item label="用户类型" prop="userType">
          <el-select v-model="loginForm.userType" placeholder="请选择用户类型">
            <el-option label="学生" value="1"></el-option>
            <el-option label="教师" value="2"></el-option>
            <el-option label="管理员" value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleLogin" class="login-btn">登录</el-button>
          <el-button type="text" @click="goToRegister">注册账号</el-button>
          <el-button type="text" @click="goToForgetPwd">忘记密码</el-button>
        </el-form-item>
      </el-form>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/stores/user'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()
const loginRef = ref(null)

// 登录表单
const loginForm = ref({
  username: '',
  password: '',
  userType: '3'
})

// 表单校验规则
const loginRules = ref({
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  userType: [{ required: true, message: '请选择用户类型', trigger: 'change' }]
})

// 登录提交（修复错误提示）
const handleLogin = async () => {
  try {
    await loginRef.value.validate()
    await userStore.login(loginForm.value)
    ElMessage.success('登录成功')
    // 根据用户类型跳转到对应首页
    if (loginForm.value.userType === '1') {
      router.push('/student/smart-practice')
    } else if (loginForm.value.userType === '2') {
      router.push('/teacher/question-manage')
    } else if (loginForm.value.userType === '3') {
      router.push('/admin/user-manage')
    }
  } catch (error) {
    // 修复错误提示
    ElMessage.error('登录失败：账号或密码错误/后端未启动')
    console.error(error)
  }
}

// 跳转到注册页
const goToRegister = () => {
  router.push('/register')
}

// 跳转到忘记密码页
const goToForgetPwd = () => {
  ElMessage.info('请联系管理员重置密码')
}
</script>

<style scoped>
.login-container {
  width: 100vw;
  height: 100vh;
  background-color: #f5f5f5;
  display: flex;
  justify-content: center;
  align-items: center;
}

.login-box {
  width: 400px;
  background-color: #fff;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.login-title {
  text-align: center;
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #1989fa;
}

.login-btn {
  width: 100%;
}
</style>