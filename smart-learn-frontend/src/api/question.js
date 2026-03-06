import request from '@/utils/request'

/**
 * 智能批改答题
 * @param {Object} data - 答题参数
 * @returns {Promise}
 */
export const submitAnswer = (data) => {
  return request({
    url: '/question/answer',
    method: 'POST',
    data
  })
}

/**
 * 根据知识点查询题目
 * @param {Object} params - 查询参数
 * @returns {Promise}
 */
export const listByKpId = (params) => {
  return request({
    url: '/question/list-by-kp',
    method: 'GET',
    params
  })
}

/**
 * 智能推荐题目
 * @param {Object} data - 推荐参数
 * @returns {Promise}
 */
export const recommendQuestion = (data) => {
  return request({
    url: '/recommend/question',
    method: 'POST',
    data
  })
}

/**
 * 统计学生知识点错题数
 * @param {Number} studentId - 学生ID
 * @returns {Promise}
 */
export const getErrorStat = (studentId) => {
  return request({
    url: `/error/question/stat/${studentId}`,
    method: 'GET'
  })
}

/**
 * 获取学生错题列表
 * @param {Number} studentId - 学生ID
 * @returns {Promise}
 */
export const getErrorList = (studentId) => {
  return request({
    url: `/error/question/list/${studentId}`,
    method: 'GET'
  })
}

/**
 * 标记错题已复习
 * @param {Number} eqId - 错题ID
 * @returns {Promise}
 */
export const markReview = (eqId) => {
  return request({
    url: `/error/question/review/${eqId}`,
    method: 'PUT'
  })
}

/**
 * 删除错题
 * @param {Number} eqId - 错题ID
 * @returns {Promise}
 */
export const deleteError = (eqId) => {
  return request({
    url: `/error/question/${eqId}`,
    method: 'DELETE'
  })
}

/**
 * 获取知识点列表
 * @returns {Promise}
 */
export const getKpList = () => {
  return request({
    url: '/knowledge-point/list',
    method: 'GET'
  })
}

/**
 * 获取试题列表（教师）
 * @param {Object} params - 筛选参数
 * @returns {Promise}
 */
export const getQuestionList = (params) => {
  return request({
    url: '/teacher/question/list',
    method: 'GET',
    params
  })
}

/**
 * 新增试题（教师）
 * @param {Object} data - 试题信息
 * @returns {Promise}
 */
export const addQuestion = (data) => {
  return request({
    url: '/teacher/question/add',
    method: 'POST',
    data
  })
}

/**
 * 编辑试题（教师）
 * @param {Object} data - 试题信息
 * @returns {Promise}
 */
export const updateQuestion = (data) => {
  return request({
    url: '/teacher/question/update',
    method: 'PUT',
    data
  })
}

/**
 * 删除试题（教师）
 * @param {Number} questionId - 试题ID
 * @returns {Promise}
 */
export const deleteQuestion = (questionId) => {
  return request({
    url: `/teacher/question/delete/${questionId}`,
    method: 'DELETE'
  })
}