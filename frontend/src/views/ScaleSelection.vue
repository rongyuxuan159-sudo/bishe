<template>
  <div class="scale-selection-container">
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
            <li><router-link to="/scale-test" class="active">心理测试</router-link></li>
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
        <span class="current">心理测试</span>
      </div>
    </div>

    <div class="selection-content">
      <!-- 页面标题 -->
      <div class="page-header">
        <h1>选择测评表</h1>
        <p>请选择适合您的心理健康测评表</p>
      </div>

      <!-- 量表列表 -->
      <div class="scale-list">
        <div 
          v-for="scale in scaleList" 
          :key="scale.id"
          class="scale-card"
          @click="startScaleTest(scale.scaleType)"
        >
          <div class="scale-cover">
            <img :src="scale.cover" :alt="scale.title">
          </div>
          <div class="scale-info">
            <h3 class="scale-title">{{ scale.title }}</h3>
            <p class="scale-description">{{ scale.description }}</p>
            <div class="scale-meta">
              <span class="scale-duration">{{ scale.duration }}分钟</span>
              <span class="scale-questions">{{ scale.questionCount }}题</span>
            </div>
            <button class="btn btn-primary start-btn">开始测评</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'

const router = useRouter()
const userStore = useUserStore()

const userInfo = userStore.userInfo
const isLoggedIn = userStore.isLoggedIn

// 测评表列表
const scaleList = ref([
  {
    id: 1,
    cover: 'https://picsum.photos/400/200?random=12',
    title: 'SCL-90心理健康自评量表',
    description: 'SCL-90是世界上最著名的心理健康测试量表之一，包含90个项目，涵盖躯体化、强迫症状、人际关系敏感、抑郁、焦虑、敌对、恐怖、偏执、精神病性等9个维度，用于全面评估个体的心理健康水平。',
    duration: 15,
    questionCount: 90,
    scaleType: 'SCL-90'
  },
  {
    id: 2,
    cover: 'https://picsum.photos/400/200?random=13',
    title: '青少年抑郁自评量表',
    description: '青少年抑郁自评量表专为青少年设计，包含20个项目，用于评估青少年的抑郁水平，帮助识别潜在的抑郁症状，早期发现和干预抑郁问题。',
    duration: 10,
    questionCount: 20,
    scaleType: '青少年抑郁自评量表'
  },
  {
    id: 3,
    cover: 'https://picsum.photos/400/200?random=14',
    title: '学习压力评估量表',
    description: '学习压力评估量表包含15个项目，用于评估学生的学习压力水平，帮助识别潜在的压力源，为学生提供压力管理建议。',
    duration: 8,
    questionCount: 15,
    scaleType: '学习压力评估量表'
  },
  {
    id: 4,
    cover: 'https://picsum.photos/400/200?random=15',
    title: '焦虑自评量表',
    description: '焦虑自评量表包含20个项目，用于评估个体的焦虑水平，帮助识别潜在的焦虑症状，早期发现和干预焦虑问题。',
    duration: 10,
    questionCount: 20,
    scaleType: '焦虑自评量表'
  },
  {
    id: 5,
    cover: 'https://picsum.photos/400/200?random=16',
    title: '睡眠质量评估量表',
    description: '睡眠质量评估量表包含10个项目，用于评估个体的睡眠质量，帮助识别潜在的睡眠问题，为改善睡眠质量提供建议。',
    duration: 5,
    questionCount: 10,
    scaleType: '睡眠质量评估量表'
  },
  {
    id: 6,
    cover: 'https://picsum.photos/400/200?random=17',
    title: '人际关系评估量表',
    description: '人际关系评估量表包含15个项目，用于评估个体的人际关系状况，帮助识别潜在的人际关系问题，为改善人际关系提供建议。',
    duration: 8,
    questionCount: 15,
    scaleType: '人际关系评估量表'
  }
])

// 开始测评
const startScaleTest = (scaleType) => {
  router.push(`/scale-test/${scaleType}`)
}

// 跳转到个人中心
const goToProfile = () => {
  router.push('/user-profile')
}

// 退出登录
const handleLogout = () => {
  userStore.logout()
  router.push('/')
}

// 跳转到登录页面
const goToLogin = () => {
  router.push('/login')
}
</script>

<style scoped>
/* 全局样式 */
.scale-selection-container {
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

/* 内容区域 */
.selection-content {
  max-width: 1200px;
  margin: 20px auto;
  padding: 0 20px;
}

/* 页面标题 */
.page-header {
  text-align: center;
  margin-bottom: 40px;
  padding: 40px 0;
  background-color: white;
  border-radius: 10px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.page-header h1 {
  font-size: 28px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 10px;
}

.page-header p {
  font-size: 16px;
  color: #606266;
  margin: 0;
}

/* 量表列表 */
.scale-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(380px, 1fr));
  gap: 20px;
}

/* 量表卡片 */
.scale-card {
  background-color: white;
  border-radius: 10px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
  transition: all 0.3s ease;
  cursor: pointer;
}

.scale-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 20px rgba(0, 0, 0, 0.1);
}

.scale-cover {
  height: 200px;
  overflow: hidden;
}

.scale-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
  transition: transform 0.3s ease;
}

.scale-card:hover .scale-cover img {
  transform: scale(1.05);
}

.scale-info {
  padding: 20px;
}

.scale-title {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 10px;
}

.scale-description {
  font-size: 14px;
  color: #606266;
  line-height: 1.5;
  margin-bottom: 15px;
  height: 70px;
  overflow: hidden;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
}

.scale-meta {
  display: flex;
  gap: 20px;
  margin-bottom: 20px;
  font-size: 14px;
  color: #909399;
}

.scale-duration,
.scale-questions {
  display: flex;
  align-items: center;
  gap: 5px;
}

/* 按钮样式 */
.btn {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  transition: all 0.3s ease;
}

.btn-primary {
  background-color: #409eff;
  color: white;
  width: 100%;
}

.btn-primary:hover {
  background-color: #66b1ff;
}

.start-btn {
  font-weight: 500;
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

  .scale-list {
    grid-template-columns: 1fr;
  }

  .page-header {
    padding: 30px 20px;
  }

  .page-header h1 {
    font-size: 24px;
  }
}
</style>