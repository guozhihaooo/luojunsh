/* 自定义trim */
function trim (str) {
  return str == undefined ? "" : str.replace(/(^\s*)|(\s*$)/g, "")
}

//获取url地址上面的参数
function requestUrlParam(argname){
  var url = location.href
  var arrStr = url.substring(url.indexOf("?")+1).split("&")
  for(var i =0;i<arrStr.length;i++)
  {
      var loc = arrStr[i].indexOf(argname+"=")
      if(loc!=-1){
          return arrStr[i].replace(argname+"=","").replace("?","")
      }
  }
  return ""
}

/**
 * 设置编辑器图片上传（已废弃，保留为空函数兼容旧页面）
 * 图片上传已改为保存时由 uploadEditorImages 处理
 */
function setupEditorImageUpload(editor) {
  // 不再需要粘贴/拖拽时拦截上传
}

/**
 * 扫描HTML内容中的base64图片，自动上传到服务器
 * 所有图片上传完成后，通过callback返回替换后的HTML
 *
 * @param {string} html - 富文本编辑器内容（可能含base64图片）
 * @param {function} callback - 处理完成回调，参数为处理后的HTML
 */
function uploadEditorImages(html, callback) {
  // 没有base64图片，直接返回
  if (html.indexOf('data:image/') === -1) {
    callback(html);
    return;
  }

  var temp = document.createElement('div');
  temp.innerHTML = html;
  var imgs = temp.querySelectorAll('img[src^="data:image/"]');
  if (imgs.length === 0) {
    callback(html);
    return;
  }

  var total = imgs.length;
  var done = 0;

  // 逐个上传base64图片
  for (var i = 0; i < imgs.length; i++) {
    (function(img, index) {
      var src = img.getAttribute('src');
      var blob = dataURItoBlob(src);
      var formData = new FormData();
      formData.append('file', blob, 'image_' + Date.now() + '_' + index + '.png');

      $axios({
        url: '/common/upload',
        method: 'post',
        data: formData,
        headers: { 'Content-Type': 'multipart/form-data' },
        timeout: 60000
      }).then(function(res) {
        if (res.code === 1) {
          img.setAttribute('src', '/common/download?name=' + res.data);
        }
      }).catch(function(err) {
        console.log('图片上传失败:', err);
      }).finally(function() {
        done++;
        if (done >= total) {
          // 提取处理后的HTML（过滤掉无效的嵌套标签）
          var result = temp.innerHTML;
          callback(result);
        }
      });
    })(imgs[i], i);
  }
}

function dataURItoBlob(dataURI) {
  var byteString = atob(dataURI.split(',')[1]);
  var mimeString = dataURI.split(',')[0].split(':')[1].split(';')[0];
  var ab = new ArrayBuffer(byteString.length);
  var ia = new Uint8Array(ab);
  for (var i = 0; i < byteString.length; i++) {
    ia[i] = byteString.charCodeAt(i);
  }
  return new Blob([ab], {type: mimeString});
}
