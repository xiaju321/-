import request from '@/utils/request'

export function tongjifenxiList(params) {
  return request({
    url: '/tongjifenxi/list',
    method: 'get',
    params
  })
}

export function tongjifenxiGet(id) {
  return request({
    url: `/tongjifenxi/${id}`,
    method: 'get'
  })
}

export function tongjifenxiAdd(data) {
  return request({
    url: '/tongjifenxi/add',
    method: 'post',
    data
  })
}

export function tongjifenxiUpdate(data) {
  return request({
    url: '/tongjifenxi/update',
    method: 'put',
    data
  })
}

export function tongjifenxiDelete(id) {
  return request({
    url: '/tongjifenxi/delete',
    method: 'delete',
    params: { id }
  })
}
