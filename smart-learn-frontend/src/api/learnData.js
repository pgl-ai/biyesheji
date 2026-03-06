import request from '@/utils/request'

/**
 * 获取学生个人学情数据
 * @param {Number} studentId - 学生ID
 * @returns {Promise}
 */
export const getStudentLearnData = (studentId) => {
  return request({
    url: `/learn/data/student/${studentId}`,
    method: 'GET'
  })
}

/**
 * 获取班级学情数据（教师）
 * @param {String} className - 班级名称
 * @returns {Promise}
 */
export const getClassLearnData = (className) => {
  return request({
    url: `/learn/data/class/${className}`,
    method: 'GET'
  })
}