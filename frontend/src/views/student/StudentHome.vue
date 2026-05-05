<template>
  <div class="student-home">
    <!-- 顶部导航栏 -->
    <header class="navbar">
      <div class="navbar-container">
        <div class="logo">
          <span>心理健康管理</span>
        </div>
        <div class="user-info">
          <span class="username">{{ userInfo.name || userInfo.username }}</span>
          <div class="user-buttons">
            <el-button type="text" @click="goToProfile">个人中心</el-button>
            <el-button type="text" @click="handleLogout">退出登录</el-button>
          </div>
        </div>
      </div>
    </header>
    
    <!-- 主要内容 -->
    <div class="main-content">
      <div class="sidebar">
        <el-menu
          :default-active="activeMenu"
          class="sidebar-menu"
          @select="handleMenuSelect"
        >
          <el-menu-item index="dashboard">
            <el-icon><home /></el-icon>
            <span>首页</span>
          </el-menu-item>
          <el-menu-item index="scale-test">
            <el-icon><edit /></el-icon>
            <span>心理测评</span>
          </el-menu-item>
          <el-menu-item index="my-records">
            <el-icon><document /></el-icon>
            <span>我的测评记录</span>
          </el-menu-item>
          <el-menu-item index="counseling">
            <el-icon><chat-dot-round /></el-icon>
            <span>心理咨询预约</span>
          </el-menu-item>
          <el-menu-item index="activity">
            <el-icon><calendar /></el-icon>
            <span>心理活动</span>
          </el-menu-item>
        </el-menu>
      </div>
      
      <div class="content">
        <div class="content-header">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/student' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ currentPage }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="content-body">
          <div v-if="activeMenu === 'dashboard'" class="dashboard">
            <div class="welcome-card">
              <el-card class="welcome-content">
                <div class="welcome-text">
                  <h3>欢迎回来，{{ userInfo.name || userInfo.username }}</h3>
                  <p>这里是你的心理健康管理中心，你可以进行心理测评、查看测评记录、预约心理咨询等。</p>
                  <el-button type="primary" @click="handleStartTest">开始心理测评</el-button>
                </div>
                <div class="welcome-image">
                  <img src="https://picsum.photos/200/200?random=5" alt="心理健康" />
                </div>
              </el-card>
            </div>
            
            <div class="stats-cards">
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><check /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">{{ testCount }}</div>
                    <div class="stats-label">已完成测评</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><chat-dot-round /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">{{ counselingCount }}</div>
                    <div class="stats-label">咨询次数</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><calendar /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">{{ activityCount }}</div>
                    <div class="stats-label">参与活动</div>
                  </div>
                </div>
              </el-card>
            </div>
            
            <div class="recent-records">
              <el-card class="records-card">
                <template #header>
                  <div class="card-header">
                    <span>最近测评记录</span>
                    <el-button type="text" @click="activeMenu = 'my-records'">查看全部</el-button>
                  </div>
                </template>
                <el-table :data="recentRecords" style="width: 100%">
                  <el-table-column prop="scaleType" label="测评类型"></el-table-column>
                  <el-table-column prop="totalScore" label="总分"></el-table-column>
                  <el-table-column prop="riskLevel" label="风险等级">
                    <template #default="scope">
                      <el-tag v-if="scope.row.riskLevel === 'high'" type="danger">高风险</el-tag>
                      <el-tag v-else-if="scope.row.riskLevel === 'medium'" type="warning">中风险</el-tag>
                      <el-tag v-else type="success">低风险</el-tag>
                    </template>
                  </el-table-column>
                  <el-table-column prop="testTime" label="测评时间"></el-table-column>
                  <el-table-column label="操作" width="100">
                    <template #default="scope">
                      <el-button type="primary" size="small" icon="View">查看</el-button>
                    </template>
                  </el-table-column>
                </el-table>
              </el-card>
            </div>
          </div>
          
          <div v-else-if="activeMenu === 'scale-test'" class="scale-test">
            <h2>心理测评</h2>
            <div class="scale-list">
              <el-card v-for="scale in scaleList" :key="scale.id" class="scale-card">
                <div class="scale-content">
                  <div class="scale-image">
                    <img :src="scale.cover" :alt="scale.title" />
                  </div>
                  <div class="scale-info">
                    <h3>{{ scale.title }}</h3>
                    <p>{{ scale.description }}</p>
                    <div class="scale-meta">
                      <span class="meta-item">
                        <el-icon><timer /></el-icon>
                        {{ scale.duration }}分钟
                      </span>
                      <span class="meta-item">
                        <el-icon><document /></el-icon>
                        {{ scale.questionCount }}题
                      </span>
                    </div>
                    <el-button type="primary" @click="startScaleTest(scale.id)">开始测评</el-button>
                  </div>
                </div>
              </el-card>
            </div>
          </div>
          
          <div v-else-if="activeMenu === 'my-records'" class="my-records">
            <h2>我的测评记录</h2>
            <div class="records-toolbar">
              <el-select v-model="recordsType" placeholder="请选择测评类型" style="width: 150px; margin-right: 10px;">
                <el-option label="全部" value=""></el-option>
                <el-option label="SCL-90" value="SCL-90"></el-option>
                <el-option label="青少年抑郁自评量表" value="青少年抑郁自评量表"></el-option>
                <el-option label="学习压力评估量表" value="学习压力评估量表"></el-option>
              </el-select>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
            </div>
            <el-table :data="myRecords" style="width: 100%">
              <el-table-column prop="id" label="序号" width="80"></el-table-column>
              <el-table-column prop="scaleType" label="测评类型"></el-table-column>
              <el-table-column prop="totalScore" label="总分"></el-table-column>
              <el-table-column prop="riskLevel" label="风险等级">
                <template #default="scope">
                  <el-tag v-if="scope.row.riskLevel === 'high'" type="danger">高风险</el-tag>
                  <el-tag v-else-if="scope.row.riskLevel === 'medium'" type="warning">中风险</el-tag>
                  <el-tag v-else type="success">低风险</el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="testTime" label="测评时间"></el-table-column>
              <el-table-column label="操作" width="100">
                <template #default="scope">
                  <el-button type="primary" size="small" icon="View">查看</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          
          <div v-else class="default-page">
            <div class="empty-state">
              <el-icon class="empty-icon"><View /></el-icon>
              <h3>欢迎使用学生中心</h3>
              <p>请从左侧菜单选择功能</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'
import { House, Edit, Document, ChatDotRound, Calendar, Check, Timer, View } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'

const router = useRouter()
const userStore = useUserStore()

const userInfo = userStore.userInfo
const activeMenu = ref('dashboard')
const currentPage = computed(() => {
  const menuMap = {
    'dashboard': '学生中心',
    'scale-test': '心理测评',
    'my-records': '我的测评记录',
    'counseling': '心理咨询预约',
    'activity': '心理活动'
  }
  return menuMap[activeMenu.value] || '首页'
})

// 模拟数据
const testCount = ref(3)
const counselingCount = ref(1)
const activityCount = ref(2)

const recentRecords = ref([
  {
    id: 1,
    scaleType: 'SCL-90',
    totalScore: 65,
    riskLevel: 'low',
    testTime: '2025-03-03 14:30:00'
  },
  {
    id: 2,
    scaleType: '青少年抑郁自评量表',
    totalScore: 58,
    riskLevel: 'low',
    testTime: '2025-03-02 15:00:00'
  },
  {
    id: 3,
    scaleType: '学习压力评估量表',
    totalScore: 72,
    riskLevel: 'medium',
    testTime: '2025-03-01 16:00:00'
  }
])

const scaleList = ref([
  {
    id: 1,
    cover: 'https://picsum.photos/100/100?random=6',
    title: 'SCL-90心理健康自评量表',
    description: 'SCL-90是世界上最著名的心理健康测试量表之一，包含90个项目，涵盖躯体化、强迫症状、人际关系敏感、抑郁、焦虑、敌对、恐怖、偏执、精神病性等9个维度，用于全面评估个体的心理健康水平。',
    duration: 15,
    questionCount: 90,
    scaleType: 'SCL-90'
  },
  {
    id: 2,
    cover: 'https://picsum.photos/100/100?random=7',
    title: '青少年抑郁自评量表',
    description: '青少年抑郁自评量表专为青少年设计，包含20个项目，用于评估青少年的抑郁水平，帮助识别潜在的抑郁症状，早期发现和干预抑郁问题。',
    duration: 10,
    questionCount: 20,
    scaleType: '青少年抑郁自评量表'
  },
  {
    id: 3,
    cover: 'https://picsum.photos/100/100?random=8',
    title: '学习压力评估量表',
    description: '学习压力评估量表包含15个项目，用于评估学生的学习压力水平，帮助识别潜在的压力源，为学生提供压力管理建议。',
    duration: 8,
    questionCount: 15,
    scaleType: '学习压力评估量表'
  },
  {
    id: 4,
    cover: 'https://picsum.photos/100/100?random=9',
    title: '焦虑自评量表',
    description: '焦虑自评量表包含20个项目，用于评估个体的焦虑水平，帮助识别潜在的焦虑症状，早期发现和干预焦虑问题。',
    duration: 10,
    questionCount: 20,
    scaleType: '焦虑自评量表'
  },
  {
    id: 5,
    cover: 'https://picsum.photos/100/100?random=10',
    title: '睡眠质量评估量表',
    description: '睡眠质量评估量表包含10个项目，用于评估个体的睡眠质量，帮助识别潜在的睡眠问题，为改善睡眠质量提供建议。',
    duration: 5,
    questionCount: 10,
    scaleType: '睡眠质量评估量表'
  },
  {
    id: 6,
    cover: 'https://picsum.photos/100/100?random=11',
    title: '人际关系评估量表',
    description: '人际关系评估量表包含15个项目，用于评估个体的人际关系状况，帮助识别潜在的人际关系问题，为改善人际关系提供建议。',
    duration: 8,
    questionCount: 15,
    scaleType: '人际关系评估量表'
  }
])

const myRecords = ref([
  {
    id: 1,
    scaleType: 'SCL-90',
    totalScore: 65,
    riskLevel: 'low',
    testTime: '2025-03-03 14:30:00'
  },
  {
    id: 2,
    scaleType: '青少年抑郁自评量表',
    totalScore: 58,
    riskLevel: 'low',
    testTime: '2025-03-02 15:00:00'
  },
  {
    id: 3,
    scaleType: '学习压力评估量表',
    totalScore: 72,
    riskLevel: 'medium',
    testTime: '2025-03-01 16:00:00'
  }
])

const recordsType = ref('')

const handleMenuSelect = (index) => {
  activeMenu.value = index
}

const goToProfile = () => {
  router.push('/user-profile')
}

const handleStartTest = () => {
  activeMenu.value = 'scale-test'
}

const startScaleTest = (scaleId) => {
  const scale = scaleList.value.find(s => s.id === scaleId)
  if (scale) {
    router.push(`/scale-test/${scale.scaleType}`)
  }
}

const handleLogout = () => {
  userStore.logout()
  ElMessage.success('退出登录成功')
  router.push('/')
}
</script>

<style scoped>
.student-home {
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
  color: #e6a23c;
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

/* 主要内容样式 */
.main-content {
  display: flex;
  min-height: calc(100vh - 60px);
}

.sidebar {
  width: 200px;
  background-color: white;
  box-shadow: 2px 0 4px rgba(0, 0, 0, 0.1);
  padding-top: 20px;
}

.sidebar-menu {
  border-right: none;
}

.content {
  flex: 1;
  padding: 20px;
  overflow-y: auto;
}

.content-header {
  margin-bottom: 20px;
}

.content-body {
  background-color: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

/* 欢迎卡片样式 */
.welcome-card {
  margin-bottom: 30px;
}

.welcome-content {
  display: flex;
  align-items: center;
  padding: 30px;
}

.welcome-text {
  flex: 1;
  margin-right: 30px;
}

.welcome-text h3 {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 10px;
  color: #303133;
}

.welcome-text p {
  font-size: 14px;
  color: #606266;
  margin-bottom: 20px;
  line-height: 1.5;
}

.welcome-image {
  width: 200px;
  height: 200px;
  border-radius: 50%;
  overflow: hidden;
}

.welcome-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 统计卡片样式 */
.stats-cards {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 30px;
}

.stats-card {
  border-radius: 8px;
  overflow: hidden;
}

.stats-content {
  display: flex;
  align-items: center;
  padding: 20px;
}

.stats-icon {
  font-size: 32px;
  color: #e6a23c;
  margin-right: 16px;
}

.stats-number {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
}

.stats-label {
  font-size: 14px;
  color: #606266;
  margin-top: 4px;
}

/* 最近记录样式 */
.recent-records {
  margin-bottom: 30px;
}

.records-card {
  border-radius: 8px;
  overflow: hidden;
}

.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

/* 心理测评样式 */
.scale-test h2 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #303133;
}

.scale-list {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
}

.scale-card {
  border-radius: 8px;
  overflow: hidden;
  transition: all 0.3s ease;
}

.scale-card:hover {
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.scale-content {
  display: flex;
  align-items: center;
  padding: 20px;
}

.scale-image {
  width: 100px;
  height: 100px;
  border-radius: 8px;
  overflow: hidden;
  margin-right: 20px;
}

.scale-image img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.scale-info {
  flex: 1;
}

.scale-info h3 {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 8px;
  color: #303133;
}

.scale-info p {
  font-size: 14px;
  color: #606266;
  margin-bottom: 12px;
  line-height: 1.4;
}

.scale-meta {
  display: flex;
  gap: 20px;
  margin-bottom: 16px;
}

.meta-item {
  display: flex;
  align-items: center;
  font-size: 12px;
  color: #909399;
}

.meta-item el-icon {
  margin-right: 4px;
}

/* 我的记录样式 */
.my-records h2 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #303133;
}

.records-toolbar {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

/* 默认页面样式 */
.default-page {
  height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.empty-state {
  text-align: center;
  color: #909399;
}

.empty-icon {
  font-size: 64px;
  margin-bottom: 16px;
}

.empty-state h3 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 8px;
  color: #303133;
}

.empty-state p {
  font-size: 14px;
  margin: 0;
}

/* 响应式样式 */
@media (max-width: 1200px) {
  .scale-list {
    grid-template-columns: 1fr;
  }
  
  .stats-cards {
    grid-template-columns: 1fr;
  }
}

@media (max-width: 768px) {
  .sidebar {
    width: 160px;
  }
  
  .welcome-content {
    flex-direction: column;
    text-align: center;
  }
  
  .welcome-text {
    margin-right: 0;
    margin-bottom: 20px;
  }
}
</style>