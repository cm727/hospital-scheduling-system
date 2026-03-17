// pages/registrationDetail/registrationDetail.js
Page({
  data: {
    doctorInfo: {
      id: 1,
      name: '张医生',
      title: '主任医师',
      departmentId: 1,
      departmentName: '内科',
      avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20male%20chinese&image_size=square'
    },
    selectedDate: '',
    startDate: '',
    endDate: '',
    timeSlots: [
      {
        id: 1,
        timeSlot: '上午',
        maxNumber: 20,
        currentNumber: 5
      },
      {
        id: 2,
        timeSlot: '下午',
        maxNumber: 20,
        currentNumber: 8
      }
    ],
    selectedTimeSlot: 1,
    selectedVisitor: {},
    registrationFee: 50,
    consultationFee: 100,
    totalFee: 150
  },
  
  onLoad(options) {
    // 页面加载时获取医生信息和初始化日期
    if (options.doctorId) {
      this.getDoctorInfo(options.doctorId);
    }
    this.initDate();
    this.calculateTotalFee();
  },
  
  initDate() {
    // 初始化日期
    const today = new Date();
    const startDate = this.formatDate(today);
    const endDate = this.formatDate(new Date(today.getTime() + 30 * 24 * 60 * 60 * 1000));
    this.setData({
      selectedDate: startDate,
      startDate: startDate,
      endDate: endDate
    });
  },
  
  formatDate(date) {
    // 格式化日期
    const year = date.getFullYear();
    const month = (date.getMonth() + 1).toString().padStart(2, '0');
    const day = date.getDate().toString().padStart(2, '0');
    return `${year}-${month}-${day}`;
  },
  
  getDoctorInfo(doctorId) {
    // 模拟获取医生信息
    this.setData({
      doctorInfo: this.data.doctorInfo
    });
  },
  
  bindDateChange(e) {
    // 日期选择器变化
    this.setData({
      selectedDate: e.detail.value
    });
    this.getTimeSlots();
  },
  
  getTimeSlots() {
    // 模拟获取时间段
    this.setData({
      timeSlots: this.data.timeSlots
    });
  },
  
  selectTimeSlot(e) {
    // 选择时间段
    const timeSlotId = parseInt(e.currentTarget.dataset.timeSlotId);
    this.setData({
      selectedTimeSlot: timeSlotId
    });
  },
  
  goToChooseVisitor() {
    // 跳转到选择就诊人页面
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  calculateTotalFee() {
    // 计算总费用
    const totalFee = this.data.registrationFee + this.data.consultationFee;
    this.setData({
      totalFee: totalFee
    });
  },
  
  submitRegistration() {
    // 提交挂号
    if (!this.data.selectedVisitor.name) {
      wx.showToast({
        title: '请选择就诊人',
        icon: 'none'
      });
      return;
    }
    
    wx.showModal({
      title: '确认挂号',
      content: `确认挂 ${this.data.doctorInfo.name} 医生 ${this.data.selectedDate} ${this.data.timeSlots.find(item => item.id === this.data.selectedTimeSlot).timeSlot} 的号吗？`,
      success: (res) => {
        if (res.confirm) {
          // 模拟提交挂号
          wx.showToast({
            title: '挂号成功',
            icon: 'success'
          });
          
          // 跳转到挂号记录页面
          setTimeout(() => {
            wx.navigateTo({
              url: '../registrationRecord/registrationRecord'
            });
          }, 1500);
        }
      }
    });
  }
});