import request from '@/utils/request'

export function shouruzhangdanList(params) {
  return request({
    url: '/shouruzhangdan/list',
    method: 'get',
    params
  })
}

export function shouruzhangdanGet(id) {
  return request({
    url: `/shouruzhangdan/${id}`,
    method: 'get'
  })
}

export function shouruzhangdanAdd(data) {
  return request({
    url: '/shouruzhangdan/add',
    method: 'post',
    data
  })
}

export function shouruzhangdanUpdate(data) {
  return request({
    url: '/shouruzhangdan/update',
    method: 'put',
    data
  })
}

export function shouruzhangdanDelete(id) {
  return request({
    url: '/shouruzhangdan/delete',
    method: 'delete',
    params: { id }
  })
}

export function shouruzhangdanStatistics(params) {
  return request({
    url: '/shouruzhangdan/statistics',
    method: 'get',
    params
  })
}
