import Vue from 'vue'
import Vuex from 'vuex'
import Cookies from 'js-cookie'
import request from '@/utils/request'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    // 用户信息
    userInfo: {
      username: '',
      nickname: '',
      avatar: '',
      roles: []
    },
    // 菜单列表
    menuList: [],
    // 权限列表
    permissionList: [],
    // 面包屑导航
    breadcrumbList: [],
    // 侧边栏展开状态
    sidebarOpened: true,
    // 加载状态
    loading: false,
    // 系统概览数据
    overviewData: {
      userCount: 0,
      doctorCount: 0,
      scheduleCount: 0,
      attendanceRate: 0
    }
  },
  mutations: {
    // 设置用户信息
    SET_USER_INFO(state, userInfo) {
      state.userInfo = userInfo
      // 存储用户信息到 cookie
      Cookies.set('userInfo', JSON.stringify(userInfo))
    },
    // 设置菜单列表
    SET_MENU_LIST(state, menuList) {
      state.menuList = menuList
    },
    // 设置权限列表
    SET_PERMISSION_LIST(state, permissionList) {
      state.permissionList = permissionList
    },
    // 设置面包屑导航
    SET_BREADCRUMB_LIST(state, breadcrumbList) {
      state.breadcrumbList = breadcrumbList
    },
    // 切换侧边栏展开状态
    TOGGLE_SIDEBAR(state) {
      state.sidebarOpened = !state.sidebarOpened
    },
    // 设置加载状态
    SET_LOADING(state, loading) {
      state.loading = loading
    },
    // 登出
    LOGOUT(state) {
      state.userInfo = {
        username: '',
        nickname: '',
        avatar: '',
        roles: []
      }
      state.menuList = []
      state.permissionList = []
      state.breadcrumbList = []
      // 清除 cookie
      Cookies.remove('userInfo')
      Cookies.remove('token')
    },
    // 设置系统概览数据
    SET_OVERVIEW_DATA(state, overviewData) {
      state.overviewData = overviewData
    }
  },
  actions: {
    // 登录
    login({ commit, dispatch }, userInfo) {
      return new Promise((resolve, reject) => {
        // 模拟登录，根据用户名判断角色
        setTimeout(() => {
          let roles = []
          let nickname = ''
          
          // 根据用户名判断角色
          if (userInfo.username === 'admin') {
            roles = ['admin']
            nickname = '系统管理员'
          } else if (userInfo.username === 'director') {
            roles = ['department_director']
            nickname = '科室主任'
          } else if (userInfo.username === 'staff') {
            roles = ['hospital_staff']
            nickname = '医院职工'
          } else if (userInfo.username === 'doctor1') {
            roles = ['doctor']
            nickname = '王医生'
          } else if (userInfo.username === 'patient1') {
            roles = ['patient']
            nickname = '张三（患者）'
          } else if (userInfo.username === 'reception1') {
            roles = ['reception']
            nickname = '前台工作人员'
          } else {
            roles = ['user']
            nickname = userInfo.username
          }
          
          commit('SET_USER_INFO', {
            username: userInfo.username,
            nickname: nickname,
            avatar: '',
            roles: roles
          })
          
          // 模拟生成 token
          const token = 'mock_token_' + userInfo.username
          Cookies.set('token', token)
          
          // 登录成功后获取菜单列表
          dispatch('getMenuList').then(() => {
            resolve()
          })
        }, 1000)
      })
    },
    // 登出
    logout({ commit, dispatch }) {
      return new Promise((resolve) => {
        commit('LOGOUT')
        // 跳转到登录页
        resolve()
      })
    },
    // 获取菜单列表
    getMenuList({ commit, state }) {
      return new Promise((resolve) => {
        // 模拟获取菜单，根据角色生成不同的菜单
        setTimeout(() => {
          let menuList = []
          const roles = state.userInfo.roles
          
          // 基础菜单（所有角色都有）
          const baseMenu = [
            {
              path: '/home',
              name: 'Home',
              title: '首页',
              icon: 'el-icon-s-home'
            },
            {
              path: '/profile',
              name: 'Profile',
              title: '个人信息',
              icon: 'el-icon-user'
            }
          ]
          
          // 根据角色添加不同的菜单
          if (roles.includes('admin')) {
            // 管理员菜单
            menuList = [
              ...baseMenu,
              {
                path: '/user',
                name: 'User',
                title: '用户管理',
                icon: 'el-icon-user'
              },
              {
                path: '/doctor',
                name: 'Doctor',
                title: '医生管理',
                icon: 'el-icon-s-custom'
              },
              {
                path: '/scheduling',
                name: 'Scheduling',
                title: '排班管理',
                icon: 'el-icon-s-operation'
              },
              {
                path: '/schedulingWish',
                name: 'SchedulingWish',
                title: '排班意愿管理',
                icon: 'el-icon-s-marketing'
              },
              {
                path: '/config',
                name: 'Config',
                title: '系统设置',
                icon: 'el-icon-setting'
              }
            ]
          } else if (roles.includes('doctor')) {
            // 医生菜单
            menuList = [
              ...baseMenu,
              {
                path: '/scheduling',
                name: 'Scheduling',
                title: '我的排班',
                icon: 'el-icon-s-operation'
              },
              {
                path: '/doctor/info',
                name: 'DoctorInfo',
                title: '个人信息',
                icon: 'el-icon-user'
              }
            ]
          } else if (roles.includes('patient')) {
            // 患者菜单
            menuList = [
              ...baseMenu,
              {
                path: '/scheduling',
                name: 'Scheduling',
                title: '排班查询',
                icon: 'el-icon-s-operation'
              },
              {
                path: '/patient/info',
                name: 'PatientInfo',
                title: '个人信息',
                icon: 'el-icon-user'
              }
            ]
          } else if (roles.includes('reception')) {
            // 前台菜单
            menuList = [
              ...baseMenu,
              {
                path: '/scheduling',
                name: 'Scheduling',
                title: '排班管理',
                icon: 'el-icon-s-operation'
              },
              {
                path: '/reception/patient',
                name: 'PatientManage',
                title: '患者管理',
                icon: 'el-icon-user'
              }
            ]
          } else if (roles.includes('department_director')) {
            // 科室主任菜单
            menuList = [
              ...baseMenu,
              {
                path: '/department',
                name: 'Department',
                title: '科室管理',
                icon: 'el-icon-office-building'
              },
              {
                path: '/doctor',
                name: 'Doctor',
                title: '医生管理',
                icon: 'el-icon-s-custom'
              },
              {
                path: '/scheduling',
                name: 'Scheduling',
                title: '排班管理',
                icon: 'el-icon-s-operation'
              },
              {
                path: '/schedulingWish',
                name: 'SchedulingWish',
                title: '排班意愿管理',
                icon: 'el-icon-s-marketing'
              }
            ]
          } else if (roles.includes('hospital_staff')) {
            // 医院职工菜单
            menuList = [
              ...baseMenu,
              {
                path: '/work',
                name: 'Work',
                title: '工作管理',
                icon: 'el-icon-s-order'
              },
              {
                path: '/scheduling',
                name: 'Scheduling',
                title: '排班查询',
                icon: 'el-icon-s-operation'
              },
              {
                path: '/schedulingWish',
                name: 'SchedulingWish',
                title: '排班意愿管理',
                icon: 'el-icon-s-marketing'
              }
            ]
          } else {
            // 普通用户菜单
            menuList = baseMenu
          }
          
          commit('SET_MENU_LIST', menuList)
          resolve(menuList)
        }, 500)
      })
    },
    // 获取系统概览数据
    getOverviewData({ commit }) {
      return new Promise((resolve, reject) => {
        request.get('/system/overview/data')
          .then(response => {
            if (response && response.data && response.data.code === 200) {
              const data = response.data.data
              commit('SET_OVERVIEW_DATA', data)
              resolve(data)
            } else {
              reject(new Error('获取系统概览数据失败'))
            }
          })
          .catch(error => {
            console.error('获取系统概览数据失败:', error)
            reject(error)
          })
      })
    }
  },
  getters: {
    // 获取用户信息
    userInfo: state => state.userInfo,
    // 获取菜单列表
    menuList: state => state.menuList,
    // 获取权限列表
    permissionList: state => state.permissionList,
    // 获取面包屑导航
    breadcrumbList: state => state.breadcrumbList,
    // 获取侧边栏展开状态
    sidebarOpened: state => state.sidebarOpened,
    // 获取加载状态
    loading: state => state.loading,
    // 获取系统概览数据
    overviewData: state => state.overviewData
  }
})
