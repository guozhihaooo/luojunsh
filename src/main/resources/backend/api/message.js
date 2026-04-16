// 留言分页查询
const getMessageList = (params) => {
    return $axios({
        url: '/admin/message/page',
        method: 'get',
        params
    })
}

// 删除留言
const deleteMessage = (id) => {
    return $axios({
        url: '/admin/message/' + id,
        method: 'delete'
    })
}
