import request from '@/utils/request'

// 排班类型列表
export function getSchedulingTypeList(params) {
  return request({
    url: '/system/schedulingType/list',
    method: 'get',
    params
  })
}

// 获取排班类型详情
export function getSchedulingTypeInfo(typeId) {
  return request({
    url: `/system/schedulingType/${typeId}`,
    method: 'get'
  })
}

// 新增排班类型
export function addSchedulingType(data) {
  return request({
    url: '/system/schedulingType',
    method: 'post',
    data
  })
}

// 修改排班类型
export function updateSchedulingType(data) {
  return request({
    url: '/system/schedulingType',
    method: 'put',
    data
  })
}

// 删除排班类型
export function deleteSchedulingType(typeIds) {
  return request({
    url: '/system/schedulingType',
    method: 'delete',
    data: typeIds
  })
}

// 导出排班类型
export function exportSchedulingType(params) {
  return request({
    url: '/system/schedulingType/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}
