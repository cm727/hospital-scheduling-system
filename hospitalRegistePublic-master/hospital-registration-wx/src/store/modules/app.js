// 兼容H5环境
function getUni() {
  if (typeof globalThis.uni !== 'undefined') {
    return globalThis.uni;
  }
  return {
    getStorageSync: (key) => {
      try {
        const value = localStorage.getItem(key);
        return value ? JSON.parse(value) : '';
      } catch (e) {
        return '';
      }
    },
    setStorageSync: (key, value) => {
      try {
        localStorage.setItem(key, JSON.stringify(value));
      } catch (e) {
        console.error('LocalStorage error:', e);
      }
    },
    removeStorageSync: (key) => {
      try {
        localStorage.removeItem(key);
      } catch (e) {
        console.error('LocalStorage error:', e);
      }
    },
    getSystemInfo: (options) => {
      if (options && options.success) {
        options.success({
          platform: 'h5',
          screenWidth: window.screen.width,
          screenHeight: window.screen.height,
          windowWidth: window.innerWidth,
          windowHeight: window.innerHeight
        });
      }
    }
  };
}

const uni = getUni();

const app = {
  state: {
    token: uni.getStorageSync('token') || '',
    userInfo: uni.getStorageSync('userInfo') || null,
    role: uni.getStorageSync('role') || '',
    deviceInfo: uni.getStorageSync('deviceInfo') || null,
    // 角色权限配置
    permissions: {
      staff: ['login', 'viewPersonalSchedule', 'viewDepartmentSchedule', 'submitShiftRequest', 'feedbackScheduleIssue'],
      director: ['login', 'viewPersonalSchedule', 'viewDepartmentSchedule', 'scheduleStatistics', 'exportSchedule', 'approveShiftRequest', 'customShift', 'createSchedulePlan', 'editSchedulePlan'],
      admin: ['login', 'viewHospitalSchedule', 'handleDepartmentCoordination', 'queryOperationLog', 'systemUserManagement', 'systemConfiguration']
    }
  },
  
  mutations: {
    SET_TOKEN: (state, token) => {
      state.token = token
      uni.setStorageSync('token', token)
    },
    
    SET_USER_INFO: (state, userInfo) => {
      state.userInfo = userInfo
      uni.setStorageSync('userInfo', userInfo)
    },
    
    SET_ROLE: (state, role) => {
      state.role = role
      uni.setStorageSync('role', role)
    },
    
    SET_DEVICE_INFO: (state, deviceInfo) => {
      state.deviceInfo = deviceInfo
      uni.setStorageSync('deviceInfo', deviceInfo)
    },
    
    LOGOUT: (state) => {
      state.token = ''
      state.userInfo = null
      state.role = ''
      uni.removeStorageSync('token')
      uni.removeStorageSync('userInfo')
      uni.removeStorageSync('role')
    }
  },
  
  actions: {
    // 登录
    Login({ commit }, loginData) {
      return new Promise((resolve, reject) => {
        // 模拟登录
        setTimeout(() => {
          const token = 'test_token_' + Date.now()
          const { userInfo, role } = loginData
          commit('SET_TOKEN', token)
          commit('SET_USER_INFO', userInfo)
          commit('SET_ROLE', role)
          resolve({ token, userInfo, role })
        }, 500)
      })
    },
    
    // 登出
    Logout({ commit }) {
      return new Promise(resolve => {
        commit('LOGOUT')
        resolve()
      })
    },
    
    // 获取设备信息
    GetDeviceInfo({ commit }) {
      return new Promise(resolve => {
        uni.getSystemInfo({
          success: (res) => {
            commit('SET_DEVICE_INFO', res)
            resolve(res)
          },
          fail: (err) => {
            reject(err)
          }
        })
      })
    },
    
    // 检查权限
    CheckPermission({ state }, permission) {
      const role = state.role
      if (!role) return false
      return state.permissions[role] && state.permissions[role].includes(permission) || false;
    }
  }
}

export default app