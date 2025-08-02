// 查询列表接口
const getCarouselPage = (params) => {
  return $axios({
    url: '/client/carousel/page',
    method: 'get',
    params
  })
}


const getlist = (params) => {
  return $axios({
    url: '/client/carousel/list',
    method: 'get',
    params
  })
}

// 修改接口
const editCarousel = (params) => {
  return $axios({
    url: '/client/carousel/edit',
    method: 'put',
    data: { ...params }
  })
}

// 新增接口
const addCarousel = (params) => {
  return $axios({
    url: '/client/carousel/add',
    method: 'post',
    data: { ...params }
  })
}

// 查询详情
const queryCarouselById = (id) => {
  return $axios({
    url: `/client/carousel/${id}`,
    method: 'get'
  })
}