import request from '@/utils/request'

// 获取系统日志
export const getLogList = (params) => {
  return request({
    url: '/admin/log/list',
    method: 'get',
    params
  })
}

// 导出日志
export const exportLog = (params) => {
  return request({
    url: '/admin/log/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}