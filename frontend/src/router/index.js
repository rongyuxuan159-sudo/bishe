import { createRouter, createWebHistory } from 'vue-router'
import AdminHome from '@/views/admin/AdminHome.vue'
import TeacherHome from '@/views/teacher/TeacherHome.vue'
import StudentHome from '@/views/student/StudentHome.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('@/views/Home.vue')
  },
  {
    path: '/scale-test',
    name: 'ScaleSelection',
    component: () => import('../views/ScaleSelection.vue')
  },
  {
    path: '/scale-test/:type',
    name: 'ScaleTest',
    component: () => import('../views/ScaleTest.vue')
  },
  {
    path: '/high-risk-list',
    name: 'HighRiskList',
    component: () => import('@/views/HighRiskList.vue'),
    meta: {
      requiresAuth: true,
      roles: ['TEACHER', 'ADMIN']
    }
  },
  {
    path: '/psychology-knowledge',
    name: 'PsychologyKnowledge',
    component: () => import('@/views/PsychologyKnowledge.vue')
  },
  {
    path: '/psychology-activity',
    name: 'PsychologyActivity',
    component: () => import('@/views/PsychologyActivity.vue')
  },
  {
    path: '/culture-news',
    name: 'CultureNews',
    component: () => import('@/views/CultureNews.vue')
  },
  {
    path: '/appointment',
    name: 'Appointment',
    component: () => import('@/views/Appointment.vue')
  },
  {
    path: '/ai-assistant',
    name: 'AIAssistant',
    component: () => import('@/views/AIAssistant.vue')
  },
  {
    path: '/user-profile',
    name: 'UserProfile',
    component: () => import('@/views/UserProfile.vue'),
    meta: {
      requiresAuth: true
    }
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/Login.vue')
  },
  {
    path: '/admin',
    name: 'AdminHome',
    component: AdminHome,
    meta: {
      requiresAuth: true,
      roles: ['ADMIN']
    }
  },
  {
    path: '/teacher',
    name: 'TeacherHome',
    component: TeacherHome,
    meta: {
      requiresAuth: true,
      roles: ['TEACHER']
    }
  },
  {
    path: '/student',
    name: 'StudentHome',
    component: StudentHome,
    meta: {
      requiresAuth: true,
      roles: ['STUDENT']
    }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫 (仅对需要认证的路由生效)
import { useUserStore } from '@/store/user'

router.beforeEach(async (to, from, next) => {
  const userStore = useUserStore()
  
  // 验证token有效性
  if (userStore.token) {
    await userStore.validateToken()
  }
  
  // 检查路由是否需要认证
  if (to.matched.some(record => record.meta.requiresAuth)) {
    // 检查用户是否已登录
    if (!userStore.isLoggedIn) {
      // 未登录，重定向到登录页面
      next({ name: 'Login' })
    } else {
      // 检查是否需要特定角色
      if (to.meta.roles && to.meta.roles.length > 0) {
        // 检查用户角色是否匹配
        if (to.meta.roles.includes(userStore.userRole)) {
          next()
        } else {
          // 角色不匹配，重定向到首页
          next({ name: 'Home' })
        }
      } else {
        // 不需要特定角色，直接通过
        next()
      }
    }
  } else {
    // 不需要认证的路由，直接通过
    next()
  }
})

export default router
