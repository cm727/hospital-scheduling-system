// pages/index/index.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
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
    recommendedDoctors: [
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
        departmentId: 2,
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20female%20chinese&image_size=square'
      },
      {
        id: 3,
        name: '王医生',
        title: '主治医师',
        departmentId: 3,
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20male%20chinese%20young&image_size=square'
      }
    ]
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    // 页面加载时的初始化操作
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
  },

  /**
   * 选择科室
   */
  selectDepartment: function (e) {
    const department = e.currentTarget.dataset.department
    wx.navigateTo({
      url: `/pages/registrationRecord/registrationRecord?departmentId=${department.id}&departmentName=${encodeURIComponent(department.name)}`
    })
  },

  /**
   * 选择医生
   */
  selectDoctor: function (e) {
    const doctor = e.currentTarget.dataset.doctor
    wx.navigateTo({
      url: `/pages/registrationDetail/registrationDetail?doctorId=${doctor.id}&doctorName=${encodeURIComponent(doctor.name)}`
    })
  },

  /**
   * 跳转到预约挂号
   */
  goToRegistration: function () {
    wx.navigateTo({
      url: '/pages/registrationRecord/registrationRecord'
    })
  },

  /**
   * 跳转到挂号记录
   */
  goToRegistrationRecord: function () {
    wx.navigateTo({
      url: '/pages/registrationRecord/registrationRecord'
    })
  },

  /**
   * 跳转到排班记录
   */
  goToSchedulingRecord: function () {
    wx.navigateTo({
      url: '/pages/schedulingRecord/schedulingRecord'
    })
  },

  /**
   * 跳转到检查报告
   */
  goToInspectionReport: function () {
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    })
  },

  /**
   * 获取科室名称
   */
  getDepartmentName: function (departmentId) {
    const department = this.data.hospitalList.find(item => item.id === departmentId)
    return department ? department.name : '未知科室'
  }
})
