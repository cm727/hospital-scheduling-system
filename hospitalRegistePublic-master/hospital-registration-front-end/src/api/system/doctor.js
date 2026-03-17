import request from '@/utils/request'

// 医生列表
export function getDoctorList(params) {
  return request({
    url: '/system/doctor/list',
    method: 'get',
    params
  })
}

// 获取医生详情
export function getDoctorInfo(doctorId) {
  return request({
    url: `/system/doctor/${doctorId}`,
    method: 'get'
  })
}

// 新增医生
export function addDoctor(data) {
  return request({
    url: '/system/doctor',
    method: 'post',
    data
  })
}

// 修改医生
export function updateDoctor(data) {
  return request({
    url: '/system/doctor',
    method: 'put',
    data
  })
}

// 删除医生
export function deleteDoctor(doctorIds) {
  return request({
    url: '/system/doctor',
    method: 'delete',
    data: doctorIds
  })
}

// 导出医生
export function exportDoctor(params) {
  return request({
    url: '/system/doctor/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}
