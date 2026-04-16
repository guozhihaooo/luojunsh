// 查询列表页接口
const getOrderDetailPage = (params) => {
  return $axios({
    url: '/client/order/page',
    method: 'get',
    params
  })
}

// 查看接口
const queryOrderDetailById = (id) => {
  return $axios({
    url: `/client/orderDetail/${id}`,
    method: 'get'
  })
}

// 取消，派送，完成接口
const editOrderDetail = (params) => {
  return $axios({
    url: '/client/order',
    method: 'put',
    data: { ...params }
  })
}
