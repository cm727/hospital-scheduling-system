import request from '@/utils/request'

// 排班列表
export function getSchedulingList(params) {
  return request({
    url: '/system/scheduling/list',
    method: 'get',
    params
  })
}

// 获取排班详情
export function getSchedulingInfo(schedulingId) {
  return request({
    url: `/system/scheduling/${schedulingId}`,
    method: 'get'
  })
}

// 新增排班
export function addScheduling(data) {
  return request({
    url: '/system/scheduling',
    method: 'post',
    data
  })
}

// 修改排班
export function updateScheduling(data) {
  return request({
    url: '/system/scheduling',
    method: 'put',
    data
  })
}

// 删除排班
export function deleteScheduling(schedulingIds) {
  return request({
    url: '/system/scheduling',
    method: 'delete',
    data: schedulingIds
  })
}

// 导出排班
export function exportScheduling(params) {
  return request({
    url: '/system/scheduling/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}

// 排班意愿列表
export function getSchedulingWishList(params) {
  return request({
    url: '/system/schedulingWish/list',
    method: 'get',
    params
  })
}

// 新增排班意愿
export function addSchedulingWish(data) {
  return request({
    url: '/system/schedulingWish',
    method: 'post',
    data
  })
}

// 修改排班意愿
export function updateSchedulingWish(data) {
  return request({
    url: '/system/schedulingWish',
    method: 'put',
    data
  })
}

// 删除排班意愿
export function deleteSchedulingWish(wishIds) {
  return request({
    url: '/system/schedulingWish',
    method: 'delete',
    data: wishIds
  })
}
