import request from '@/utils/request'

export function yujingGuizeList(params) {
  return request({
    url: '/yujing_guize/list',
    method: 'get',
    params
  })
}

export function yujingGuizeGet(id) {
  return request({
    url: `/yujing_guize/${id}`,
    method: 'get'
  })
}

export function yujingGuizeAdd(data) {
  return request({
    url: '/yujing_guize/add',
    method: 'post',
    data
  })
}

export function yujingGuizeUpdate(data) {
  return request({
    url: '/yujing_guize/update',
    method: 'put',
    data
  })
}

export function yujingGuizeDelete(id) {
  return request({
    url: '/yujing_guize/delete',
    method: 'delete',
    params: { id }
  })
}
