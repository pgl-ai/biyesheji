import { defineStore } from 'pinia'
import { login as userLogin, getUserInfo } from '@/api/user'

/**
 * 用户状态管理（登录信息/Token/角色）
 */
export const useUserStore = defineStore('user', {
  state: () => ({
    userId: localStorage.getItem('userId') || '',
    username: localStorage.getItem('username') || '',
    realName: localStorage.getItem('realName') || '',
    token: localStorage.getItem('token') || '',
    role: localStorage.getItem('role') || '', // ROLE_STUDENT/ROLE_TEACHER/ROLE_ADMIN
    identifyType: localStorage.getItem('identifyType') || '' // 1/2/3
  }),
  actions: {
    // 登录
    async login(userInfo) {
      const res = await userLogin(userInfo)
      this.userId = res.userId + ''
      this.username = res.username
      this.realName = res.realName
      this.token = res.token
      this.identifyType = res.identifyType + ''
      // 根据身份类型设置角色
      if (this.identifyType === '1') {
        this.role = 'ROLE_STUDENT'
      } else if (this.identifyType === '2') {
        this.role = 'ROLE_TEACHER'
      } else if (this.identifyType === '3') {
        this.role = 'ROLE_ADMIN'
      }
      // 持久化到本地存储
      localStorage.setItem('userId', this.userId)
      localStorage.setItem('username', this.username)
      localStorage.setItem('realName', this.realName)
      localStorage.setItem('token', this.token)
      localStorage.setItem('role', this.role)
      localStorage.setItem('identifyType', this.identifyType)
    },
    // 退出登录
    logout() {
      // 清空状态
      this.$reset()
      // 清除本地存储
      localStorage.clear()
    },
    // 获取用户信息（刷新页面后恢复状态）
    async fetchUserInfo() {
      if (!this.token) return
      try {
        const res = await getUserInfo(this.userId)
        this.realName = res.realName
        this.identifyType = res.identifyType + ''
        localStorage.setItem('realName', this.realName)
        localStorage.setItem('identifyType', this.identifyType)
      } catch (error) {
        this.logout()
      }
    }
  }
})