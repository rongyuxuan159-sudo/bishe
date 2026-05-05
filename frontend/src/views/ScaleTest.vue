<template>
  <div class="scale-test-container">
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
        <a href="#">心理测试</a>
        <span>/</span>
        <span class="current">答题</span>
      </div>
    </div>

    <div class="scale-content">
      <!-- 量表标题和介绍 -->
      <div class="scale-header">
        <h1 class="scale-title">{{ scaleTitle }}</h1>
        <p class="scale-description">
          {{ scaleDescription }}
        </p>
      </div>

      <!-- 题目加载中 -->
      <div v-if="!showResult && questions.length === 0" class="loading-section">
        <div class="loading-content">
          <el-icon class="loading-icon"><Loading /></el-icon>
          <p>题目加载中，请稍候...</p>
        </div>
      </div>

      <!-- 题目加载失败 -->
      <div v-else-if="!showResult && questions.length === 0" class="error-section">
        <div class="error-content">
          <el-icon class="error-icon"><Warning /></el-icon>
          <p>题目加载失败，请稍后重试</p>
          <button class="btn btn-primary" @click="loadQuestions">重新加载</button>
        </div>
      </div>

      <!-- 进度条 -->
      <div v-if="!showResult" class="progress-section">
        <div class="progress-bar">
          <div class="progress-track">
            <div class="progress-fill" :style="{ width: progressPercentage + '%' }"></div>
          </div>
          <div class="progress-text">
            进度：{{ currentQuestionIndex + 1 }} / {{ questions.length }}
          </div>
        </div>
      </div>

      <!-- 测评题目 -->
      <div v-if="!showResult" class="questions-section">
        <div class="question-item">
          <div class="question-header">
            <span class="question-number">第{{ currentQuestionIndex + 1 }}题</span>
          </div>
          <div class="question-content">
            <p>{{ currentQuestion?.title }}</p>
          </div>

          <div class="options-section">
            <div 
              v-for="(option, index) in currentQuestion?.options" 
              :key="index"
              class="option-item"
              :class="{ 'selected': formData.answers[currentQuestionIndex] === option.value }"
              @click="selectOption(option.value)"
            >
              <span class="option-label">{{ option.label }}</span>
            </div>
          </div>
        </div>
      </div>

      <!-- 结果展示 -->
      <div v-else class="result-section">
        <div class="result-header">
          <h2>测评结果</h2>
          <p class="result-date">{{ currentDate }}</p>
        </div>

        <div class="result-cards">
          <div class="result-card score-card">
            <h3>测评得分</h3>
            <div class="score-value">{{ resultData.totalScore }}<span class="score-unit">分</span></div>
            <div class="score-desc">{{ scaleTitle }} 总分</div>
          </div>

          <div class="result-card risk-card" :class="riskCardClass">
            <h3>风险等级</h3>
            <div class="risk-value">{{ resultData.riskLevel }}</div>
            <div class="risk-desc" :class="riskDescClass">{{ getRiskDescription(resultData.riskLevel) }}</div>
          </div>
        </div>

        <div class="advice-card">
          <div class="advice-header">
            <h3>专家建议</h3>
          </div>
          <div class="advice-content">
            <p>{{ resultData.advice }}</p>
          </div>
        </div>

        <div class="result-actions">
          <button class="btn btn-primary" @click="handleBack">
            返回首页
          </button>
          <button class="btn btn-secondary" @click="handleReTest">
            重新测评
          </button>
          <button 
            v-if="resultData.riskLevel === '中度' || resultData.riskLevel === '重度'" 
            class="btn btn-success" 
            @click="handleAppointment"
          >
            预约心理老师
          </button>
        </div>
      </div>

      <!-- 导航按钮 -->
      <div v-if="!showResult" class="navigation-buttons">
        <button 
          class="btn btn-secondary" 
          @click="prevQuestion"
          :disabled="currentQuestionIndex === 0"
        >
          上一页
        </button>
        <button 
          class="btn btn-primary" 
          @click="nextQuestion"
          :disabled="currentQuestionIndex === questions.length - 1"
        >
          下一页
        </button>
        <button 
          class="btn btn-success" 
          @click="handleSubmit"
          :disabled="!canSubmit"
        >
          提交测评
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElIcon } from 'element-plus'
import { Loading, Warning } from '@element-plus/icons-vue'
import { getScaleQuestions, submitScale } from '@/api/scale'
import { useUserStore } from '@/store/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const userInfo = computed(() => userStore.userInfo)
const isLoggedIn = computed(() => userStore.isLoggedIn)

const scaleType = ref('SCL-90 症状自评量表')
const questions = ref([])
const currentQuestionIndex = ref(0)
const submitting = ref(false)
const showResult = ref(false)
const formData = ref({
  answers: []
})

const resultData = ref({
  totalScore: 0,
  riskLevel: '',
  advice: ''
})

// 量表标题
const scaleTitle = computed(() => {
  const scaleTypeParam = route.params.type || route.query.type || 'SCL-90'
  const titleMap = {
    'SCL-90': 'SCL-90心理健康自评量表',
    '青少年抑郁自评量表': '青少年抑郁自评量表',
    '学习压力评估量表': '学习压力评估量表',
    '焦虑自评量表': '焦虑自评量表',
    '睡眠质量评估量表': '睡眠质量评估量表',
    '人际关系评估量表': '人际关系评估量表'
  }
  return titleMap[scaleTypeParam] || '心理健康自评量表'
})

// 量表描述
const scaleDescription = computed(() => {
  const scaleTypeParam = route.params.type || route.query.type || 'SCL-90'
  const descMap = {
    'SCL-90': 'SCL-90是世界上最著名的心理健康测试量表之一，包含90个项目，涵盖躯体化、强迫症状、人际关系敏感、抑郁、焦虑、敌对、恐怖、偏执、精神病性等9个维度，用于全面评估个体的心理健康水平。本测试结果仅供参考，不能作为诊断依据。',
    '青少年抑郁自评量表': '青少年抑郁自评量表专为青少年设计，包含20个项目，用于评估青少年的抑郁水平，帮助识别潜在的抑郁症状，早期发现和干预抑郁问题。本测试结果仅供参考，不能作为诊断依据。',
    '学习压力评估量表': '学习压力评估量表包含15个项目，用于评估学生的学习压力水平，帮助识别潜在的压力源，为学生提供压力管理建议。本测试结果仅供参考，不能作为诊断依据。',
    '焦虑自评量表': '焦虑自评量表包含20个项目，用于评估个体的焦虑水平，帮助识别潜在的焦虑症状，早期发现和干预焦虑问题。本测试结果仅供参考，不能作为诊断依据。',
    '睡眠质量评估量表': '睡眠质量评估量表包含10个项目，用于评估个体的睡眠质量，帮助识别潜在的睡眠问题，为改善睡眠质量提供建议。本测试结果仅供参考，不能作为诊断依据。',
    '人际关系评估量表': '人际关系评估量表包含15个项目，用于评估个体的人际关系状况，帮助识别潜在的人际关系问题，为改善人际关系提供建议。本测试结果仅供参考，不能作为诊断依据。'
  }
  return descMap[scaleTypeParam] || '本测试用于评估个体的心理健康水平，结果仅供参考，不能作为诊断依据。'
})

// 当前题目
const currentQuestion = computed(() => {
  return questions.value[currentQuestionIndex.value]
})

// 计算已答题数
const answeredCount = computed(() => {
  return formData.value.answers.filter(a => a !== undefined && a !== null).length
})

// 计算进度百分比
const progressPercentage = computed(() => {
  if (questions.value.length === 0) return 0
  return Math.round(((currentQuestionIndex.value + 1) / questions.value.length) * 100)
})

// 检查是否可以提交
const canSubmit = computed(() => {
  return formData.value.answers.length === questions.value.length &&
    formData.value.answers.every(a => a !== undefined && a !== null)
})

// 获取当前日期
const currentDate = computed(() => {
  const date = new Date()
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, '0')}-${String(date.getDate()).padStart(2, '0')}`
})

// 风险等级卡片类名
const riskCardClass = computed(() => {
  const level = resultData.value.riskLevel
  if (level === '正常') return 'risk-normal'
  if (level === '轻度') return 'risk-mild'
  if (level === '中度') return 'risk-moderate'
  if (level === '重度') return 'risk-severe'
  return ''
})

// 风险等级描述类名
const riskDescClass = computed(() => {
  const level = resultData.value.riskLevel
  if (level === '正常') return 'desc-normal'
  if (level === '轻度') return 'desc-mild'
  if (level === '中度') return 'desc-moderate'
  if (level === '重度') return 'desc-severe'
  return ''
})

// 获取风险等级描述
const getRiskDescription = (riskLevel) => {
  const descMap = {
    '正常': '心理状态良好',
    '轻度': '存在轻微心理困扰',
    '中度': '存在一定心理问题',
    '重度': '心理状态需要高度关注'
  }
  return descMap[riskLevel] || ''
}

// 加载题目
const loadQuestions = async () => {
  try {
    const scaleTypeParam = route.params.type || route.query.type || 'SCL-90'
    console.log('开始加载题目，scaleType:', scaleTypeParam)
    const response = await getScaleQuestions(scaleTypeParam)
    console.log('获取题目响应:', response)
    if (response.data.code === 200) {
      console.log('获取题目成功，数据:', response.data.data)
      // 处理选项数据，确保是数组格式
      const loadedQuestions = response.data.data.map(q => {
        try {
          q.options = typeof q.options === 'string' ? JSON.parse(q.options) : q.options
          console.log('解析选项成功:', q.options)
        } catch (e) {
          console.error('解析选项失败:', e)
          q.options = []
        }
        return q
      })
      questions.value = loadedQuestions
      formData.value.answers = new Array(questions.value.length).fill(null)
      console.log('题目加载完成，共', questions.value.length, '道题目')
    } else {
      console.error('获取题目失败，响应码:', response.data.code)
      ElMessage.error('加载题目失败，请稍后重试')
    }
  } catch (error) {
    console.error('加载题目失败:', error)
    ElMessage.error('加载题目失败，请稍后重试')
  }
}

// 选择选项
const selectOption = (value) => {
  formData.value.answers[currentQuestionIndex.value] = value
}

// 上一题
const prevQuestion = () => {
  if (currentQuestionIndex.value > 0) {
    currentQuestionIndex.value--
  }
}

// 下一题
const nextQuestion = () => {
  if (currentQuestionIndex.value < questions.value.length - 1) {
    // 检查当前题目是否已经选择了选项
    if (formData.value.answers[currentQuestionIndex.value] === null || formData.value.answers[currentQuestionIndex.value] === undefined) {
      ElMessage.warning('请选择当前题目的选项');
      return;
    }
    currentQuestionIndex.value++
  }
}

// 提交测评
const handleSubmit = async () => {
  if (!canSubmit.value) {
    ElMessage.warning('请完成所有题目后再提交')
    return
  }

  submitting.value = true
  try {
    const scaleTypeParam = route.params.type || route.query.type || 'SCL-90'
    // 确保选项值与后端评分逻辑匹配
    let processedAnswers = formData.value.answers
    
    // 检查并调整选项值范围
    if (scaleTypeParam === 'SCL-90' || scaleTypeParam === '学习压力评估量表' || scaleTypeParam === '人际关系评估量表') {
      // 这些量表后端期望1-5分，确保选项值在这个范围内
      processedAnswers = processedAnswers.map(answer => {
        // 如果选项值是0-4，转换为1-5
        if (answer >= 0 && answer <= 4) {
          return answer + 1
        }
        return answer
      })
    } else if (scaleTypeParam === '青少年抑郁自评量表' || scaleTypeParam === '睡眠质量评估量表') {
      // 这些量表后端期望0-3分，确保选项值在这个范围内
      processedAnswers = processedAnswers.map(answer => {
        // 如果选项值是1-4，转换为0-3
        if (answer >= 1 && answer <= 4) {
          return answer - 1
        }
        return answer
      })
    } else if (scaleTypeParam === '焦虑自评量表') {
      // 这个量表后端期望1-4分，确保选项值在这个范围内
      processedAnswers = processedAnswers.map(answer => {
        // 如果选项值是0-3，转换为1-4
        if (answer >= 0 && answer <= 3) {
          return answer + 1
        }
        return answer
      })
    }

    const requestData = {
      scaleType: scaleTypeParam,
      answers: JSON.stringify(processedAnswers)
    }

    console.log('提交测评数据:', requestData)
    const response = await submitScale(requestData)

    if (response.data.code === 200) {
      resultData.value = {
        totalScore: response.data.data.totalScore,
        riskLevel: response.data.data.riskLevel,
        advice: getAdviceByRiskLevel(response.data.data.riskLevel)
      }
      showResult.value = true
      ElMessage.success('测评提交成功')
    } else {
      ElMessage.error(response.data.message || '提交失败')
    }
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error('提交失败，请稍后重试')
  } finally {
    submitting.value = false
  }
}

// 根据风险等级获取建议
const getAdviceByRiskLevel = (riskLevel) => {
  const adviceMap = {
    '正常': '您的心理状态总体良好，建议保持良好的生活习惯和积极的心态。适当的运动、充足的睡眠和良好的社交关系有助于维持心理健康。',
    '轻度': '您目前有轻微的心理困扰，建议适当放松心情，增加户外活动，如有需要可咨询心理老师。可以尝试一些放松技巧，如深呼吸、冥想或瑜伽。',
    '中度': '您目前存在一定的心理问题，建议及时预约心理咨询师进行专业辅导。心理问题是可以通过专业帮助得到改善的，不要犹豫寻求支持。',
    '重度': '您的心理状态需要高度关注，建议立即联系心理咨询中心或专业机构寻求帮助。专业的心理干预可以帮助您度过困难时期，恢复心理健康。'
  }
  return adviceMap[riskLevel] || '建议咨询专业人士。'
}

// 返回首页
const handleBack = () => {
  router.push('/')
}

// 重新测评
const handleReTest = () => {
  showResult.value = false
  currentQuestionIndex.value = 0
  formData.value.answers = new Array(questions.value.length).fill(null)
}

// 预约心理老师
const handleAppointment = () => {
  router.push('/appointment')
}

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

// 组件挂载时加载题目
onMounted(() => {
  loadQuestions()
})
</script>

<style scoped>
/* 全局样式 */
.scale-test-container {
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
.scale-content {
  max-width: 1200px;
  margin: 20px auto;
  background-color: white;
  border-radius: 10px;
  padding: 30px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

/* 量表标题和介绍 */
.scale-header {
  text-align: center;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #ebeef5;
}

.scale-title {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 10px;
}

.scale-description {
  font-size: 14px;
  color: #606266;
  line-height: 1.5;
  max-width: 800px;
  margin: 0 auto;
}

/* 进度条 */
.progress-section {
  margin-bottom: 30px;
}

.progress-bar {
  position: relative;
  margin-bottom: 10px;
}

.progress-track {
  height: 8px;
  background-color: #f0f2f5;
  border-radius: 4px;
  overflow: hidden;
}

.progress-fill {
  height: 100%;
  background-color: #409eff;
  border-radius: 4px;
  transition: width 0.3s ease;
}

.progress-text {
  font-size: 14px;
  color: #606266;
  text-align: right;
  margin-top: 5px;
}

/* 加载区域 */
.loading-section,
.error-section {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 300px;
  background-color: #fafafa;
  border-radius: 8px;
  border: 1px solid #ebeef5;
  margin-bottom: 30px;
}

.loading-content,
.error-content {
  text-align: center;
  padding: 30px;
}

.loading-icon,
.error-icon {
  font-size: 48px;
  margin-bottom: 20px;
}

.loading-icon {
  color: #409eff;
  animation: spin 1s linear infinite;
}

.error-icon {
  color: #f56c6c;
}

@keyframes spin {
  from { transform: rotate(0deg); }
  to { transform: rotate(360deg); }
}

/* 题目区域 */
.questions-section {
  margin-bottom: 30px;
}

.question-item {
  padding: 30px;
  background-color: #fafafa;
  border-radius: 8px;
  border: 1px solid #ebeef5;
}

.question-header {
  margin-bottom: 20px;
}

.question-number {
  font-size: 16px;
  font-weight: bold;
  color: #409eff;
}

.question-content {
  margin-bottom: 30px;
}

.question-content p {
  font-size: 18px;
  color: #303133;
  line-height: 1.5;
  margin: 0;
}

.options-section {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.option-item {
  padding: 15px 20px;
  background-color: white;
  border: 1px solid #ebeef5;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.3s ease;
}

.option-item:hover {
  border-color: #409eff;
  background-color: #ecf5ff;
}

.option-item.selected {
  border-color: #409eff;
  background-color: #ecf5ff;
  color: #409eff;
  font-weight: 500;
}

.option-label {
  font-size: 16px;
  color: #606266;
}

.option-item.selected .option-label {
  color: #409eff;
}

/* 导航按钮 */
.navigation-buttons {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 40px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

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
}

.btn-primary:hover {
  background-color: #66b1ff;
}

.btn-primary:disabled {
  background-color: #c6e2ff;
  cursor: not-allowed;
}

.btn-secondary {
  background-color: #f5f7fa;
  color: #606266;
  border: 1px solid #dcdfe6;
}

.btn-secondary:hover {
  background-color: #ecf5ff;
  border-color: #c6e2ff;
  color: #409eff;
}

.btn-secondary:disabled {
  background-color: #f5f7fa;
  border-color: #ebeef5;
  color: #c0c4cc;
  cursor: not-allowed;
}

.btn-success {
  background-color: #67c23a;
  color: white;
}

.btn-success:hover {
  background-color: #85ce61;
}

.btn-success:disabled {
  background-color: #b3e698;
  cursor: not-allowed;
}

/* 结果区域 */
.result-section {
  padding: 20px 0;
}

.result-header {
  text-align: center;
  margin-bottom: 30px;
}

.result-header h2 {
  font-size: 24px;
  font-weight: bold;
  color: #303133;
  margin-bottom: 10px;
}

.result-date {
  font-size: 14px;
  color: #909399;
}

.result-cards {
  display: flex;
  gap: 20px;
  margin-bottom: 30px;
}

.result-card {
  flex: 1;
  text-align: center;
  padding: 30px 20px;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.score-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.risk-card {
  background-color: #f8f9fa;
  border: 1px solid #ebeef5;
}

.risk-normal {
  border-color: #67c23a;
  background-color: #f0f9eb;
}

.risk-mild {
  border-color: #e6a23c;
  background-color: #fdf6ec;
}

.risk-moderate {
  border-color: #f56c6c;
  background-color: #fef0f0;
}

.risk-severe {
  border-color: #909399;
  background-color: #f5f7fa;
}

.score-value {
  font-size: 36px;
  font-weight: bold;
  margin-bottom: 10px;
}

.score-unit {
  font-size: 18px;
  font-weight: normal;
  margin-left: 5px;
}

.score-desc {
  font-size: 14px;
  opacity: 0.9;
}

.risk-value {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 10px;
}

.risk-desc {
  font-size: 14px;
}

.desc-normal {
  color: #67c23a;
}

.desc-mild {
  color: #e6a23c;
}

.desc-moderate {
  color: #f56c6c;
}

.desc-severe {
  color: #909399;
}

/* 建议卡片 */
.advice-card {
  margin-bottom: 30px;
  border-radius: 10px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  padding: 20px;
  background-color: white;
}

.advice-header {
  margin-bottom: 15px;
  padding-bottom: 15px;
  border-bottom: 1px solid #ebeef5;
}

.advice-header h3 {
  font-size: 18px;
  font-weight: bold;
  color: #303133;
  margin: 0;
}

.advice-content {
  font-size: 16px;
  line-height: 1.8;
  color: #606266;
  padding: 10px 0;
}

.advice-content p {
  margin: 0;
  text-align: justify;
}

/* 结果操作按钮 */
.result-actions {
  text-align: center;
  margin-top: 30px;
  padding-top: 20px;
  border-top: 1px solid #ebeef5;
}

.result-actions .btn {
  margin: 0 10px;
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

  .scale-content {
    padding: 20px;
  }

  .result-cards {
    flex-direction: column;
  }

  .navigation-buttons {
    flex-direction: column;
    gap: 10px;
    align-items: stretch;
  }

  .navigation-buttons .btn {
    width: 100%;
  }

  .result-actions {
    flex-direction: column;
    gap: 10px;
  }

  .result-actions .btn {
    width: 100%;
    margin: 0;
  }
}
</style>
