import request from '@/utils/request'

export function yonghuFengxianList(params) {
  return request({
    url: '/yonghu_fengxian/list',
    method: 'get',
    params
  })
}

export function yonghuFengxianGet(id) {
  return request({
    url: `/yonghu_fengxian/${id}`,
    method: 'get'
  })
}

export function yonghuFengxianAdd(data) {
  return request({
    url: '/yonghu_fengxian/add',
    method: 'post',
    data
  })
}

export function yonghuFengxianUpdate(data) {
  return request({
    url: '/yonghu_fengxian/update',
    method: 'put',
    data
  })
}

export function yonghuFengxianDelete(id) {
  return request({
    url: '/yonghu_fengxian/delete',
    method: 'delete',
    params: { id }
  })
}
