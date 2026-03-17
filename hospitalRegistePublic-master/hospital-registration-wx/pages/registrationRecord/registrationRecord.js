// pages/registrationRecord/registrationRecord.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    loading: false,
    registrationLoading: false,
    currentDepartmentId: null,
    hospitalList: [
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
    ],
    doctorList: [],
    registrationList: []
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    this.initData(options)
  },

  /**
   * 初始化数据
   */
  initData: function (options) {
    // 如果有科室参数，优先选择该科室
    const departmentId = options.departmentId
    if (departmentId) {
      this.setData({
        currentDepartmentId: parseInt(departmentId)
      })
      this.loadDoctors(parseInt(departmentId))
    } else if (this.data.hospitalList.length > 0) {
      // 默认选择第一个科室
      this.setData({
        currentDepartmentId: this.data.hospitalList[0].id
      })
      this.loadDoctors(this.data.hospitalList[0].id)
    }
    // 获取挂号记录
    this.loadRegistrationList()
  },

  /**
   * 加载医生列表
   */
  loadDoctors: function (departmentId) {
    this.setData({ loading: true })
    
    // 模拟获取医生列表
    setTimeout(() => {
      const doctorList = [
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
      
      this.setData({
        doctorList: doctorList,
        loading: false
      })
    }, 500)
  },

  /**
   * 加载挂号记录
   */
  loadRegistrationList: function () {
    this.setData({ registrationLoading: true })
    
    // 模拟获取挂号记录
    setTimeout(() => {
      const registrationList = [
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
      
      this.setData({
        registrationList: registrationList,
        registrationLoading: false
      })
    }, 500)
  },

  /**
   * 选择科室
   */
  selectDepartment: function (e) {
    const department = e.currentTarget.dataset.department
    this.setData({
      currentDepartmentId: department.id
    })
    this.loadDoctors(department.id)
  },

  /**
   * 查看医生排班
   */
  viewDoctorSchedule: function (e) {
    const doctor = e.currentTarget.dataset.doctor
    wx.navigateTo({
      url: `/pages/registrationDetail/registrationDetail?doctorId=${doctor.id}&doctorName=${encodeURIComponent(doctor.name)}`
    })
  },

  /**
   * 查看挂号详情
   */
  viewRegistrationDetail: function (e) {
    const item = e.currentTarget.dataset.item
    wx.navigateTo({
      url: `/pages/registrationDetail/registrationDetail?registrationId=${item.id}`
    })
  },

  /**
   * 获取科室名称
   */
  getDepartmentName: function (departmentId) {
    const department = this.data.hospitalList.find(item => item.id === departmentId)
    return department ? department.name : '未知科室'
  },

  /**
   * 生命周期函数--监听页面初次渲染完成
   */
  onReady: function () {
    // 页面初次渲染完成
  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow: function () {
    // 页面显示时的操作
  },

  /**
   * 生命周期函数--监听页面隐藏
   */
  onHide: function () {
    // 页面隐藏时的操作
  },

  /**
   * 生命周期函数--监听页面卸载
   */
  onUnload: function () {
    // 页面卸载时的操作
  },

  /**
   * 页面相关事件处理函数--监听用户下拉动作
   */
  onPullDownRefresh: function () {
    // 下拉刷新操作
  },

  /**
   * 页面上拉触底事件的处理函数
   */
  onReachBottom: function () {
    // 上拉触底操作
  },

  /**
   * 用户点击右上角分享
   */
  onShareAppMessage: function () {
    // 分享操作
  }
})
