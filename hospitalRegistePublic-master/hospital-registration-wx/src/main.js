import Vue from 'vue'
import VueRouter from 'vue-router'
import App from './App.vue'
import router from './router'

Vue.use(VueRouter)
Vue.config.productionTip = false

const app = new Vue({
  el: '#app',
  render: h => h(App),
  router
})

console.log('Vue app created successfully!')
console.log('Router instance:', router)
console.log('Available routes:', router.options.routes)

// 全局方法
Vue.prototype.$api = {
  // 模拟API调用
  getHospitalList() {
    return new Promise(resolve => {
      setTimeout(() => {
        resolve({
          code: 200,
          data: [
            {
              id: 1,
              name: '内科',
              description: '内科诊疗服务'
            },
            {
              id: 2,
              name: '外科',
              description: '外科诊疗服务'
            },
            {
              id: 3,
              name: '儿科',
              description: '儿科诊疗服务'
            },
            {
              id: 4,
              name: '妇产科',
              description: '妇产科诊疗服务'
            },
            {
              id: 5,
              name: '眼科',
              description: '眼科诊疗服务'
            }
          ]
        })
      }, 300)
    })
  },
  
  getDoctorList(departmentId) {
    return new Promise(resolve => {
      setTimeout(() => {
        resolve({
          code: 200,
          data: [
            {
              id: 1,
              name: '张医生',
              title: '主任医师',
              departmentId: 1,
              avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20male%20chinese&image_size=square'
            },
            {
              id: 2,
              name: '李医生',
              title: '副主任医师',
              departmentId: 1,
              avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20female%20chinese&image_size=square'
            }
          ]
        })
      }, 300)
    })
  },
  
  getSchedulingList(doctorId, date) {
    return new Promise(resolve => {
      setTimeout(() => {
        resolve({
          code: 200,
          data: [
            {
              id: 1,
              doctorId: doctorId,
              date: date,
              timeSlot: '上午',
              maxNumber: 20,
              currentNumber: 5
            },
            {
              id: 2,
              doctorId: doctorId,
              date: date,
              timeSlot: '下午',
              maxNumber: 20,
              currentNumber: 8
            }
          ]
        })
      }, 300)
    })
  },
  
  submitRegistration(data) {
    return new Promise(resolve => {
      setTimeout(() => {
        resolve({
          code: 200,
          data: {
            registrationId: Date.now(),
            status: 'success'
          }
        })
      }, 500)
    })
  },
  
  getRegistrationList(userId) {
    return new Promise(resolve => {
      setTimeout(() => {
        resolve({
          code: 200,
          data: [
            {
              id: 1,
              hospitalName: '内科',
              doctorName: '张医生',
              date: '2024-01-30',
              timeSlot: '上午',
              status: '已挂号'
            },
            {
              id: 2,
              hospitalName: '外科',
              doctorName: '王医生',
              date: '2024-02-01',
              timeSlot: '下午',
              status: '已挂号'
            }
          ]
        })
      }, 300)
    })
  },
  
  getSchedulingListByDoctor(doctorId) {
    return new Promise(resolve => {
      setTimeout(() => {
        resolve({
          code: 200,
          data: [
            {
              id: 1,
              date: '2024-01-30',
              shiftType: '上午',
              status: '已确认'
            },
            {
              id: 2,
              date: '2024-01-31',
              shiftType: '下午',
              status: '已确认'
            },
            {
              id: 3,
              date: '2024-02-01',
              shiftType: '晚上',
              status: '已确认'
            }
          ]
        })
      }, 300)
    })
  }
}

// 全局工具方法
Vue.prototype.$utils = {
  formatDate(date) {
    const d = new Date(date)
    return `${d.getFullYear()}-${(d.getMonth() + 1).toString().padStart(2, '0')}-${d.getDate().toString().padStart(2, '0')}`
  },
  
  showToast(title, duration = 2000) {
    alert(title)
  },
  
  showLoading(title = '加载中') {
    console.log('Loading:', title)
  },
  
  hideLoading() {
    console.log('Loading hidden')
  }
}

// 全局变量
const uni = {
  setStorageSync(key, value) {
    localStorage.setItem(key, JSON.stringify(value))
  },
  getStorageSync(key) {
    const value = localStorage.getItem(key)
    return value ? JSON.parse(value) : null
  },
  removeStorageSync(key) {
    localStorage.removeItem(key)
  },
  showToast(options) {
    alert(options.title)
  },
  showLoading(options) {
    console.log('Loading:', options.title)
  },
  hideLoading() {
    console.log('Loading hidden')
  },
  navigateTo(options) {
    router.push(options.url)
  },
  redirectTo(options) {
    router.replace(options.url)
  },
  switchTab(options) {
    router.push(options.url)
  },
  request(options) {
    return new Promise((resolve, reject) => {
      fetch(options.url, {
        method: options.method || 'GET',
        headers: options.header || {},
        body: options.data ? JSON.stringify(options.data) : null
      })
      .then(response => response.json())
      .then(data => resolve({ statusCode: 200, data }))
      .catch(error => reject(error))
    })
  }
}

// 全局变量
Vue.prototype.$uni = uni
// 全局uni对象
window.uni = uni