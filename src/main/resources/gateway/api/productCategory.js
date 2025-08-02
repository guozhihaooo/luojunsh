//产品类别请求配置
// 查询树结构输接口
const getCategoryList = (params) => {
  return $axios({
    url: '/client/product_category/list',
    method: 'get',
    params
  })
}
//查询产品列表数据接口
const getProductCategoryList = (params) => {
  return $axios({
    url: '/client/product_category/page',
    method: 'get',
    params
  })
}

// 编辑页面反查详情接口
const queryCategoryById = (id) => {
  return $axios({
    url: `/client/product_category/${id}`,
    method: 'get'
  })
}

// 删除当前列的接口
const deleCategory = (ids) => {
  return $axios({
    url: '/client/category',
    method: 'delete',
    params: { ids }
  })
}

// 修改接口
const editProductCategory = (params) => {
  return $axios({
    url: '/client/product_category/edit',
    method: 'put',
    data: { ...params }
  })
}

// 新增接口
const addProductCategory = (params) => {
  return $axios({
    url: '/client/product_category/add',
    method: 'post',
    data: { ...params }
  })
}

// 一级下拉接口
const getSelectList = (number) => {
  return $axios({
    url: `/client/product_category/select/${number}`,
    method: 'get'
  })
}

// 获取产品列表
const getProductList = (params) => {
  return $axios({
    url: '/client/product/page',
    method: 'get',
    params
  })
}
// 修改产品接口
const editProduct = (params) => {
  return $axios({
    url: '/client/product/edit',
    method: 'put',
    data: { ...params }
  })
}