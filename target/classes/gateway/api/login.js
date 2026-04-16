function loginApi(data) {
  return $axios({
    'url': '/client/employee/login',
    'method': 'post',
    data
  })
}

function logoutApi(){
  return $axios({
    'url': '/client/employee/logout',
    'method': 'post',
  })
}
