<template>
  <div class="register-box">
    <h2>用户注册</h2>
    <el-form :model="registerForm" label-width="80px">
      <el-form-item label="账号" required>
        <el-input v-model="registerForm.username" placeholder="请输入账号" />
      </el-form-item>
      <el-form-item label="密码" required>
        <el-input v-model="registerForm.password" type="password" placeholder="请输入密码" />
      </el-form-item>
      <el-form-item label="确认密码" required>
        <el-input v-model="registerForm.confirmPwd" type="password" placeholder="请确认密码" />
      </el-form-item>
      <el-form-item label="角色">
        <el-radio-group v-model="registerForm.userType">
          <el-radio label="1">学生</el-radio>
          <el-radio label="2">教师</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleRegister">注册</el-button>
        <el-button @click="$router.push('/login')">返回登录</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import axios from 'axios'
import { ElMessage } from 'element-plus'
import { useRouter } from 'vue-router'
const router = useRouter()

// 注册表单（完全匹配你后端字段）
const registerForm = ref({
  username: '',
  password: '',
  confirmPwd: '',
  userType: '1'
})


const handleRegister = async () => {
  // 前端校验
  if (!registerForm.value.username || !registerForm.value.password) {
    ElMessage.warning('请填写完整信息')
    return
  }
  if (registerForm.value.password !== registerForm.value.confirmPwd) {
    ElMessage.error('两次输入的密码不一致')
    return
  }

  try {
    // 调用你已有的后端注册接口
    const { data } = await axios.post('/user/register', {
      username: registerForm.value.username,
      password: registerForm.value.password,
      userType: registerForm.value.userType
    })

    // 根据你后端统一返回格式判断
    if (data.code === 200 || data.success) {
      ElMessage.success('注册成功！账号已保存到数据库')
      router.push('/login')
    } else {
      ElMessage.error(data.msg || '注册失败')
    }
  } catch (err) {
    ElMessage.error('注册失败，请检查后端服务是否启动')
    console.error(err)
  }
}
</script>

<style scoped>
.register-box {
  max-width: 440px;
  margin: 80px auto;
  padding: 30px;
  border: 1px solid #eee;
  border-radius: 8px;
}
</style>