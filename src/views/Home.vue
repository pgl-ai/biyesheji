<template>
  <div>
    <h3>工作台</h3>
    <el-row :gutter="20" class="mt20">
      <el-col :span="6">
        <el-card class="box">总用户：128</el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="box">总课程：42</el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="box">学习时长：328h</el-card>
      </el-col>
      <el-col :span="6">
        <el-card class="box">今日学习：12人</el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.mt20 { margin-top:20px; }
.box { text-align:center; padding:20px 0; }
</style>