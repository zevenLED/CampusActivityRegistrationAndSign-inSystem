import request from '@/utils/request'

// 查询药品分类列表
export function listProductCategories(query) {
  return request({
    url: '/system/productCategories/list',
    method: 'get',
    params: query
  })
}

// 查询药品分类详细
export function getProductCategories(id) {
  return request({
    url: '/system/productCategories/' + id,
    method: 'get'
  })
}

// 新增药品分类
export function addProductCategories(data) {
  return request({
    url: '/system/productCategories',
    method: 'post',
    data: data
  })
}

// 修改药品分类
export function updateProductCategories(data) {
  return request({
    url: '/system/productCategories',
    method: 'put',
    data: data
  })
}

// 删除药品分类
export function delProductCategories(id) {
  return request({
    url: '/system/productCategories/' + id,
    method: 'delete'
  })
}
