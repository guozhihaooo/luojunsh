//产品请求配置
// 获取产品列表
const getClientProductList = (params) => {
    return $axios({
        url: '/client/product/page',
        method: 'get',
        params
    })
};

// 获取主推产品列表
const getRecommendedProductList = (params) => {
    return $axios({
        url: '/client/product/recommended',
        method: 'get',
        params
    })
};

// 编辑页面反查详情接口
const queryProductById = (id) => {
    return $axios({
        url: `/client/product/${id}`,
        method: 'get'
    })
};
