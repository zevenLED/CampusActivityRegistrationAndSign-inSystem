import request from '@/utils/request'

// 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果列表
export function listEnroll(query) {
  return request({
    url: '/enroll/enroll/list',
    method: 'get',
    params: query
  })
}

// 查询学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果详细
export function getEnroll(enrollId) {
  return request({
    url: '/enroll/enroll/' + enrollId,
    method: 'get'
  })
}

// 新增学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
export function addEnroll(data) {
  return request({
    url: '/enroll/enroll',
    method: 'post',
    data: data
  })
}

// 修改学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
export function updateEnroll(data) {
  return request({
    url: '/enroll/enroll',
    method: 'put',
    data: data
  })
}

// 删除学校活动报名：记录用户报名活动的基础信息、报名状态、审核结果
export function delEnroll(enrollId) {
  return request({
    url: '/enroll/enroll/' + enrollId,
    method: 'delete'
  })
}
