<!-- src/App.vue -->
<template>
  <!-- 路由出口，所有页面都在这里渲染 -->
  <router-view />
</template>

<script setup>
// 这里可以是空的
</script>

<style>
/* 全局样式重置 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
body {
  font-family: 'Microsoft YaHei', sans-serif;
  background-color: #f5f7fa;
}
#app {
  width: 100%;
  min-height: 100vh;
}
</style>