import request from '@/utils/request'

/**
 * 获取量表题目列表
 * @param {string} scaleType - 量表类型，如 SCL-90
 * @returns {Promise} 题目列表
 */
export function getScaleQuestions(scaleType) {
  return request({
    url: '/api/scale/questions',
    method: 'get',
    params: { scaleType }
  })
}

/**
 * 提交心理测评
 * @param {Object} data - 测评数据
 * @param {string} data.scaleType - 量表类型
 * @param {string} data.answers - 答案 JSON 字符串
 * @returns {Promise} 提交结果
 */
export function submitScale(data) {
  return request({
    url: '/api/scale/submit',
    method: 'post',
    data
  })
}

/**
 * 获取测评记录列表
 * @param {Object} params - 查询参数
 * @param {number} params.page - 页码
 * @param {number} params.size - 每页数量
 * @returns {Promise} 测评记录列表
 */
export function getScaleRecords(params) {
  return request({
    url: '/api/scale/records',
    method: 'get',
    params
  })
}

/**
 * 获取高风险测评记录（教师权限）
 * @param {Object} params - 查询参数
 * @param {number} params.page - 页码，默认 1
 * @param {number} params.size - 每页数量，默认 10
 * @returns {Promise} 高风险记录列表
 */
export function getHighRiskRecords(params) {
  return request({
    url: '/api/scale/high-risk',
    method: 'get',
    params
  })
}

/**
 * 获取测评详情
 * @param {number} id - 记录 ID
 * @returns {Promise} 测评详情
 */
export function getScaleRecordDetail(id) {
  return request({
    url: `/api/scale/records/${id}`,
    method: 'get'
  })
}
