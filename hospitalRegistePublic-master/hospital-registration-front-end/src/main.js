import Vue from 'vue'
import App from './App.vue'
import router from './router'
import store from './store'
import ElementUI from 'element-ui'
import 'element-ui/lib/theme-chalk/index.css'
import axios from 'axios'
import Cookies from 'js-cookie'
import 'normalize.css/normalize.css'

// 引入Element UI
Vue.use(ElementUI, {
    size: Cookies.get('size') || 'medium' // set element-ui default size
})

// 设置axios默认配置
axios.defaults.baseURL = process.env.VUE_APP_BASE_API
axios.defaults.timeout = 10000

// 请求拦截器
axios.interceptors.request.use(
    config => {
        // 添加token
        const token = Cookies.get('token')
        if (token) {
            config.headers['Authorization'] = 'Bearer ' + token
        }
        // 设置请求头
        config.headers['Content-Type'] = 'application/json;charset=UTF-8'
        return config
    },
    error => {
        console.error('请求错误:', error)
        return Promise.reject(error)
    }
)

// 响应拦截器
axios.interceptors.response.use(
    response => {
        return response
    },
    error => {
        console.error('响应错误:', error)
        ElementUI.Message.error('请求失败')
        return Promise.reject(error)
    }
)

// 将axios挂载到Vue原型上
Vue.prototype.$axios = axios
// 将Cookies挂载到Vue原型上
Vue.prototype.$cookies = Cookies

// 关闭生产模式下的提示
Vue.config.productionTip = false

// 全局错误处理，捕获并忽略音频播放错误
window.addEventListener('error', function(e) {
  if (e.message && e.message.includes('The play() request was interrupted by a call to pause()')) {
    // 忽略这个特定的音频错误
    e.preventDefault();
    return false;
  }
}, true);

// 路由守卫
router.beforeEach((to, from, next) => {
    // 页面标题
    document.title = to.meta.title || '医院排班管理系统'
    
    // 获取token
    const token = Cookies.get('token')
    
    // 登录页不需要验证
    if (to.path === '/login') {
        next()
        return
    }
    
    // 其他页面需要验证token
    if (!token) {
        next('/login')
        return
    }
    
    // 验证用户权限
    const userInfo = store.state.userInfo
    if (!userInfo.username) {
        // 重新获取用户信息
        store.dispatch('getMenuList').then(() => {
            next()
        }).catch(() => {
            next('/login')
        })
    } else {
        next()
    }
})

// 创建Vue实例
new Vue({
    el: '#app',
    router,
    store,
    render: h => h(App)
})