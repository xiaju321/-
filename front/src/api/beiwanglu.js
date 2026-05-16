import request from '@/utils/request'

export function beiwangluList(params) {
  return request({
    url: '/beiwanglu/list',
    method: 'get',
    params
  })
}

export function beiwangluGet(id) {
  return request({
    url: `/beiwanglu/${id}`,
    method: 'get'
  })
}

export function beiwangluAdd(data) {
  return request({
    url: '/beiwanglu/add',
    method: 'post',
    data
  })
}

export function beiwangluUpdate(data) {
  return request({
    url: '/beiwanglu/update',
    method: 'put',
    data
  })
}

export function beiwangluDelete(id) {
  return request({
    url: '/beiwanglu/delete',
    method: 'delete',
    params: { id }
  })
}
