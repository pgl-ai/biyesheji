import { createRouter, createWebHistory } from 'vue-router'
import Layout from '@/views/Layout.vue'
import Login from '@/views/Login.vue'

const routes = [
  { path: '/login', component: Login },
  {
    path: '/',
    component: Layout,
    redirect: '/home',
    children: [
      { path: 'home', component: () => import('@/views/Home.vue') },
      { path: 'user/list', component: () => import('@/views/user/UserList.vue') },
      { path: 'course/list', component: () => import('@/views/course/CourseList.vue') },
      { path: 'study/record', component: () => import('@/views/study/StudyRecord.vue') }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 登录拦截
router.beforeEach((to, from, next) => {
  const token = localStorage.getItem('token')
  if (to.path !== '/login' && !token) next('/login')
  else next()
})

export default router