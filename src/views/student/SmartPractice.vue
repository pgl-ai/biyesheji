<template>
  <div class="page">
    <h3>学生 - 智能练习</h3>
    <el-card style="width:90%;margin:20px 0">
      <div>当前练习：Java基础</div>
      <el-button type="primary" style="margin-top:10px">开始做题</el-button>
    </el-card>
    <el-table :data="history" border width="90%">
      <el-table-column prop="name" label="练习记录" />
      <el-table-column prop="score" label="得分" />
    </el-table>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const history = ref([{ name:'Java入门', score:'90' }])
</script>