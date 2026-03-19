import request from '@/utils/request'

// 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式列表
export function listCheckin(query) {
  return request({
    url: '/checkin/checkin/list',
    method: 'get',
    params: query
  })
}

// 查询学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式详细
export function getCheckin(checkinId) {
  return request({
    url: '/checkin/checkin/' + checkinId,
    method: 'get'
  })
}

// 新增学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
export function addCheckin(data) {
  return request({
    url: '/checkin/checkin',
    method: 'post',
    data: data
  })
}

// 修改学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
export function updateCheckin(data) {
  return request({
    url: '/checkin/checkin',
    method: 'put',
    data: data
  })
}

// 删除学校活动签到：记录用户实际参与活动的签到/签退信息、参与状态、签到方式
export function delCheckin(checkinId) {
  return request({
    url: '/checkin/checkin/' + checkinId,
    method: 'delete'
  })
}
