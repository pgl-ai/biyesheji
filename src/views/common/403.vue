<template>
  <div class="forbidden-container">
    <h1>403</h1>
    <p>你没有权限访问该页面</p>
    <el-button type="primary" @click="$router.back()">返回上一页</el-button>
  </div>
</template>

<style scoped>
.forbidden-container {
  text-align: center;
  padding: 100px 0;
}
h1 {
  font-size: 80px;
  color: #f56c6c;
}
p {
  font-size: 18px;
  margin: 20px 0;
}
</style>