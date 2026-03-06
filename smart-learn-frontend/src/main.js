import { createApp } from 'vue'
import { createPinia } from 'pinia'
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

// 导入已经创建好的路由
import router from './router'
import App from './App.vue'
import axios from './utils/request'

const app = createApp(App)
const pinia = createPinia()

// 注册图标
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

// 全局挂载
app.config.globalProperties.$axios = axios

// 使用插件
app.use(pinia)
app.use(router)
app.use(ElementPlus)

app.mount('#app')