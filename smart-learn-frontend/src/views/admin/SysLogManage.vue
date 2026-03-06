<template>
  <div class="sys-log">
    <el-page-header content="系统日志管理" />
    <el-card shadow="hover">
      <!-- 👉 把 click 改成 handleExportLog -->
      <el-button type="primary" icon="Download" @click="handleExportLog">导出日志</el-button>
      
      <el-table :data="logList" border style="width:100%;margin-top:20px">
        <el-table-column label="用户ID" prop="userId" width="80" />
        <el-table-column label="用户名" prop="username" width="120" />
        <el-table-column label="操作内容" prop="operation" />
        <el-table-column label="请求URL" prop="requestUrl" show-overflow-tooltip />
        <el-table-column label="请求方式" prop="requestMethod" width="80" />
        <el-table-column label="IP地址" prop="ip" width="120" />
        <el-table-column label="操作时间" prop="operateTime" width="200" />
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getLogList, exportLog } from '@/api/system'
import { ElMessage } from 'element-plus'

const logList = ref([])

const fetchList = async () => {
  const res = await getLogList()
  logList.value = res
}

// 👉 函数名保持 handleExportLog（不和导入的 exportLog 冲突）
const handleExportLog = async () => {
  try {
    await exportLog()
    ElMessage.success('导出成功')
  } catch (err) {
    ElMessage.error('导出失败')
  }
}

onMounted(() => fetchList())
</script>

<style scoped>
.sys-log { padding: 20px; }
</style>