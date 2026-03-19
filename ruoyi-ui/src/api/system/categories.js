import request from '@/utils/request'

// 查询新闻分类列表
export function listCategories(query) {
  return request({
    url: '/system/categories/list',
    method: 'get',
    params: query
  })
}

// 查询新闻分类详细
export function getCategories(id) {
  return request({
    url: '/system/categories/' + id,
    method: 'get'
  })
}

// 新增新闻分类
export function addCategories(data) {
  return request({
    url: '/system/categories',
    method: 'post',
    data: data
  })
}

// 修改新闻分类
export function updateCategories(data) {
  return request({
    url: '/system/categories',
    method: 'put',
    data: data
  })
}

// 删除新闻分类
export function delCategories(id) {
  return request({
    url: '/system/categories/' + id,
    method: 'delete'
  })
}
