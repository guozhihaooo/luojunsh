// 查询列表数据
const getDocumentPage = (params) => {
  return $axios({
    url: '/client/document/page',
    method: 'get',
    params
  })
}

// 查询列表数据（带文章类型）
const getDocumentPageByType = (params) => {
  return $axios({
    url: '/client/document/page',
    method: 'get',
    params
  })
}



// 修改数据接口
const editDocument = (params) => {
  return $axios({
    url: '/client/document/edit',
    method: 'put',
    data: { ...params }
  })
}

// 新增数据接口
const addDocument = (params) => {
  return $axios({
    url: '/client/document/add',
    method: 'post',
    data: { ...params }
  })
}

// 查询详情接口
const queryDocumentById = (id) => {
  return $axios({
    url: `/client/document/${id}`,
    method: 'get'
  })
}

// 增加点击量
const addDocumentClick = (id) => {
  return $axios({
    url: `/client/document/click/${id}`,
    method: 'post'
  })
}

