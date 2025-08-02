// 查询列表数据
const getDocumentPage = (params) => {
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

