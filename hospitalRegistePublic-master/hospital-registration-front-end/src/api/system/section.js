import request from '@/utils/request'

// 科室列表
export function getSectionList(params) {
  return request({
    url: '/system/section/list',
    method: 'get',
    params
  })
}

// 获取科室详情
export function getSectionInfo(sectionId) {
  return request({
    url: `/system/section/${sectionId}`,
    method: 'get'
  })
}

// 新增科室
export function addSection(data) {
  return request({
    url: '/system/section',
    method: 'post',
    data
  })
}

// 修改科室
export function updateSection(data) {
  return request({
    url: '/system/section',
    method: 'put',
    data
  })
}

// 删除科室
export function deleteSection(sectionIds) {
  return request({
    url: '/system/section',
    method: 'delete',
    data: sectionIds
  })
}

// 导出科室
export function exportSection(params) {
  return request({
    url: '/system/section/export',
    method: 'get',
    params,
    responseType: 'blob'
  })
}
