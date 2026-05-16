import request from '@/utils/request'

export function yujingJiluList(params) {
  return request({
    url: '/yujing_jilu/list',
    method: 'get',
    params
  })
}

export function yujingJiluGet(id) {
  return request({
    url: `/yujing_jilu/${id}`,
    method: 'get'
  })
}

export function yujingJiluAdd(data) {
  return request({
    url: '/yujing_jilu/add',
    method: 'post',
    data
  })
}

export function yujingJiluUpdate(data) {
  return request({
    url: '/yujing_jilu/update',
    method: 'put',
    data
  })
}

export function yujingJiluDelete(id) {
  return request({
    url: '/yujing_jilu/delete',
    method: 'delete',
    params: { id }
  })
}
