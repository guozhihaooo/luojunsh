// 售后服务案例接口
// 查询列表页接口
const getAfterSalesCasePageList = (params) => {
  return $axios({
    url: '/client/afterSalesCase/page',
    method: 'get',
    params
  })
}

// 查看接口
const queryAfterSalesCaseById = (id) => {
  return $axios({
    url: `/client/afterSalesCase/${id}`,
    method: 'get'
  })
}

// 增加点击量
const updateClickCount = (id) => {
  return $axios({
    url: `/client/afterSalesCase/updateClickCount/${id}`,
    method: 'put'
  })
}
