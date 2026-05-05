import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import request from '@/utils/request'

export const useUserStore = defineStore('user', () => {
  // State
  const token = ref(localStorage.getItem('token') || '')
  const userInfo = ref(JSON.parse(localStorage.getItem('userInfo') || '{}'))
  const isTokenValid = ref(!!token.value)

  // Getters
  const isLoggedIn = computed(() => isTokenValid.value && !!token.value)
  const userRole = computed(() => userInfo.value?.role || '')
  const isStudent = computed(() => userRole.value === 'STUDENT')
  const isTeacher = computed(() => userRole.value === 'TEACHER')
  const isAdmin = computed(() => userRole.value === 'ADMIN')

  // Actions
  const setToken = (newToken) => {
    token.value = newToken
    isTokenValid.value = true
    localStorage.setItem('token', newToken)
  }

  const setUserInfo = (info) => {
    userInfo.value = info
    localStorage.setItem('userInfo', JSON.stringify(info))
  }

  const logout = () => {
    token.value = ''
    userInfo.value = {}
    isTokenValid.value = false
    localStorage.removeItem('token')
    localStorage.removeItem('userInfo')
  }

  const validateToken = async () => {
    if (!token.value) {
      isTokenValid.value = false
      return false
    }
    try {
      const response = await request.get('/api/auth/validate')
      if (response.data.code === 200) {
        isTokenValid.value = true
        return true
      } else {
        isTokenValid.value = false
        logout()
        return false
      }
    } catch (error) {
      isTokenValid.value = false
      logout()
      return false
    }
  }

  // 初始化时验证token
  const initAuth = async () => {
    if (token.value) {
      await validateToken()
    }
  }

  return {
    token,
    userInfo,
    isLoggedIn,
    userRole,
    isStudent,
    isTeacher,
    isAdmin,
    setToken,
    setUserInfo,
    logout,
    validateToken,
    initAuth
  }
})
