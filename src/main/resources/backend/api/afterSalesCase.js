// 售后服务案例接口
// 查询列表页接口
const getAfterSalesCasePage = (params) => {
  return $axios({
    url: '/admin/afterSalesCase/page',
    method: 'get',
    params
  })
}

// 查看接口
const queryAfterSalesCaseById = (id) => {
  return $axios({
    url: `/admin/afterSalesCase/${id}`,
    method: 'get'
  })
}

// 编辑接口
const editAfterSalesCase = (params) => {
  return $axios({
    url: '/admin/afterSalesCase/edit',
    method: 'put',
    data: { ...params }
  })
}

// 新增数据接口
const addAfterSalesCase = (params) => {
  return $axios({
    url: '/admin/afterSalesCase/add',
    method: 'post',
    data: { ...params }
  })
}
