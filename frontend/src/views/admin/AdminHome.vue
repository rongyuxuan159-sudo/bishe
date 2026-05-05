<template>
  <div class="admin-home">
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
          <el-menu-item index="data">
            <el-icon><data-analysis /></el-icon>
            <span>数据统计</span>
          </el-menu-item>
          <el-sub-menu index="content">
            <template #title>
              <el-icon><document /></el-icon>
              <span>内容管理</span>
            </template>
            <el-menu-item index="content-article">文章管理</el-menu-item>
            <el-menu-item index="content-video">视频管理</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="scale">
            <template #title>
              <el-icon><edit /></el-icon>
              <span>心理测试管理</span>
            </template>
            <el-menu-item index="scale-list">测试列表</el-menu-item>
            <el-menu-item index="scale-add">添加测试</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="user">
            <template #title>
              <el-icon><user /></el-icon>
              <span>用户管理</span>
            </template>
            <el-menu-item index="user-list">用户列表</el-menu-item>
            <el-menu-item index="user-add">添加用户</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="activity">
            <template #title>
              <el-icon><calendar /></el-icon>
              <span>活动管理</span>
            </template>
            <el-menu-item index="activity-list">活动列表</el-menu-item>
            <el-menu-item index="activity-add">添加活动</el-menu-item>
          </el-sub-menu>
          <el-sub-menu index="feedback">
            <template #title>
              <el-icon><chat-dot-round /></el-icon>
              <span>互动管理</span>
            </template>
            <el-menu-item index="feedback-list">反馈管理</el-menu-item>
            <el-menu-item index="comment-list">评论管理</el-menu-item>
          </el-sub-menu>
        </el-menu>
      </div>
      
      <div class="content">
        <div class="content-header">
          <el-breadcrumb separator="/">
            <el-breadcrumb-item :to="{ path: '/admin' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ currentPage }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="content-body">
          <div v-if="activeMenu === 'dashboard' || activeMenu === 'data'" class="dashboard">
            <h2>数据统计</h2>
            <div class="stats-cards">
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><user /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">11</div>
                    <div class="stats-label">用户总数</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><check /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">12</div>
                    <div class="stats-label">测试记录</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><users /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">5</div>
                    <div class="stats-label">活动数量</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><calendar /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">11</div>
                    <div class="stats-label">报名人次</div>
                  </div>
                </div>
              </el-card>
            </div>
            
            <div class="charts-container">
              <el-card class="chart-card">
                <template #header>
                  <div class="chart-header">
                    <span>用户角色分布</span>
                  </div>
                </template>
                <div ref="userChartRef" class="chart"></div>
              </el-card>
              <el-card class="chart-card">
                <template #header>
                  <div class="chart-header">
                    <span>测评趋势</span>
                  </div>
                </template>
                <div ref="trendChartRef" class="chart"></div>
              </el-card>
            </div>
          </div>
          
          <div v-else-if="activeMenu === 'scale-list'" class="scale-list">
            <h2>心理测试管理</h2>
            <div class="scale-toolbar">
              <el-input v-model="scaleSearch" placeholder="请输入标题" style="width: 200px; margin-right: 10px;"></el-input>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
              <el-button type="success" icon="Plus">添加量表</el-button>
            </div>
            <el-table :data="scaleList" style="width: 100%">
              <el-table-column prop="id" label="封面" width="80">
                <template #default="scope">
                  <el-avatar :src="scope.row.cover" size="small"></el-avatar>
                </template>
              </el-table-column>
              <el-table-column prop="title" label="标题"></el-table-column>
              <el-table-column prop="description" label="描述"></el-table-column>
              <el-table-column prop="totalScore" label="总分"></el-table-column>
              <el-table-column prop="healthyScore" label="健康阈值"></el-table-column>
              <el-table-column prop="goodScore" label="良好阈值"></el-table-column>
              <el-table-column prop="status" label="状态">
                <template #default="scope">
                  <el-switch v-model="scope.row.status" active-text="启用" inactive-text="禁用"></el-switch>
                </template>
              </el-table-column>
              <el-table-column prop="createTime" label="创建时间"></el-table-column>
              <el-table-column label="操作" width="200">
                <template #default="scope">
                  <el-button type="primary" size="small" icon="View">题目</el-button>
                  <el-button size="small" icon="Edit">编辑</el-button>
                  <el-button type="danger" size="small" icon="Delete">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          
          <div v-else-if="activeMenu === 'user-list'" class="user-list">
            <h2>用户管理</h2>
            <div class="user-toolbar">
              <el-input v-model="userSearch" placeholder="请输入用户名" style="width: 200px; margin-right: 10px;"></el-input>
              <el-select v-model="userRole" placeholder="请选择角色" style="width: 150px; margin-right: 10px;">
                <el-option label="全部" value=""></el-option>
                <el-option label="学生" value="STUDENT"></el-option>
                <el-option label="老师" value="TEACHER"></el-option>
                <el-option label="管理员" value="ADMIN"></el-option>
              </el-select>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
              <el-button type="success" icon="Plus" @click="handleAddUser">添加用户</el-button>
            </div>
            <el-table :data="userList" style="width: 100%">
              <el-table-column prop="id" label="序号" width="80"></el-table-column>
              <el-table-column prop="username" label="用户名"></el-table-column>
              <el-table-column prop="name" label="姓名"></el-table-column>
              <el-table-column prop="email" label="邮箱"></el-table-column>
              <el-table-column prop="phone" label="电话"></el-table-column>
              <el-table-column prop="role" label="角色">
                <template #default="scope">
                  <el-tag v-if="scope.row.role === 'ADMIN'" type="warning">管理员</el-tag>
                  <el-tag v-else-if="scope.row.role === 'TEACHER'" type="success">老师</el-tag>
                  <el-tag v-else type="primary">学生</el-tag>
                </template>
              </el-table-column>
              <el-table-column prop="createdAt" label="创建时间"></el-table-column>
              <el-table-column label="操作" width="200">
                <template #default="scope">
                  <el-button type="primary" size="small" icon="View">查看</el-button>
                  <el-button size="small" icon="Edit">编辑</el-button>
                  <el-button type="danger" size="small" icon="Delete">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          
          <div v-else-if="activeMenu === 'user-add'" class="user-add">
            <h2>添加用户</h2>
            <el-form :model="userForm" :rules="userRules" label-width="100px">
              <el-form-item label="用户名" prop="username">
                <el-input v-model="userForm.username" placeholder="请输入用户名"></el-input>
              </el-form-item>
              <el-form-item label="密码" prop="password">
                <el-input v-model="userForm.password" type="password" placeholder="请输入密码" show-password></el-input>
              </el-form-item>
              <el-form-item label="姓名" prop="name">
                <el-input v-model="userForm.name" placeholder="请输入姓名"></el-input>
              </el-form-item>
              <el-form-item label="邮箱" prop="email">
                <el-input v-model="userForm.email" placeholder="请输入邮箱"></el-input>
              </el-form-item>
              <el-form-item label="电话" prop="phone">
                <el-input v-model="userForm.phone" placeholder="请输入电话"></el-input>
              </el-form-item>
              <el-form-item label="角色" prop="role">
                <el-select v-model="userForm.role" placeholder="请选择角色">
                  <el-option label="学生" value="STUDENT"></el-option>
                  <el-option label="老师" value="TEACHER"></el-option>
                  <el-option label="管理员" value="ADMIN"></el-option>
                </el-select>
              </el-form-item>
              <el-form-item>
                <el-button type="primary" @click="handleSubmitUser">提交</el-button>
                <el-button @click="handleCancelUser">取消</el-button>
              </el-form-item>
            </el-form>
          </div>
          
          <div v-else class="default-page">
            <div class="empty-state">
              <el-icon class="empty-icon"><View /></el-icon>
              <h3>欢迎使用心理健康管理系统</h3>
              <p>请从左侧菜单选择功能</p>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'
import { House, DataAnalysis, Document, Edit, User, Calendar, ChatDotRound, Check, UserFilled, View, Plus, Search, Refresh, Delete } from '@element-plus/icons-vue'
import { ElMessage } from 'element-plus'
import * as echarts from 'echarts'

const router = useRouter()
const userStore = useUserStore()

const userInfo = userStore.userInfo
const activeMenu = ref('dashboard')
const currentPage = computed(() => {
  const menuMap = {
    'dashboard': '数据统计',
    'data': '数据统计',
    'scale-list': '心理测试管理'
  }
  return menuMap[activeMenu.value] || '首页'
})

// 图表引用
const userChartRef = ref(null)
const trendChartRef = ref(null)
let userChart = null
let trendChart = null

// 模拟数据
const scaleList = ref([
  {
    id: 1,
    cover: 'https://picsum.photos/100/100?random=1',
    title: 'SCL-90心理健康自评量表',
    description: 'SCL-90是世界上最著名的心理健康测试量表之一，用于评估个体的心理健康水平。',
    totalScore: 100,
    healthyScore: 60,
    goodScore: 80,
    status: true,
    createTime: '2025-03-03 00:00:00'
  },
  {
    id: 2,
    cover: 'https://picsum.photos/100/100?random=2',
    title: '青少年抑郁自评量表',
    description: '本量表用于评估青少年的抑郁水平，帮助识别潜在的抑郁症状。',
    totalScore: 100,
    healthyScore: 60,
    goodScore: 80,
    status: true,
    createTime: '2025-03-03 00:00:00'
  }
])

const scaleSearch = ref('')
const userSearch = ref('')
const userRole = ref('')

// 用户列表
const userList = ref([
  {
    id: 1,
    username: 'admin',
    name: '管理员',
    email: 'admin@example.com',
    phone: '13800138000',
    role: 'ADMIN',
    createdAt: '2025-01-01 00:00:00'
  },
  {
    id: 2,
    username: 'teacher',
    name: '王老师',
    email: 'teacher@example.com',
    phone: '13900139000',
    role: 'TEACHER',
    createdAt: '2025-01-02 00:00:00'
  },
  {
    id: 3,
    username: 'student',
    name: '张三',
    email: 'student@example.com',
    phone: '13700137000',
    role: 'STUDENT',
    createdAt: '2025-01-03 00:00:00'
  },
  {
    id: 4,
    username: 'student2',
    name: '李四',
    email: 'student2@example.com',
    phone: '13600136000',
    role: 'STUDENT',
    createdAt: '2025-01-04 00:00:00'
  },
  {
    id: 5,
    username: 'student3',
    name: '王五',
    email: 'student3@example.com',
    phone: '13500135000',
    role: 'STUDENT',
    createdAt: '2025-01-05 00:00:00'
  }
])

// 用户表单
const userForm = ref({
  username: '',
  password: '',
  name: '',
  email: '',
  phone: '',
  role: 'STUDENT'
})

// 用户表单验证规则
const userRules = ref({
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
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
  ],
  role: [
    { required: true, message: '请选择角色', trigger: 'change' }
  ]
})

const handleMenuSelect = (index) => {
  activeMenu.value = index
}

// 处理添加用户
const handleAddUser = () => {
  activeMenu.value = 'user-add'
}

// 提交用户表单
const handleSubmitUser = () => {
  // 模拟提交
  ElMessage.success('用户添加成功')
  // 重置表单
  userForm.value = {
    username: '',
    password: '',
    name: '',
    email: '',
    phone: '',
    role: 'STUDENT'
  }
  // 跳转到用户列表
  activeMenu.value = 'user-list'
}

// 取消添加用户
const handleCancelUser = () => {
  // 重置表单
  userForm.value = {
    username: '',
    password: '',
    name: '',
    email: '',
    phone: '',
    role: 'STUDENT'
  }
  // 跳转到用户列表
  activeMenu.value = 'user-list'
}

const goToProfile = () => {
  router.push('/user-profile')
}

const handleLogout = () => {
  userStore.logout()
  ElMessage.success('退出登录成功')
  router.push('/')
}

// 初始化用户角色分布图表
const initUserChart = () => {
  if (!userChartRef.value) return
  
  userChart = echarts.init(userChartRef.value)
  
  const option = {
    title: {
      text: '用户角色分布',
      left: 'center'
    },
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      left: 'left',
      data: ['学生', '老师', '管理员']
    },
    series: [
      {
        name: '用户角色',
        type: 'pie',
        radius: '60%',
        center: ['50%', '55%'],
        data: [
          { value: 8, name: '学生' },
          { value: 2, name: '老师' },
          { value: 1, name: '管理员' }
        ],
        emphasis: {
          itemStyle: {
            shadowBlur: 10,
            shadowOffsetX: 0,
            shadowColor: 'rgba(0, 0, 0, 0.5)'
          }
        },
        itemStyle: {
          color: function(params) {
            const colorList = ['#409eff', '#67c23a', '#e6a23c']
            return colorList[params.dataIndex]
          }
        }
      }
    ]
  }
  
  userChart.setOption(option)
  
  // 响应式处理
  window.addEventListener('resize', () => {
    userChart.resize()
  })
}

// 初始化测评趋势图表
const initTrendChart = () => {
  if (!trendChartRef.value) return
  
  trendChart = echarts.init(trendChartRef.value)
  
  const option = {
    title: {
      text: '测评趋势',
      left: 'center'
    },
    tooltip: {
      trigger: 'axis'
    },
    xAxis: {
      type: 'category',
      data: ['1月', '2月', '3月', '4月', '5月', '6月']
    },
    yAxis: {
      type: 'value',
      name: '测评次数'
    },
    series: [
      {
        name: '测评次数',
        type: 'line',
        data: [2, 3, 5, 4, 6, 8],
        smooth: true,
        itemStyle: {
          color: '#409eff'
        },
        areaStyle: {
          color: {
            type: 'linear',
            x: 0,
            y: 0,
            x2: 0,
            y2: 1,
            colorStops: [{
              offset: 0, color: 'rgba(64, 158, 255, 0.5)'
            }, {
              offset: 1, color: 'rgba(64, 158, 255, 0.1)'
            }]
          }
        }
      }
    ]
  }
  
  trendChart.setOption(option)
  
  // 响应式处理
  window.addEventListener('resize', () => {
    trendChart.resize()
  })
}

// 组件挂载时初始化图表
onMounted(() => {
  // 延迟初始化图表，确保DOM已经渲染
  setTimeout(() => {
    initUserChart()
    initTrendChart()
  }, 100)
})

// 组件卸载时销毁图表
onUnmounted(() => {
  if (userChart) {
    userChart.dispose()
  }
  if (trendChart) {
    trendChart.dispose()
  }
  
  // 移除事件监听器
  window.removeEventListener('resize', () => {
    if (userChart) userChart.resize()
    if (trendChart) trendChart.resize()
  })
})
</script>

<style scoped>
.admin-home {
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

/* 仪表盘样式 */
.dashboard h2 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #303133;
}

.stats-cards {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 20px;
  margin-bottom: 30px;
}

/* 图表容器样式 */
.charts-container {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 20px;
  margin-top: 30px;
}

.chart-card {
  border-radius: 8px;
  overflow: hidden;
}

.chart-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  font-weight: bold;
  color: #303133;
}

.chart {
  width: 100%;
  height: 400px;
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
  color: #409eff;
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

/* 测试管理样式 */
.scale-list h2 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #303133;
}

.scale-toolbar {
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
  .stats-cards {
    grid-template-columns: repeat(2, 1fr);
  }
}

@media (max-width: 768px) {
  .sidebar {
    width: 160px;
  }
  
  .stats-cards {
    grid-template-columns: 1fr;
  }
}
</style>