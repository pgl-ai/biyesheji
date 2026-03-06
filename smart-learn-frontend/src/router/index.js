import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
  { path: '/', redirect: '/login' },
  { path: '/login', component: () => import('@/views/common/Login.vue') },
  { path: '/register', component: () => import('@/views/common/Register.vue') },

  // 管理员
  { path: '/admin/user-manage', component: () => import('@/views/admin/UserManage.vue') },
  
  // 教师
  { path: '/teacher/question-manage', component: () => import('@/views/teacher/QuestionManage.vue') },
  
  // 学生
  { path: '/student/smart-practice', component: () => import('@/views/student/SmartPractice.vue') },

  { path: '/:pathMatch(.*)*', component: () => import('@/views/common/NotFound.vue') }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

export default router