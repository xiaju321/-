import request from '@/utils/request'

export function yonghuList(params) {
  return request({
    url: '/yonghu/list',
    method: 'get',
    params
  })
}

export function yonghuGet(id) {
  return request({
    url: `/yonghu/${id}`,
    method: 'get'
  })
}

export function yonghuAdd(data) {
  return request({
    url: '/yonghu/add',
    method: 'post',
    data
  })
}

export function yonghuUpdate(data) {
  return request({
    url: '/yonghu/update',
    method: 'put',
    data
  })
}

export function yonghuDelete(id) {
  return request({
    url: '/yonghu/delete',
    method: 'delete',
    params: { id }
  })
}

export function yonghuLogin(data) {
  return request({
    url: '/yonghu/login',
    method: 'post',
    data
  })
}

export function yonghuRegister(data) {
  return request({
    url: '/yonghu/register',
    method: 'post',
    data
  })
}
