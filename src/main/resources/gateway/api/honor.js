// 查询列表数据
const getHonorPage = (params) => {
  return $axios({
    url: '/client/honor/page',
    method: 'get',
    params
  })
}

// 查询详情接口
const queryHonorById = (id) => {
  return $axios({
    url: `/client/honor/${id}`,
    method: 'get'
  })
}

// 增加点击量
const addHonorClick = (id) => {
  return $axios({
    url: `/client/honor/click/${id}`,
    method: 'post'
  })
}
