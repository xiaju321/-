import request from '@/utils/request'

export function shishiJiankongList(params) {
  return request({
    url: '/shishi_jiankong/list',
    method: 'get',
    params
  })
}

export function shishiJiankongGet(id) {
  return request({
    url: `/shishi_jiankong/${id}`,
    method: 'get'
  })
}

export function shishiJiankongAdd(data) {
  return request({
    url: '/shishi_jiankong/add',
    method: 'post',
    data
  })
}

export function shishiJiankongUpdate(data) {
  return request({
    url: '/shishi_jiankong/update',
    method: 'put',
    data
  })
}

export function shishiJiankongDelete(id) {
  return request({
    url: '/shishi_jiankong/delete',
    method: 'delete',
    params: { id }
  })
}
