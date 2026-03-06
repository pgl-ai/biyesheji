<template>
  <div class="resource-search">
    <el-page-header content="学习资源检索" />
    <el-card shadow="hover">
      <el-form :model="searchForm" inline @keyup.enter="fetchList">
        <el-form-item label="关键词">
          <el-input v-model="searchForm.keyword" placeholder="搜索标题/标签" style="width: 250px"></el-input>
        </el-form-item>
        <el-form-item label="资源类型">
          <el-select v-model="searchForm.resourceType" placeholder="全部类型">
            <el-option label="文档" value="1"></el-option>
            <el-option label="视频" value="2"></el-option>
            <el-option label="课件" value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="标签筛选">
          <el-select v-model="searchForm.tags" multiple placeholder="多选标签">
            <el-option label="Java" value="Java"></el-option>
            <el-option label="Vue3" value="Vue3"></el-option>
            <el-option label="MySQL" value="MySQL"></el-option>
            <el-option label="SpringBoot" value="SpringBoot"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="排序">
          <el-select v-model="searchForm.sortField">
            <el-option label="浏览量降序" value="view_count"></el-option>
            <el-option label="收藏量降序" value="collect_count"></el-option>
            <el-option label="最新发布" value="create_time"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="fetchList">搜索</el-button>
        </el-form-item>
      </el-form>

      <el-table :data="list" border style="width: 100%;margin-top:20px">
        <el-table-column label="标题" prop="title" />
        <el-table-column label="类型" prop="resourceType">
          <template #default="scope">
            {{ scope.row.resourceType ==1 ? '文档' : scope.row.resourceType==2?'视频':'课件' }}
          </template>
        </el-table-column>
        <el-table-column label="标签" prop="tags" />
        <el-table-column label="浏览量" prop="viewCount" />
        <el-table-column label="收藏量" prop="collectCount" />
        <el-table-column label="发布时间" prop="createTime" width="180" />
        <el-table-column label="操作" width="150">
          <el-button type="text" @click="collect(row.resourceId)">收藏</el-button>
          <el-button type="primary" @click="download(row.resourceId)">下载</el-button>
        </el-table-column>
      </el-table>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { searchResource, collectResource } from '@/api/resource'
import { ElMessage } from 'element-plus'

const searchForm = ref({
  keyword: '',
  resourceType: '',
  tags: [],
  sortField: 'view_count'
})
const list = ref([])

const fetchList = async () => {
  const res = await searchResource(searchForm.value)
  list.value = res
}

const collect = async (id) => {
  await collectResource(id)
  ElMessage.success('收藏成功')
}

const download = (id) => {
  ElMessage.success('开始下载')
}

onMounted(() => fetchList())
</script>

<style scoped>
.resource-search { padding: 20px; }
</style>