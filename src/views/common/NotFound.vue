<template>
  <div class="not-found-container">
    <h1>404</h1>
    <p>页面不存在</p>
    <el-button type="primary" @click="$router.push('/login')">返回首页</el-button>
  </div>
</template>

<style scoped>
.not-found-container {
  text-align: center;
  padding: 100px 0;
}
h1 {
  font-size: 80px;
  color: #909399;
}
p {
  font-size: 18px;
  margin: 20px 0;
}
</style>