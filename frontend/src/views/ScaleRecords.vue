<template>
  <div class="scale-records-container">
    <el-card class="records-card">
      <template #header>
        <div class="card-header">
          <span>测评记录</span>
        </div>
      </template>

      <el-table :data="records" style="width: 100%">
        <el-table-column prop="id" label="记录ID" width="80" />
        <el-table-column prop="scaleType" label="量表类型" width="120" />
        <el-table-column prop="totalScore" label="总分" width="80" />
        <el-table-column prop="riskLevel" label="风险等级">
          <template #default="scope">
            <el-tag :type="getRiskTagType(scope.row.riskLevel)">
              {{ scope.row.riskLevel }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="测评时间" width="180" />
        <el-table-column label="操作" width="120">
          <template #default="scope">
            <el-button size="small" @click="viewDetail(scope.row)">查看详情</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        v-if="total > 0"
        :current-page="page"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="size"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        style="margin-top: 20px"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getScaleRecords } from '@/api/scale'

const records = ref([])
const page = ref(1)
const size = ref(10)
const total = ref(0)

const loadRecords = async () => {
  try {
    const response = await getScaleRecords({ page: page.value, size: size.value })
    if (response.data.code === 200) {
      records.value = response.data.data.records
      total.value = response.data.data.total
    }
  } catch (error) {
    console.error('加载记录失败:', error)
    ElMessage.error('加载记录失败')
  }
}

const getRiskTagType = (riskLevel) => {
  if (riskLevel === '正常') return 'success'
  if (riskLevel === '轻度') return 'warning'
  if (riskLevel === '中度' || riskLevel === '重度') return 'danger'
  return 'info'
}

const viewDetail = (row) => {
  // 跳转到详情页面
  console.log('查看详情:', row)
}

const handleSizeChange = (newSize) => {
  size.value = newSize
  loadRecords()
}

const handleCurrentChange = (newPage) => {
  page.value = newPage
  loadRecords()
}

onMounted(() => {
  loadRecords()
})
</script>

<style scoped>
.scale-records-container {
  padding: 20px;
  background-color: #f5f7fa;
  min-height: 100vh;
}

.records-card {
  max-width: 1000px;
  margin: 0 auto;
}

.card-header {
  font-size: 18px;
  font-weight: bold;
}
</style>
