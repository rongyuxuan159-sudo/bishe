<template>
  <div class="teacher-home">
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
          <el-menu-item index="high-risk">
            <el-icon><warning /></el-icon>
            <span>高风险学生</span>
          </el-menu-item>
          <el-menu-item index="scale-records">
            <el-icon><document /></el-icon>
            <span>测评记录</span>
          </el-menu-item>
          <el-menu-item index="counseling">
            <el-icon><chat-dot-round /></el-icon>
            <span>心理咨询</span>
          </el-menu-item>
          <el-menu-item index="appointment">
            <el-icon><calendar /></el-icon>
            <span>预约管理</span>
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
            <el-breadcrumb-item :to="{ path: '/teacher' }">首页</el-breadcrumb-item>
            <el-breadcrumb-item>{{ currentPage }}</el-breadcrumb-item>
          </el-breadcrumb>
        </div>
        
        <div class="content-body">
          <div v-if="activeMenu === 'dashboard'" class="dashboard">
            <h2>教师工作台</h2>
            <div class="stats-cards">
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><user /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">11</div>
                    <div class="stats-label">学生总数</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><warning /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">3</div>
                    <div class="stats-label">高风险学生</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><check /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">12</div>
                    <div class="stats-label">测评记录</div>
                  </div>
                </div>
              </el-card>
              <el-card class="stats-card">
                <div class="stats-content">
                  <el-icon class="stats-icon"><chat-dot-round /></el-icon>
                  <div class="stats-info">
                    <div class="stats-number">5</div>
                    <div class="stats-label">咨询次数</div>
                  </div>
                </div>
              </el-card>
            </div>
            
            <div class="charts-container">
              <el-card class="chart-card">
                <template #header>
                  <div class="chart-header">
                    <span>风险等级分布</span>
                  </div>
                </template>
                <div ref="riskChartRef" class="chart"></div>
              </el-card>
              <el-card class="chart-card">
                <template #header>
                  <div class="chart-header">
                    <span>测评类型分布</span>
                  </div>
                </template>
                <div ref="scaleChartRef" class="chart"></div>
              </el-card>
            </div>
          </div>
          
          <div v-else-if="activeMenu === 'high-risk'" class="high-risk">
            <h2>高风险学生列表</h2>
            <div class="risk-toolbar">
              <el-input v-model="riskSearch" placeholder="请输入学生姓名" style="width: 200px; margin-right: 10px;"></el-input>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
            </div>
            <el-table :data="highRiskList" style="width: 100%">
              <el-table-column prop="id" label="序号" width="80"></el-table-column>
              <el-table-column prop="studentName" label="学生姓名"></el-table-column>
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
              <el-table-column label="操作" width="150">
                <template #default="scope">
                  <el-button type="primary" size="small" icon="View">查看</el-button>
                  <el-button type="success" size="small" icon="ChatDotRound">咨询</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          
          <div v-else-if="activeMenu === 'scale-records'" class="scale-records">
            <h2>测评记录</h2>
            <div class="records-toolbar">
              <el-input v-model="recordsSearch" placeholder="请输入学生姓名" style="width: 200px; margin-right: 10px;"></el-input>
              <el-select v-model="scaleType" placeholder="请选择测评类型" style="width: 150px; margin-right: 10px;">
                <el-option label="全部" value=""></el-option>
                <el-option label="SCL-90" value="SCL-90"></el-option>
                <el-option label="青少年抑郁自评量表" value="青少年抑郁自评量表"></el-option>
                <el-option label="学习压力评估量表" value="学习压力评估量表"></el-option>
              </el-select>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
            </div>
            <el-table :data="scaleRecords" style="width: 100%">
              <el-table-column prop="id" label="序号" width="80"></el-table-column>
              <el-table-column prop="studentName" label="学生姓名"></el-table-column>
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
          
          <div v-else-if="activeMenu === 'appointment'" class="appointment-management">
            <h2>预约管理</h2>
            <div class="appointment-toolbar">
              <el-input v-model="appointmentSearch" placeholder="请输入学生姓名" style="width: 200px; margin-right: 10px;"></el-input>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
            </div>
            <el-table :data="appointmentList" style="width: 100%">
              <el-table-column prop="id" label="序号" width="80"></el-table-column>
              <el-table-column prop="studentName" label="学生姓名"></el-table-column>
              <el-table-column prop="phone" label="联系电话"></el-table-column>
              <el-table-column prop="appointmentTime" label="预约时间"></el-table-column>
              <el-table-column prop="consultationType" label="咨询类型"></el-table-column>
              <el-table-column prop="status" label="状态">
                <template #default="scope">
                  <el-tag v-if="scope.row.status === 'pending'" type="warning">待处理</el-tag>
                  <el-tag v-else-if="scope.row.status === 'confirmed'" type="success">已确认</el-tag>
                  <el-tag v-else-if="scope.row.status === 'completed'" type="info">已完成</el-tag>
                  <el-tag v-else type="danger">已取消</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="200">
                <template #default="scope">
                  <el-button type="primary" size="small" :icon="View" @click="viewAppointment(scope.row)">查看</el-button>
                  <el-button type="success" size="small" :icon="Check" @click="confirmAppointment(scope.row.id)">确认</el-button>
                  <el-button type="danger" size="small" :icon="Delete" @click="cancelAppointment(scope.row.id)">取消</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          
          <div v-else-if="activeMenu === 'counseling'" class="counseling">
            <h2>心理咨询管理</h2>
            <div class="counseling-toolbar">
              <el-input v-model="counselingSearch" placeholder="请输入学生姓名" style="width: 200px; margin-right: 10px;"></el-input>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
            </div>
            <el-table :data="counselingList" style="width: 100%">
              <el-table-column prop="id" label="序号" width="80"></el-table-column>
              <el-table-column prop="studentName" label="学生姓名"></el-table-column>
              <el-table-column prop="counselor" label="咨询师"></el-table-column>
              <el-table-column prop="counselingTime" label="咨询时间"></el-table-column>
              <el-table-column prop="duration" label="咨询时长"></el-table-column>
              <el-table-column prop="content" label="咨询内容"></el-table-column>
              <el-table-column prop="status" label="状态">
                <template #default="scope">
                  <el-tag v-if="scope.row.status === 'completed'" type="success">已完成</el-tag>
                  <el-tag v-else-if="scope.row.status === 'scheduled'" type="warning">已预约</el-tag>
                  <el-tag v-else type="info">待处理</el-tag>
                </template>
              </el-table-column>
              <el-table-column label="操作" width="150">
                <template #default="scope">
                  <el-button type="primary" size="small" icon="View">查看</el-button>
                  <el-button type="success" size="small" icon="Edit">记录</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          
          <div v-else-if="activeMenu === 'activity'" class="activity">
            <h2>心理活动管理</h2>
            <div class="activity-toolbar">
              <el-input v-model="activitySearch" placeholder="请输入活动名称" style="width: 200px; margin-right: 10px;"></el-input>
              <el-button type="primary" icon="Search">搜索</el-button>
              <el-button icon="Refresh">重置</el-button>
              <el-button type="success" icon="Plus">添加活动</el-button>
            </div>
            <el-table :data="activityList" style="width: 100%">
              <el-table-column prop="id" label="序号" width="80"></el-table-column>
              <el-table-column prop="title" label="活动名称"></el-table-column>
              <el-table-column prop="description" label="活动描述"></el-table-column>
              <el-table-column prop="startTime" label="开始时间"></el-table-column>
              <el-table-column prop="endTime" label="结束时间"></el-table-column>
              <el-table-column prop="location" label="活动地点"></el-table-column>
              <el-table-column prop="participantCount" label="参与人数"></el-table-column>
              <el-table-column label="操作" width="200">
                <template #default="scope">
                  <el-button type="primary" size="small" icon="View">查看</el-button>
                  <el-button size="small" icon="Edit">编辑</el-button>
                  <el-button type="danger" size="small" icon="Delete">删除</el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>
          
          <div v-else class="default-page">
            <div class="empty-state">
              <el-icon class="empty-icon"><View /></el-icon>
              <h3>欢迎使用教师工作台</h3>
              <p>请从左侧菜单选择功能</p>
            </div>
          </div>
        </div>
      </div>
    </div>

    <!-- 预约详情对话框 -->
    <el-dialog
      v-model="dialogVisible"
      title="预约详情"
      width="500px"
    >
      <div v-if="currentAppointment">
        <p><strong>学生姓名：</strong>{{ currentAppointment.studentName }}</p>
        <p><strong>性别：</strong>{{ currentAppointment.gender }}</p>
        <p><strong>年龄：</strong>{{ currentAppointment.age }}</p>
        <p><strong>联系电话：</strong>{{ currentAppointment.phone }}</p>
        <p><strong>预约时间：</strong>{{ currentAppointment.appointmentTime }}</p>
        <p><strong>咨询类型：</strong>{{ currentAppointment.consultationType }}</p>
        <p><strong>问题描述：</strong>{{ currentAppointment.description }}</p>
        <p><strong>状态：</strong>
          <el-tag v-if="currentAppointment.status === 'pending'" type="warning">待处理</el-tag>
          <el-tag v-else-if="currentAppointment.status === 'confirmed'" type="success">已确认</el-tag>
          <el-tag v-else-if="currentAppointment.status === 'completed'" type="info">已完成</el-tag>
          <el-tag v-else type="danger">已取消</el-tag>
        </p>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import { useUserStore } from '@/store/user'
import { House, Warning, Document, ChatDotRound, Calendar, Check, User, View, Delete, Search, Refresh } from '@element-plus/icons-vue'
import { ElMessage, ElDialog } from 'element-plus'
import request from '@/utils/request'
import * as echarts from 'echarts'

const router = useRouter()
const userStore = useUserStore()

const userInfo = userStore.userInfo
const activeMenu = ref('dashboard')
const currentPage = computed(() => {
  const menuMap = {
    'dashboard': '教师工作台',
    'high-risk': '高风险学生',
    'scale-records': '测评记录',
    'counseling': '心理咨询',
    'appointment': '预约管理',
    'activity': '心理活动'
  }
  return menuMap[activeMenu.value] || '首页'
})

// 图表引用
const riskChartRef = ref(null)
const scaleChartRef = ref(null)
let riskChart = null
let scaleChart = null

// 模拟数据
const highRiskList = ref([
  {
    id: 1,
    studentName: '张三',
    scaleType: 'SCL-90',
    totalScore: 85,
    riskLevel: 'high',
    testTime: '2025-03-03 14:30:00'
  },
  {
    id: 2,
    studentName: '李四',
    scaleType: '青少年抑郁自评量表',
    totalScore: 78,
    riskLevel: 'high',
    testTime: '2025-03-03 15:00:00'
  },
  {
    id: 3,
    studentName: '王五',
    scaleType: '学习压力评估量表',
    totalScore: 72,
    riskLevel: 'medium',
    testTime: '2025-03-03 16:00:00'
  }
])

const scaleRecords = ref([
  {
    id: 1,
    studentName: '张三',
    scaleType: 'SCL-90',
    totalScore: 85,
    riskLevel: 'high',
    testTime: '2025-03-03 14:30:00'
  },
  {
    id: 2,
    studentName: '李四',
    scaleType: '青少年抑郁自评量表',
    totalScore: 78,
    riskLevel: 'high',
    testTime: '2025-03-03 15:00:00'
  },
  {
    id: 3,
    studentName: '王五',
    scaleType: '学习压力评估量表',
    totalScore: 72,
    riskLevel: 'medium',
    testTime: '2025-03-03 16:00:00'
  },
  {
    id: 4,
    studentName: '赵六',
    scaleType: 'SCL-90',
    totalScore: 55,
    riskLevel: 'low',
    testTime: '2025-03-03 17:00:00'
  }
])

const riskSearch = ref('')
const recordsSearch = ref('')
const scaleType = ref('')
const appointmentSearch = ref('')
const counselingSearch = ref('')
const activitySearch = ref('')

// 预约列表
const appointmentList = ref([])
const dialogVisible = ref(false)
const currentAppointment = ref(null)

// 心理咨询列表
const counselingList = ref([
  {
    id: 1,
    studentName: '张三',
    counselor: '王老师',
    counselingTime: '2025-03-03 14:00:00',
    duration: '60分钟',
    content: '学生反映学习压力大，情绪低落',
    status: 'completed'
  },
  {
    id: 2,
    studentName: '李四',
    counselor: '王老师',
    counselingTime: '2025-03-04 15:00:00',
    duration: '45分钟',
    content: '学生人际关系问题',
    status: 'scheduled'
  },
  {
    id: 3,
    studentName: '王五',
    counselor: '李老师',
    counselingTime: '2025-03-05 10:00:00',
    duration: '60分钟',
    content: '学生情绪波动较大',
    status: 'pending'
  }
])

// 心理活动列表
const activityList = ref([
  {
    id: 1,
    title: '心理健康讲座',
    description: '邀请专业心理老师进行心理健康知识讲座',
    startTime: '2025-03-10 14:00:00',
    endTime: '2025-03-10 16:00:00',
    location: '学校大礼堂',
    participantCount: 120
  },
  {
    id: 2,
    title: '心理团体辅导',
    description: '针对高风险学生的团体辅导活动',
    startTime: '2025-03-15 15:00:00',
    endTime: '2025-03-15 17:00:00',
    location: '心理辅导室',
    participantCount: 15
  },
  {
    id: 3,
    title: '心理健康知识竞赛',
    description: '通过竞赛形式普及心理健康知识',
    startTime: '2025-03-20 10:00:00',
    endTime: '2025-03-20 12:00:00',
    location: '学校多功能厅',
    participantCount: 80
  }
])

// 加载预约列表
const loadAppointments = async () => {
  try {
    const response = await request.get('/api/appointment/list')
    if (response.data.code === 200) {
      appointmentList.value = response.data.data
    }
  } catch (error) {
    console.error('加载预约列表失败:', error)
    ElMessage.error('加载预约列表失败')
  }
}

// 加载高风险学生数据
const loadHighRiskStudents = async () => {
  try {
    const response = await request.get('/api/scale/high-risk')
    if (response.data.code === 200) {
      // 处理后端返回的数据格式
      if (response.data.data.records) {
        // 后端返回的是分页数据
        highRiskList.value = response.data.data.records.map(record => ({
          id: record.id,
          studentName: record.userName,
          scaleType: record.scaleType,
          totalScore: record.totalScore,
          riskLevel: record.riskLevel === '重度' ? 'high' : 'medium',
          testTime: record.createTime
        }))
      } else {
        // 后端返回的是直接数据列表
        highRiskList.value = response.data.data.map(record => ({
          id: record.id,
          studentName: record.userName,
          scaleType: record.scaleType,
          totalScore: record.totalScore,
          riskLevel: record.riskLevel === '重度' ? 'high' : 'medium',
          testTime: record.createTime
        }))
      }
    }
  } catch (error) {
    console.error('加载高风险学生数据失败:', error)
    ElMessage.error('加载高风险学生数据失败')
  }
}

// 查看预约详情
const viewAppointment = (appointment) => {
  currentAppointment.value = appointment
  dialogVisible.value = true
}

// 确认预约
const confirmAppointment = async (id) => {
  try {
    const response = await request.put(`/api/appointment/update-status/${id}?status=confirmed`)
    if (response.data.code === 200) {
      ElMessage.success('预约已确认')
      loadAppointments()
    } else {
      ElMessage.error(response.data.message || '确认失败')
    }
  } catch (error) {
    console.error('确认预约失败:', error)
    ElMessage.error('确认预约失败')
  }
}

// 取消预约
const cancelAppointment = async (id) => {
  try {
    const response = await request.put(`/api/appointment/update-status/${id}?status=cancelled`)
    if (response.data.code === 200) {
      ElMessage.success('预约已取消')
      loadAppointments()
    } else {
      ElMessage.error(response.data.message || '取消失败')
    }
  } catch (error) {
    console.error('取消预约失败:', error)
    ElMessage.error('取消预约失败')
  }
}

// 组件挂载时加载预约列表
onMounted(() => {
  if (activeMenu.value === 'appointment') {
    loadAppointments()
  }
})

const handleMenuSelect = (index) => {
  activeMenu.value = index
  // 当切换到预约管理菜单时，加载预约数据
  if (index === 'appointment') {
    loadAppointments()
  }
  // 当切换到高风险学生菜单时，加载高风险学生数据
  if (index === 'high-risk') {
    loadHighRiskStudents()
  }
}

const goToProfile = () => {
  router.push('/user-profile')
}

const handleLogout = () => {
  userStore.logout()
  ElMessage.success('退出登录成功')
  router.push('/')
}

// 初始化风险等级分布图表
const initRiskChart = () => {
  if (!riskChartRef.value) return
  
  riskChart = echarts.init(riskChartRef.value)
  
  const option = {
    title: {
      text: '风险等级分布',
      left: 'center'
    },
    tooltip: {
      trigger: 'item',
      formatter: '{a} <br/>{b}: {c} ({d}%)'
    },
    legend: {
      orient: 'vertical',
      left: 'left',
      data: ['高风险', '中风险', '低风险']
    },
    series: [
      {
        name: '风险等级',
        type: 'pie',
        radius: '60%',
        center: ['50%', '55%'],
        data: [
          { value: 3, name: '高风险' },
          { value: 4, name: '中风险' },
          { value: 4, name: '低风险' }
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
            const colorList = ['#f56c6c', '#e6a23c', '#67c23a']
            return colorList[params.dataIndex]
          }
        }
      }
    ]
  }
  
  riskChart.setOption(option)
  
  // 响应式处理
  window.addEventListener('resize', () => {
    riskChart.resize()
  })
}

// 初始化测评类型分布图表
const initScaleChart = () => {
  if (!scaleChartRef.value) return
  
  scaleChart = echarts.init(scaleChartRef.value)
  
  const option = {
    title: {
      text: '测评类型分布',
      left: 'center'
    },
    tooltip: {
      trigger: 'axis',
      axisPointer: {
        type: 'shadow'
      }
    },
    xAxis: {
      type: 'category',
      data: ['SCL-90', '抑郁量表', '压力量表', '焦虑量表', '睡眠量表', '人际关系'],
      axisLabel: {
        interval: 0,
        rotate: 30
      }
    },
    yAxis: {
      type: 'value',
      name: '测评次数'
    },
    series: [
      {
        name: '测评次数',
        type: 'bar',
        data: [4, 3, 2, 1, 1, 1],
        itemStyle: {
          color: '#409eff'
        }
      }
    ]
  }
  
  scaleChart.setOption(option)
  
  // 响应式处理
  window.addEventListener('resize', () => {
    scaleChart.resize()
  })
}

// 组件挂载时初始化图表
onMounted(() => {
  if (activeMenu.value === 'appointment') {
    loadAppointments()
  }
  
  // 延迟初始化图表，确保DOM已经渲染
  setTimeout(() => {
    initRiskChart()
    initScaleChart()
  }, 100)
})

// 组件卸载时销毁图表
onUnmounted(() => {
  if (riskChart) {
    riskChart.dispose()
  }
  if (scaleChart) {
    scaleChart.dispose()
  }
  
  // 移除事件监听器
  window.removeEventListener('resize', () => {
    if (riskChart) riskChart.resize()
    if (scaleChart) scaleChart.resize()
  })
})
</script>

<style scoped>
.teacher-home {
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
  color: #67c23a;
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
  color: #67c23a;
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

/* 高风险学生列表样式 */
.high-risk h2 {
  font-size: 18px;
  font-weight: bold;
  margin-bottom: 20px;
  color: #303133;
}

.risk-toolbar {
  display: flex;
  align-items: center;
  margin-bottom: 20px;
}

/* 测评记录样式 */
.scale-records h2 {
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