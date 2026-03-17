const index = {
  state: {
    hospitalList: [],
    doctorList: [],
    currentDepartmentId: null,
    registrationList: [],
    schedulingList: [],
    selectedDoctor: null,
    selectedDate: null,
    selectedTimeSlot: null
  },
  
  mutations: {
    SET_HOSPITAL_LIST: (state, hospitalList) => {
      state.hospitalList = hospitalList
    },
    
    SET_DOCTOR_LIST: (state, doctorList) => {
      state.doctorList = doctorList
    },
    
    SET_CURRENT_DEPARTMENT_ID: (state, departmentId) => {
      state.currentDepartmentId = departmentId
    },
    
    SET_REGISTRATION_LIST: (state, registrationList) => {
      state.registrationList = registrationList
    },
    
    SET_SCHEDULING_LIST: (state, schedulingList) => {
      state.schedulingList = schedulingList
    },
    
    SET_SELECTED_DOCTOR: (state, doctor) => {
      state.selectedDoctor = doctor
    },
    
    SET_SELECTED_DATE: (state, date) => {
      state.selectedDate = date
    },
    
    SET_SELECTED_TIME_SLOT: (state, timeSlot) => {
      state.selectedTimeSlot = timeSlot
    }
  },
  
  actions: {
    // 获取科室列表
    GetHospitalList({ commit }) {
      return new Promise((resolve, reject) => {
        uni.request({
          url: '/api/hospital/list',
          method: 'GET',
          success: (res) => {
            if (res.data.code === 200) {
              commit('SET_HOSPITAL_LIST', res.data.data)
              resolve(res.data.data)
            } else {
              reject(res.data.msg)
            }
          },
          fail: (err) => {
            // 模拟数据
            const mockData = [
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
            commit('SET_HOSPITAL_LIST', mockData)
            resolve(mockData)
          }
        })
      })
    },
    
    // 获取医生列表
    GetDoctorList({ commit }, departmentId) {
      return new Promise((resolve, reject) => {
        commit('SET_CURRENT_DEPARTMENT_ID', departmentId)
        uni.request({
          url: `/api/doctor/list?departmentId=${departmentId}`,
          method: 'GET',
          success: (res) => {
            if (res.data.code === 200) {
              commit('SET_DOCTOR_LIST', res.data.data)
              resolve(res.data.data)
            } else {
              reject(res.data.msg)
            }
          },
          fail: (err) => {
            // 模拟数据
            const mockData = [
              {
                id: 1,
                name: '张医生',
                title: '主任医师',
                departmentId: departmentId,
                avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20male%20chinese&image_size=square'
              },
              {
                id: 2,
                name: '李医生',
                title: '副主任医师',
                departmentId: departmentId,
                avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20female%20chinese&image_size=square'
              }
            ]
            commit('SET_DOCTOR_LIST', mockData)
            resolve(mockData)
          }
        })
      })
    },
    
    // 获取挂号记录
    GetRegistrationList({ commit }, userId) {
      return new Promise((resolve, reject) => {
        uni.request({
          url: `/api/registration/list?userId=${userId}`,
          method: 'GET',
          success: (res) => {
            if (res.data.code === 200) {
              commit('SET_REGISTRATION_LIST', res.data.data)
              resolve(res.data.data)
            } else {
              reject(res.data.msg)
            }
          },
          fail: (err) => {
            // 模拟数据
            const mockData = [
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
            commit('SET_REGISTRATION_LIST', mockData)
            resolve(mockData)
          }
        })
      })
    },
    
    // 获取排班记录
    GetSchedulingList({ commit }, doctorId) {
      return new Promise((resolve, reject) => {
        uni.request({
          url: `/api/scheduling/list?doctorId=${doctorId}`,
          method: 'GET',
          success: (res) => {
            if (res.data.code === 200) {
              commit('SET_SCHEDULING_LIST', res.data.data)
              resolve(res.data.data)
            } else {
              reject(res.data.msg)
            }
          },
          fail: (err) => {
            // 模拟数据
            const mockData = [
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
            commit('SET_SCHEDULING_LIST', mockData)
            resolve(mockData)
          }
        })
      })
    }
  }
}

export default index