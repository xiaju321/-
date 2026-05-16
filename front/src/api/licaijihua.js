import request from '@/utils/request'

export function licaijihuaList(params) {
  return request({
    url: '/licaijihua/list',
    method: 'get',
    params
  })
}

export function licaijihuaGet(id) {
  return request({
    url: `/licaijihua/${id}`,
    method: 'get'
  })
}

export function licaijihuaAdd(data) {
  return request({
    url: '/licaijihua/add',
    method: 'post',
    data
  })
}

export function licaijihuaUpdate(data) {
  return request({
    url: '/licaijihua/update',
    method: 'put',
    data
  })
}

export function licaijihuaDelete(id) {
  return request({
    url: '/licaijihua/delete',
    method: 'delete',
    params: { id }
  })
}
