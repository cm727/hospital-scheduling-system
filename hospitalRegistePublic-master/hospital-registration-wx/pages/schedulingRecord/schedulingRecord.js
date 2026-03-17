// pages/schedulingRecord/schedulingRecord.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    loading: false,
    currentStatus: 'all',
    statusList: [
      { label: '全部', value: 'all' },
      { label: '已确认', value: '已确认' },
      { label: '待确认', value: '待确认' },
      { label: '已拒绝', value: '已拒绝' }
    ],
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
    schedulingList: [
      {
        id: 1,
        date: '2024-01-30',
        shiftType: '上午',
        status: '已确认',
        departmentId: 1,
        doctorName: '张医生'
      },
      {
        id: 2,
        date: '2024-01-31',
        shiftType: '下午',
        status: '已确认',
        departmentId: 1,
        doctorName: '张医生'
      },
      {
        id: 3,
        date: '2024-02-01',
        shiftType: '晚上',
        status: '已确认',
        departmentId: 1,
        doctorName: '张医生'
      },
      {
        id: 4,
        date: '2024-02-02',
        shiftType: '上午',
        status: '待确认',
        departmentId: 1,
        doctorName: '张医生'
      },
      {
        id: 5,
        date: '2024-02-03',
        shiftType: '下午',
        status: '待确认',
        departmentId: 1,
        doctorName: '张医生'
      }
    ],
    confirmedCount: 0,
    pendingCount: 0,
    nightShiftCount: 0
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    this.loadSchedulingList()
  },

  /**
   * 加载排班记录
   */
  loadSchedulingList: function () {
    this.setData({ loading: true })
    
    // 模拟获取排班记录
    setTimeout(() => {
      this.setData({
        loading: false
      })
      this.calculateStatistics()
    }, 500)
  },

  /**
   * 计算统计数据
   */
  calculateStatistics: function () {
    const schedulingList = this.data.schedulingList
    const confirmedCount = schedulingList.filter(function(item) {
      return item.status === '已确认'
    }).length
    const pendingCount = schedulingList.filter(function(item) {
      return item.status === '待确认'
    }).length
    const nightShiftCount = schedulingList.filter(function(item) {
      return item.shiftType === '晚上'
    }).length
    
    this.setData({
      confirmedCount: confirmedCount,
      pendingCount: pendingCount,
      nightShiftCount: nightShiftCount
    })
  },

  /**
   * 选择状态
   */
  selectStatus: function (e) {
    const status = e.currentTarget.dataset.status
    this.setData({
      currentStatus: status
    })
  },

  /**
   * 获取状态样式类
   */
  getStatusClass: function (status) {
    switch (status) {
      case '已确认':
        return 'status-confirmed'
      case '待确认':
        return 'status-pending'
      case '已拒绝':
        return 'status-rejected'
      default:
        return ''
    }
  },

  /**
   * 获取科室名称
   */
  getDepartmentName: function (departmentId) {
    const department = this.data.hospitalList.find(item => item.id === departmentId)
    return department ? department.name : '内科'
  },

  /**
   * 确认排班
   */
  confirmScheduling: function (e) {
    const item = e.currentTarget.dataset.item
    wx.showModal({
      title: '确认排班',
      content: '确定要确认该排班吗？',
      success: (res) => {
        if (res.confirm) {
          // 更新排班状态
          const updatedList = this.data.schedulingList.map(function(schedule) {
            if (schedule.id === item.id) {
              return Object.assign({}, schedule, { status: '已确认' })
            }
            return schedule
          })
          this.setData({
            schedulingList: updatedList
          })
          // 重新计算统计数据
          this.calculateStatistics()
          wx.showToast({
            title: '确认排班成功',
            icon: 'success'
          })
        }
      }
    })
  },

  /**
   * 申请排班
   */
  applyForScheduling: function () {
    wx.showToast({
      title: '跳转到排班申请页面',
      icon: 'none'
    })
  },

  /**
   * 查看排班日历
   */
  viewScheduleCalendar: function () {
    wx.showToast({
      title: '查看排班日历',
      icon: 'none'
    })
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
   * 获取筛选后的排班列表
   */
  getFilteredSchedulingList: function () {
    if (this.data.currentStatus === 'all') {
      return this.data.schedulingList
    }
    return this.data.schedulingList.filter(item => item.status === this.data.currentStatus)
  },

  /**
   * 获取总排班数
   */
  getTotalScheduling: function () {
    return this.data.schedulingList.length
  },

  /**
   * 获取已确认排班数
   */
  getConfirmedScheduling: function () {
    return this.data.schedulingList.filter(item => item.status === '已确认').length
  },

  /**
   * 获取待确认排班数
   */
  getPendingScheduling: function () {
    return this.data.schedulingList.filter(item => item.status === '待确认').length
  },

  /**
   * 获取夜班数
   */
  getNightShiftCount: function () {
    return this.data.schedulingList.filter(item => item.shiftType === '晚上' || item.shiftType === '夜班').length
  }
})
