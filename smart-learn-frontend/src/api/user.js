import request from '@/utils/request'

/**
 * 用户登录
 * @param {Object} data - 登录参数
 * @returns {Promise}
 */
export const login = (data) => {
  return request({
    url: '/user/login',
    method: 'POST',
    data
  })
}

export const getUserInfo = (userId) => {
  return request({
    url: `/user/info/${userId}`,
    method: 'get'
  })
}
/**
 * 用户注册
 * @param {Object} data - 注册参数
 * @returns {Promise}
 */
export const register = (data) => {
  return request({
    url: '/user/register',
    method: 'POST',
    data
  })
}

/**
 * 修改密码
 * @param {Object} params - 修改密码参数
 * @returns {Promise}
 */
export const updatePassword = (params) => {
  return request({
    url: '/user/update-pwd',
    method: 'PUT',
    params
  })
}

/**
 * 获取用户列表（管理员）
 * @param {Object} params - 筛选参数
 * @returns {Promise}
 */
export const getUserList = (params) => {
  return request({
    url: '/admin/user/list',
    method: 'GET',
    params
  })
}

/**
 * 新增用户（管理员）
 * @param {Object} data - 用户信息
 * @returns {Promise}
 */
export const addUser = (data) => {
  return request({
    url: '/admin/user/add',
    method: 'POST',
    data
  })
}

/**
 * 编辑用户（管理员）
 * @param {Object} data - 用户信息
 * @returns {Promise}
 */
export const updateUser = (data) => {
  return request({
    url: '/admin/user/update',
    method: 'PUT',
    data
  })
}

/**
 * 删除用户（管理员）
 * @param {Number} userId - 用户ID
 * @returns {Promise}
 */
export const deleteUser = (userId) => {
  return request({
    url: `/admin/user/delete/${userId}`,
    method: 'DELETE'
  })
}

/**
 * 重置密码（管理员）
 * @param {Number} userId - 用户ID
 * @returns {Promise}
 */
export const resetPassword = (userId) => {
  return request({
    url: `/admin/user/reset-pwd/${userId}`,
    method: 'PUT'
  })
}