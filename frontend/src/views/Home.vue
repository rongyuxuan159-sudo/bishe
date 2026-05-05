<template>
  <div class="home-container">
    <!-- 顶部导航栏 -->
    <header class="navbar">
      <div class="navbar-container">
        <div class="logo">
          <span>青少年心理健康</span>
        </div>
        <nav class="nav-menu">
          <ul>
            <li><router-link to="/" class="active">首页</router-link></li>
            <li><router-link to="/psychology-knowledge">心理科普</router-link></li>
            <li><router-link to="/scale-test">心理测试</router-link></li>
            <li><router-link to="/psychology-activity">心理活动</router-link></li>
            <li><router-link to="/appointment">预约咨询</router-link></li>
            <li><router-link to="/ai-assistant">AI助手</router-link></li>
            <li v-if="isLoggedIn"><router-link to="/user-profile">个人中心</router-link></li>
          </ul>
        </nav>
        <div class="user-info" v-if="isLoggedIn">
          <span class="username">{{ userInfo.name || userInfo.username }}</span>
          <div class="user-buttons">
            <el-button type="text" @click="handleUserMenu('profile')">个人中心</el-button>
            <el-button type="text" @click="handleUserMenu('logout')">退出登录</el-button>
          </div>
        </div>
        <div class="user-info" v-else>
          <div class="user-buttons">
            <el-button type="text" @click="handleUserMenu('login')">登录</el-button>
            <el-button type="text" @click="handleUserMenu('register')">注册</el-button>
          </div>
        </div>
      </div>
    </header>

    <!-- 横幅区域 -->
    <section class="banner">
      <div class="banner-container">
        <div class="banner-content">
          <h2>每日心理小贴士</h2>
          <p>保持积极心态，拥抱美好生活</p>
        </div>
        <div class="banner-image">
          <img src="https://picsum.photos/800/450" alt="心理小贴士">
        </div>
      </div>
    </section>

    <!-- 功能卡片区域 -->
    <section class="features">
      <div class="features-container">
        <div class="feature-grid">
            <div class="feature-card" @click="goToPsychologyKnowledge">
              <div class="feature-icon green">
                <span>📚</span>
              </div>
              <h3>心理科普</h3>
            </div>
            <div class="feature-card" @click="goToScaleTest">
              <div class="feature-icon blue">
                <span>📋</span>
              </div>
              <h3>心理测试</h3>
            </div>
            <div class="feature-card" @click="goToPsychologyActivity">
              <div class="feature-icon yellow">
                <span>👥</span>
              </div>
              <h3>心理活动</h3>
            </div>
            <div class="feature-card" @click="goToAIAssistant">
              <div class="feature-icon purple">
                <span>🤖</span>
              </div>
              <h3>AI助手</h3>
            </div>
            <div class="feature-card">
              <div class="feature-icon orange">
                <span>💬</span>
              </div>
              <h3>意见反馈</h3>
            </div>
            <div class="feature-card" @click="goToCultureNews">
              <div class="feature-icon red">
                <span>🔔</span>
              </div>
              <h3>通知公告</h3>
            </div>
          </div>
      </div>
    </section>

    <!-- 热门科普区域 -->
    <section class="popular-science">
      <div class="popular-container">
        <h2 class="section-title">
          <span>⭐</span>
          热门科普
        </h2>
        <div class="science-grid">
          <div class="science-card">
            <img src="https://picsum.photos/400/300?random=1" alt="情绪认知">
            <h3>情绪认知</h3>
          </div>
          <div class="science-card">
            <img src="https://picsum.photos/400/300?random=2" alt="情绪管理">
            <h3>情绪管理</h3>
          </div>
          <div class="science-card">
            <img src="https://picsum.photos/400/300?random=3" alt="社交技巧">
            <h3>社交技巧</h3>
          </div>
          <div class="science-card">
            <img src="https://picsum.photos/400/300?random=4" alt="压力缓解">
            <h3>压力缓解</h3>
          </div>
        </div>
      </div>
    </section>

    <!-- 底部信息 -->
    <footer class="footer">
      <div class="footer-container">
        <p>© 2026 青少年心理健康平台 版权所有</p>
      </div>
    </footer>

    <!-- 登录对话框 -->
    <el-dialog
      v-model="loginDialogVisible"
      title="登录"
      width="400px"
    >
      <el-form
        :model="loginForm"
        :rules="loginRules"
        label-width="80px"
      >
        <el-form-item label="用户名" prop="username">
          <el-input
            v-model="loginForm.username"
            placeholder="请输入用户名"
          />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="loginForm.password"
            type="password"
            placeholder="请输入密码"
            show-password
          />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            :loading="loginLoading"
            @click="handleLogin"
            style="width: 100%"
          >
            登录
          </el-button>
        </el-form-item>
      </el-form>
    </el-dialog>

    <!-- 注册对话框 -->
    <el-dialog
      v-model="registerDialogVisible"
      title="注册"
      width="400px"
    >
      <el-form
        :model="registerForm"
        :rules="registerRules"
        label-width="80px"
      >
        <el-form-item label="用户名" prop="username">
          <el-input
            v-model="registerForm.username"
            placeholder="请输入用户名"
          />
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input
            v-model="registerForm.password"
            type="password"
            placeholder="请输入密码"
            show-password
          />
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input
            v-model="registerForm.confirmPassword"
            type="password"
            placeholder="请确认密码"
            show-password
          />
        </el-form-item>
        <el-form-item label="姓名" prop="name">
          <el-input
            v-model="registerForm.name"
            placeholder="请输入姓名"
          />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input
            v-model="registerForm.email"
            placeholder="请输入邮箱"
          />
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input
            v-model="registerForm.phone"
            placeholder="请输入电话"
          />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            :loading="registerLoading"
            @click="handleRegister"
            style="width: 100%"
          >
            注册
          </el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'
import { ArrowDown } from '@element-plus/icons-vue'
import { ElMessage, ElDialog, ElForm, ElFormItem, ElInput, ElButton, ElTabs, ElTabPane, ElIcon } from 'element-plus'
import { ref, reactive, computed } from 'vue'
import request from '@/utils/request'

const router = useRouter()
const userStore = useUserStore()

const isLoggedIn = computed(() => userStore.isLoggedIn)
const userInfo = computed(() => userStore.userInfo)

// 登录和注册对话框
const loginDialogVisible = ref(false)
const registerDialogVisible = ref(false)
const activeTab = ref('login')

// 登录表单
const loginForm = reactive({
  username: '',
  password: ''
})

const loginRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

// 注册表单
const registerForm = reactive({
  username: '',
  password: '',
  confirmPassword: '',
  name: '',
  email: '',
  phone: ''
})

const registerRules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请确认密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== registerForm.password) {
          callback(new Error('两次输入的密码不一致'))
        } else {
          callback()
        }
      },
      trigger: 'blur'
    }
  ],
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

const loginLoading = ref(false)
const registerLoading = ref(false)

// 导航方法
const goToScaleTest = () => {
  router.push('/scale-test')
}

const goToPsychologyKnowledge = () => {
  router.push('/psychology-knowledge')
}

const goToPsychologyActivity = () => {
  router.push('/psychology-activity')
}

const goToCultureNews = () => {
  router.push('/culture-news')
}

const goToAIAssistant = () => {
  router.push('/ai-assistant')
}

// 处理用户菜单
const handleUserMenu = (command) => {
  switch (command) {
    case 'profile':
      router.push('/user-profile')
      break
    case 'logout':
      userStore.logout()
      ElMessage.success('退出登录成功')
      router.push('/')
      break
    case 'login':
      loginDialogVisible.value = true
      break
    case 'register':
      registerDialogVisible.value = true
      break
  }
}

// 登录处理
const handleLogin = async () => {
  try {
    loginLoading.value = true
    
    const response = await request.post('/api/auth/login', loginForm)
    
    if (response.data.code === 200) {
      const { token, user } = response.data.data
      userStore.setToken(token)
      userStore.setUserInfo(user)
      ElMessage.success('登录成功')
      loginDialogVisible.value = false
      
      // 根据用户角色跳转到对应的专属界面
      if (user.role === 'ADMIN') {
        router.push('/admin')
      } else if (user.role === 'TEACHER') {
        router.push('/teacher')
      } else if (user.role === 'STUDENT') {
        router.push('/student')
      }
    } else {
      ElMessage.error(response.data.message || '登录失败')
    }
  } catch (error) {
    console.error('登录失败:', error)
    ElMessage.error('登录失败，请稍后重试')
  } finally {
    loginLoading.value = false
  }
}

// 注册处理
const handleRegister = async () => {
  try {
    registerLoading.value = true
    
    const response = await request.post('/api/auth/register', {
      username: registerForm.username,
      password: registerForm.password,
      name: registerForm.name,
      email: registerForm.email,
      phone: registerForm.phone
    })
    
    if (response.data.code === 200) {
      ElMessage.success('注册成功，请登录')
      registerDialogVisible.value = false
      loginDialogVisible.value = true
    } else {
      ElMessage.error(response.data.message || '注册失败')
    }
  } catch (error) {
    console.error('注册失败:', error)
    ElMessage.error('注册失败，请稍后重试')
  } finally {
    registerLoading.value = false
  }
}
</script>

<style scoped>
/* 全局样式 */
.home-container {
  min-height: 100vh;
  background-color: #f8f9fa;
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

.user-buttons {
  display: flex;
  gap: 10px;
}

.username {
  font-size: 14px;
}

/* 横幅样式 */
.banner {
  background-color: #f0f9ff;
  padding: 40px 0;
  margin-bottom: 40px;
}

.banner-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.banner-content {
  flex: 1;
  padding-right: 40px;
}

.banner-content h2 {
  font-size: 24px;
  color: #303133;
  margin-bottom: 10px;
}

.banner-content p {
  font-size: 16px;
  color: #606266;
}

.banner-image {
  flex: 2;
}

.banner-image img {
  width: 100%;
  border-radius: 10px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
}

/* 功能卡片样式 */
.features {
  max-width: 1200px;
  margin: 0 auto 40px;
  padding: 0 20px;
}

.feature-grid {
  display: grid;
  grid-template-columns: repeat(6, 1fr);
  gap: 20px;
}

.feature-card {
  background-color: white;
  border-radius: 10px;
  padding: 30px 20px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.feature-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
}

.feature-icon {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  margin: 0 auto 15px;
  font-size: 24px;
  color: white;
}

.feature-icon.green {
  background-color: #67c23a;
}

.feature-icon.blue {
  background-color: #409eff;
}

.feature-icon.yellow {
  background-color: #e6a23c;
}

.feature-icon.purple {
  background-color: #909399;
}

.feature-icon.orange {
  background-color: #f56c6c;
}

.feature-icon.red {
  background-color: #f56c6c;
}

.feature-card h3 {
  font-size: 16px;
  color: #303133;
  margin: 0;
}

/* 热门科普样式 */
.popular-science {
  max-width: 1200px;
  margin: 0 auto 40px;
  padding: 0 20px;
}

.section-title {
  display: flex;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 20px;
}

.section-title span {
  margin-right: 8px;
  color: #e6a23c;
}

.science-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
}

.science-card {
  background-color: white;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
}

.science-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
}

.science-card img {
  width: 100%;
  height: 120px;
  object-fit: cover;
}

.science-card h3 {
  font-size: 14px;
  color: #303133;
  margin: 15px;
  text-align: center;
}

/* 底部样式 */
.footer {
  background-color: white;
  border-top: 1px solid #ebeef5;
  padding: 20px 0;
  margin-top: 40px;
}

.footer-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
  text-align: center;
}

.footer-container p {
  font-size: 14px;
  color: #909399;
  margin: 0;
}

/* 响应式设计 */
@media screen and (max-width: 768px) {
  .navbar-container {
    flex-direction: column;
    height: auto;
    padding: 10px 20px;
  }

  .nav-menu ul {
    margin-top: 10px;
    flex-wrap: wrap;
    justify-content: center;
  }

  .nav-menu li {
    margin: 0 10px;
  }

  .banner-container {
    flex-direction: column;
  }

  .banner-content {
    padding-right: 0;
    text-align: center;
    margin-bottom: 20px;
  }

  .feature-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .science-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .features {
    padding: 0 10px;
  }

  .popular-science {
    padding: 0 10px;
  }
}
</style>
