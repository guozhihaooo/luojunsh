//荣誉资质接口
// 查询列表页接口
const getHonorPage = (params) => {
  return $axios({
    url: '/admin/honor/page',
    method: 'get',
    params
  })
}

// 查看接口
const queryHonorById = (id) => {
  return $axios({
    url: `/admin/honor/${id}`,
    method: 'get'
  })
}

// 编辑接口
const editHonor = (params) => {
  return $axios({
    url: '/admin/honor/edit',
    method: 'put',
    data: { ...params }
  })
}


// 新增数据接口
const addHonor = (params) => {
  return $axios({
    url: '/admin/honor/add',
    method: 'post',
    data: { ...params }
  })
}
