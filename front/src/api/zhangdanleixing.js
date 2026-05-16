import request from '@/utils/request'

export function zhangdanleixingList(params) {
  return request({
    url: '/zhangdanleixing/list',
    method: 'get',
    params
  })
}

export function zhangdanleixingAll() {
  return request({
    url: '/zhangdanleixing/all',
    method: 'get'
  })
}

export function zhangdanleixingGet(id) {
  return request({
    url: `/zhangdanleixing/${id}`,
    method: 'get'
  })
}

export function zhangdanleixingAdd(data) {
  return request({
    url: '/zhangdanleixing/add',
    method: 'post',
    data
  })
}

export function zhangdanleixingUpdate(data) {
  return request({
    url: '/zhangdanleixing/update',
    method: 'put',
    data
  })
}

export function zhangdanleixingDelete(id) {
  return request({
    url: '/zhangdanleixing/delete',
    method: 'delete',
    params: { id }
  })
}
