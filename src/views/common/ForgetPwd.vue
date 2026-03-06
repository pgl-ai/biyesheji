<template>
  <div class="forget-pwd-container">
    <div class="forget-box">
      <div class="title">密码找回</div>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="form.username" placeholder="请输入注册账号"></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="realName">
          <el-input v-model="form.realName" placeholder="请输入真实姓名验证"></el-input>
        </el-form-item>
        <el-form-item label="用户类型" prop="userType">
          <el-select v-model="form.userType" placeholder="请选择用户类型">
            <el-option label="学生" value="1"></el-option>
            <el-option label="教师" value="2"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div class="btn-box">
        <el-button @click="backLogin">返回登录</el-button>
        <el-button type="primary" @click="submitFind">提交找回</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { forgetPwd } from '@/api/user'

const router = useRouter()
const formRef = ref(null)
const form = ref({
  username: '',
  realName: '',
  userType: ''
})
const rules = ref({
  username: [{ required: true, message: '请输入账号', trigger: 'blur' }],
  realName: [{ required: true, message: '请输入真实姓名', trigger: 'blur' }],
  userType: [{ required: true, message: '请选择用户类型', trigger: 'change' }]
})

// 提交找回
const submitFind = async () => {
  try {
    await formRef.value.validate()
    await forgetPwd(form.value)
    ElMessage.success('密码已重置为：123456，请登录后修改！')
    router.push('/login')
  } catch (e) {
    ElMessage.error('验证失败，请检查信息！')
  }
}

// 返回登录
const backLogin = () => {
  router.push('/login')
}
</script>

<style scoped>
.forget-pwd-container {
  width: 100vw;
  height: 100vh;
  background: #f5f7fa;
  display: flex;
  align-items: center;
  justify-content: center;
}
.forget-box {
  width: 420px;
  background: #fff;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 12px #00000010;
}
.title {
  text-align: center;
  font-size: 22px;
  font-weight: bold;
  margin-bottom: 25px;
  color: #1989fa;
}
.btn-box {
  display: flex;
  justify-content: space-between;
  margin-top: 20px;
}
</style>