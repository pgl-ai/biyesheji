<template>
  <div class="learn-data">
    <el-page-header content="我的学情分析" />
    <div class="data-cards">
      <el-card v-for="item in cards" :key="item.label" class="card">
        <div class="label">{{ item.label }}</div>
        <div class="value">{{ item.value }}</div>
      </el-card>
    </div>

    <el-row :gutter="20">
      <el-col :span="12">
        <el-card shadow="hover" class="chart-box">
          <div class="title">近7天学习时长</div>
          <div ref="durationChart" style="width:100%;height:300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="hover" class="chart-box">
          <div class="title">知识点掌握程度</div>
          <div ref="masteryChart" style="width:100%;height:300px"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import * as echarts from 'echarts'
import { useUserStore } from '@/stores/user'
import { getStudentLearnData } from '@/api/learnData'

const userStore = useUserStore()
const durationChart = ref(null)
const masteryChart = ref(null)
let dChart, mChart

const cards = ref([
  { label: '总答题数', value: 0 },
  { label: '正确率', value: '0%' },
  { label: '学习时长', value: '0分钟' },
  { label: '掌握知识点', value: 0 }
])

const initChart = async () => {
  const data = await getStudentLearnData(userStore.userId)
  cards.value = [
    { label: '总答题数', value: data.totalQuestion },
    { label: '正确率', value: data.correctRate + '%' },
    { label: '学习时长', value: data.totalDuration + '分钟' },
    { label: '掌握知识点', value: data.masterKpCount }
  ]

  dChart = echarts.init(durationChart.value)
  dChart.setOption({
    xAxis: { data: ['1日', '2日', '3日', '4日', '5日', '6日', '7日'] },
    yAxis: {},
    series: [{ type: 'bar', data: data.durationList }]
  })

  mChart = echarts.init(masteryChart.value)
  mChart.setOption({
    tooltip: { trigger: 'item' },
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],
      data: data.kpMasteryList
    }]
  })
}

onMounted(() => initChart())
onUnmounted(() => {
  dChart?.dispose()
  mChart?.dispose()
})
</script>

<style scoped>
.learn-data { padding: 20px; }
.data-cards { display: flex; gap: 20px; margin-bottom: 20px; }
.card { flex:1; padding:20px; text-align:center; }
.label { font-size:14px; color:#666; }
.value { font-size:24px; font-weight:bold; margin-top:10px; color:#1989fa; }
.chart-box { margin-top:20px; }
.title { font-size:16px; font-weight:bold; margin-bottom:10px; }
</style>