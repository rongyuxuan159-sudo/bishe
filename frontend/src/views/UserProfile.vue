<template>
  <div class="user-profile">
    <!-- 顶部导航栏 -->
    <header class="navbar">
      <div class="navbar-container">
        <div class="logo">
          <span>青少年心理健康</span>
        </div>
        <nav class="nav-menu">
          <ul>
            <li><router-link to="/">首页</router-link></li>
            <li><router-link to="/psychology-knowledge">心理科普</router-link></li>
            <li><router-link to="/scale-test">心理测试</router-link></li>
            <li><router-link to="/psychology-activity">心理活动</router-link></li>
            <li><router-link to="/appointment">预约咨询</router-link></li>
            <li><router-link to="/ai-assistant">AI助手</router-link></li>
          </ul>
        </nav>
        <div class="user-info">
          <span class="username">{{ userInfo.name || userInfo.username || '游客' }}</span>
          <div class="user-buttons" v-if="isLoggedIn">
            <el-button type="text" @click="goToProfile">个人中心</el-button>
            <el-button type="text" @click="handleLogout">退出登录</el-button>
          </div>
          <div class="user-buttons" v-else>
            <el-button type="text" @click="goToLogin">登录</el-button>
          </div>
        </div>
      </div>
    </header>

    <!-- 面包屑导航 -->
    <div class="breadcrumb">
      <div class="breadcrumb-container">
        <a href="/">首页</a>
        <span>/</span>
        <span class="current">个人中心</span>
      </div>
    </div>

    <div class="container">
      <h1>个人信息管理</h1>
      <el-card shadow="hover">
        <template #header>
          <div class="card-header">
            <span>个人资料</span>
          </div>
        </template>

        <el-form
          ref="formRef"
          :model="userForm"
          :rules="rules"
          label-width="100px"
          class="user-form"
        >
          <el-form-item label="用户名" prop="username">
            <el-input v-model="userForm.username" disabled />
          </el-form-item>

          <el-form-item label="姓名" prop="name">
            <el-input v-model="userForm.name" />
          </el-form-item>

          <el-form-item label="邮箱" prop="email">
            <el-input v-model="userForm.email" />
          </el-form-item>

          <el-form-item label="电话" prop="phone">
            <el-input v-model="userForm.phone" />
          </el-form-item>

          <el-form-item label="角色" prop="role">
            <el-input v-model="userForm.role" disabled />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="handleUpdate">更新信息</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </el-card>

      <el-card shadow="hover" class="mt-4">
        <template #header>
          <div class="card-header">
            <span>修改密码</span>
          </div>
        </template>

        <el-form
          ref="passwordFormRef"
          :model="passwordForm"
          :rules="passwordRules"
          label-width="100px"
          class="password-form"
        >
          <el-form-item label="旧密码" prop="oldPassword">
            <el-input
              v-model="passwordForm.oldPassword"
              type="password"
              show-password
            />
          </el-form-item>

          <el-form-item label="新密码" prop="newPassword">
            <el-input
              v-model="passwordForm.newPassword"
              type="password"
              show-password
            />
          </el-form-item>

          <el-form-item label="确认新密码" prop="confirmPassword">
            <el-input
              v-model="passwordForm.confirmPassword"
              type="password"
              show-password
            />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="handleChangePassword">修改密码</el-button>
            <el-button @click="resetPasswordForm">重置</el-button>
          </el-form-item>
        </el-form>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/user'
import { useRouter } from 'vue-router'
import request from '@/utils/request'

const userStore = useUserStore()
const router = useRouter()
const formRef = ref(null)
const passwordFormRef = ref(null)

const userInfo = computed(() => userStore.userInfo)
const isLoggedIn = computed(() => userStore.isLoggedIn)

const userForm = reactive({
  username: '',
  name: '',
  email: '',
  phone: '',
  role: ''
})

const rules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  email: [
    { required: true, message: '请输入邮箱', trigger: 'blur' },
    { type: 'email', message: '请输入正确的邮箱格式', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入电话', trigger: 'blur' }
  ]
}

const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const passwordRules = {
  oldPassword: [
    { required: true, message: '请输入旧密码', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认新密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== passwordForm.newPassword) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ]
}

// 获取当前用户信息
const getCurrentUser = async () => {
  try {
    const response = await request.get('/api/user/current')
    if (response.data.code === 200) {
      const user = response.data.data
      userForm.username = user.username
      userForm.name = user.name
      userForm.email = user.email
      userForm.phone = user.phone
      userForm.role = user.role
    } else {
      ElMessage.error('获取用户信息失败')
    }
  } catch (error) {
    console.error('获取用户信息失败:', error)
    ElMessage.error('获取用户信息失败')
  }
}

// 更新用户信息
const handleUpdate = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    
    const response = await request.put('/api/user/update', {
      name: userForm.name,
      email: userForm.email,
      phone: userForm.phone
    })
    
    if (response.data.code === 200) {
      ElMessage.success('更新成功')
    } else {
      ElMessage.error(response.data.message || '更新失败')
    }
  } catch (error) {
    console.error('更新失败:', error)
    ElMessage.error('更新失败，请稍后重试')
  }
}

// 修改密码
const handleChangePassword = async () => {
  if (!passwordFormRef.value) return
  
  try {
    await passwordFormRef.value.validate()
    
    const response = await request.put('/api/user/change-password', {
      oldPassword: passwordForm.oldPassword,
      newPassword: passwordForm.newPassword
    })
    
    if (response.data.code === 200) {
      ElMessage.success('密码修改成功')
      resetPasswordForm()
    } else {
      ElMessage.error(response.data.message || '密码修改失败')
    }
  } catch (error) {
    console.error('密码修改失败:', error)
    ElMessage.error('密码修改失败，请稍后重试')
  }
}

// 重置表单
const resetForm = () => {
  getCurrentUser()
}

// 重置密码表单
const resetPasswordForm = () => {
  passwordForm.oldPassword = ''
  passwordForm.newPassword = ''
  passwordForm.confirmPassword = ''
}

// 页面加载时获取用户信息
onMounted(() => {
  getCurrentUser()
})

// 跳转到个人中心
const goToProfile = () => {
  router.push('/user-profile')
}

// 退出登录
const handleLogout = () => {
  userStore.logout()
  ElMessage.success('退出登录成功')
  router.push('/')
}

// 跳转到登录页面
const goToLogin = () => {
  router.push('/login')
}
</script>

<style scoped>
.user-profile {
  min-height: 100vh;
  background-color: #f5f7fa;
  font-family: 'Microsoft YaHei', Arial, sans-serif;
}

/* 导航栏样式 */
.navbar {
  background-color: white;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 1000;
}

.navbar-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 60px;
}

.logo {
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  color: #409eff;
}

.nav-menu ul {
  display: flex;
  list-style: none;
  margin: 0;
  padding: 0;
}

.nav-menu li {
  margin-left: 30px;
}

.nav-menu a {
  text-decoration: none;
  color: #606266;
  font-size: 14px;
  transition: color 0.3s ease;
}

.nav-menu a:hover,
.nav-menu a.active {
  color: #409eff;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 10px;
}

.username {
  font-size: 14px;
  font-weight: 500;
}

.user-buttons {
  display: flex;
  gap: 10px;
}

/* 面包屑导航 */
.breadcrumb {
  background-color: white;
  padding: 10px 0;
  border-bottom: 1px solid #ebeef5;
}

.breadcrumb-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  font-size: 14px;
  color: #606266;
}

.breadcrumb-container a {
  text-decoration: none;
  color: #409eff;
  margin: 0 5px;
}

.breadcrumb-container span {
  margin: 0 5px;
}

.breadcrumb-container .current {
  color: #303133;
  font-weight: 500;
}

.container {
  max-width: 800px;
  margin: 20px auto;
  padding: 0 20px;
}

h1 {
  text-align: center;
  color: #333;
  margin-bottom: 40px;
  font-size: 2.5rem;
}

.card-header {
  font-size: 18px;
  font-weight: bold;
  color: #333;
}

.user-form,
.password-form {
  margin-top: 20px;
}

.mt-4 {
  margin-top: 20px;
}

@media (max-width: 768px) {
  .user-profile {
    padding: 20px 10px;
  }
  
  h1 {
    font-size: 2rem;
  }
}
</style>