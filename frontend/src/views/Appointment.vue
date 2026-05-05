<template>
  <div class="appointment-container">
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
            <li><router-link to="/appointment" class="active">预约咨询</router-link></li>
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
        <span class="current">预约咨询</span>
      </div>
    </div>

    <div class="appointment-content">
      <!-- 页面标题 -->
      <div class="page-header">
        <h1>预约心理咨询</h1>
        <p>请填写以下信息，我们的心理老师会尽快与您联系</p>
      </div>

      <!-- 预约表单 -->
      <div class="appointment-form">
        <el-form
          ref="formRef"
          :model="appointmentForm"
          :rules="rules"
          label-width="120px"
          class="form"
        >
          <el-form-item label="姓名" prop="name">
            <el-input v-model="appointmentForm.name" placeholder="请输入您的姓名" />
          </el-form-item>

          <el-form-item label="性别" prop="gender">
            <el-radio-group v-model="appointmentForm.gender">
              <el-radio label="男">男</el-radio>
              <el-radio label="女">女</el-radio>
            </el-radio-group>
          </el-form-item>

          <el-form-item label="年龄" prop="age">
            <el-input v-model.number="appointmentForm.age" type="number" placeholder="请输入您的年龄" />
          </el-form-item>

          <el-form-item label="联系电话" prop="phone">
            <el-input v-model="appointmentForm.phone" placeholder="请输入您的联系电话" />
          </el-form-item>

          <el-form-item label="预约时间" prop="appointmentTime">
            <el-date-picker
              v-model="appointmentForm.appointmentTime"
              type="datetime"
              placeholder="选择预约时间"
              format="YYYY-MM-DD HH:mm"
              value-format="YYYY-MM-DD HH:mm:ss"
              style="width: 100%"
            />
          </el-form-item>

          <el-form-item label="咨询类型" prop="consultationType">
            <el-select v-model="appointmentForm.consultationType" placeholder="请选择咨询类型" style="width: 100%">
              <el-option label="个人咨询" value="个人咨询" />
              <el-option label="家庭咨询" value="家庭咨询" />
              <el-option label="团体咨询" value="团体咨询" />
            </el-select>
          </el-form-item>

          <el-form-item label="问题描述" prop="description">
            <el-input
              v-model="appointmentForm.description"
              type="textarea"
              placeholder="请简要描述您的问题"
              rows="4"
            />
          </el-form-item>

          <el-form-item>
            <el-button type="primary" @click="handleSubmit" :loading="submitting">提交预约</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElForm } from 'element-plus'
import { useUserStore } from '@/store/user'
import request from '@/utils/request'

const router = useRouter()
const userStore = useUserStore()
const formRef = ref(null)

const userInfo = computed(() => userStore.userInfo)
const isLoggedIn = computed(() => userStore.isLoggedIn)
const submitting = ref(false)

// 预约表单数据
const appointmentForm = reactive({
  name: '',
  gender: '',
  age: '',
  phone: '',
  appointmentTime: '',
  consultationType: '',
  description: ''
})

// 表单验证规则
const rules = {
  name: [
    { required: true, message: '请输入姓名', trigger: 'blur' }
  ],
  gender: [
    { required: true, message: '请选择性别', trigger: 'change' }
  ],
  age: [
    { required: true, message: '请输入年龄', trigger: 'blur' },
    { type: 'number', message: '年龄必须是数字', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' }
  ],
  appointmentTime: [
    { required: true, message: '请选择预约时间', trigger: 'change' }
  ],
  consultationType: [
    { required: true, message: '请选择咨询类型', trigger: 'change' }
  ],
  description: [
    { required: true, message: '请简要描述您的问题', trigger: 'blur' }
  ]
}

// 提交预约
const handleSubmit = async () => {
  if (!formRef.value) return
  
  try {
    await formRef.value.validate()
    
    submitting.value = true
    
    // 调用后端API提交预约
    const response = await request.post('/api/appointment/create', {
      studentName: appointmentForm.name,
      gender: appointmentForm.gender,
      age: appointmentForm.age,
      phone: appointmentForm.phone,
      appointmentTime: appointmentForm.appointmentTime,
      consultationType: appointmentForm.consultationType,
      description: appointmentForm.description
    })
    
    if (response.data.code === 200) {
      ElMessage.success('预约成功，我们的心理老师会尽快与您联系')
      submitting.value = false
      router.push('/')
    } else {
      ElMessage.error(response.data.message || '提交失败')
      submitting.value = false
    }
  } catch (error) {
    console.error('提交失败:', error)
    ElMessage.error('提交失败，请稍后重试')
    submitting.value = false
  }
}

// 重置表单
const resetForm = () => {
  formRef.value?.resetFields()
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
</script>

<style scoped>
.appointment-container {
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
.appointment-content {
  max-width: 800px;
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

/* 预约表单 */
.appointment-form {
  background-color: white;
  border-radius: 10px;
  padding: 30px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.form {
  margin-top: 20px;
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

  .appointment-content {
    padding: 0 10px;
  }

  .appointment-form {
    padding: 20px;
  }

  .page-header {
    padding: 30px 20px;
  }

  .page-header h1 {
    font-size: 24px;
  }
}
</style>