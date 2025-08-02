//产品请求配置
// 获取产品列表
const getProductList = (params) => {
    return $axios({
        url: '/client/product/page',
        method: 'get',
        params
    })
}

// 编辑页面反查详情接口
const queryProductById = (id) => {
    return $axios({
        url: `/client/product/${id}`,
        method: 'get'
    })
}

// 修改接口
const editProduct = (params) => {
    return $axios({
        url: '/client/product/edit',
        method: 'put',
        data: { ...params }
    })
}

// 新增接口
const addProduct= (params) => {
    return $axios({
        url: '/client/product/add',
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