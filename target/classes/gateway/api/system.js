//公司信息接口
// 查询详情页接口
const getSystemPage = (params) => {
    return $axios({
        url: '/client/system/model',
        method: 'get',
        params
    })
}

// 新增接口
const SystemSave = (params) => {
    return $axios({
        url: `/client/system/save`,
        method: 'post',
        data: { ...params }
    })
}