import request from '@/utils/request'

export function zhichuzhangdanList(params) {
  return request({
    url: '/zhichuzhangdan/list',
    method: 'get',
    params
  })
}

export function zhichuzhangdanGet(id) {
  return request({
    url: `/zhichuzhangdan/${id}`,
    method: 'get'
  })
}

export function zhichuzhangdanAdd(data) {
  return request({
    url: '/zhichuzhangdan/add',
    method: 'post',
    data
  })
}

export function zhichuzhangdanUpdate(data) {
  return request({
    url: '/zhichuzhangdan/update',
    method: 'put',
    data
  })
}

export function zhichuzhangdanDelete(id) {
  return request({
    url: '/zhichuzhangdan/delete',
    method: 'delete',
    params: { id }
  })
}

export function zhichuzhangdanStatistics(params) {
  return request({
    url: '/zhichuzhangdan/statistics',
    method: 'get',
    params
  })
}
