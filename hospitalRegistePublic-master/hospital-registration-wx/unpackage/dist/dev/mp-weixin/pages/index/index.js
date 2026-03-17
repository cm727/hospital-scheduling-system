// pages/index/index.js
Page({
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
        departmentId: 1,
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20female%20chinese&image_size=square'
      },
      {
        id: 3,
        name: '王医生',
        title: '主治医师',
        departmentId: 2,
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20male%20chinese&image_size=square'
      }
    ]
  },
  
  onLoad() {
    // 页面加载时获取数据
    this.getHospitalList();
    this.getRecommendedDoctors();
  },
  
  getHospitalList() {
    // 模拟获取科室列表
    this.setData({
      hospitalList: this.data.hospitalList
    });
  },
  
  getRecommendedDoctors() {
    // 模拟获取推荐医生
    this.setData({
      recommendedDoctors: this.data.recommendedDoctors
    });
  },
  
  goToRegistration() {
    // 跳转到预约挂号页面
    wx.navigateTo({
      url: '../registrationRecord/registrationRecord'
    });
  },
  
  goToRegistrationRecord() {
    // 跳转到挂号记录页面
    wx.navigateTo({
      url: '../registrationRecord/registrationRecord'
    });
  },
  
  goToSchedulingRecord() {
    // 跳转到排班记录页面
    wx.navigateTo({
      url: '../schedulingRecord/schedulingRecord'
    });
  },
  
  goToInspectionReport() {
    // 跳转到检查报告页面
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  selectDepartment(e) {
    // 选择科室
    const department = e.currentTarget.dataset.department;
    wx.navigateTo({
      url: '../registrationRecord/registrationRecord?departmentId=' + department.id
    });
  },
  
  selectDoctor(e) {
    // 选择医生
    const doctor = e.currentTarget.dataset.doctor;
    wx.navigateTo({
      url: '../registrationDetail/registrationDetail?doctorId=' + doctor.id
    });
  },
  
  getDepartmentName(departmentId) {
    // 根据科室ID获取科室名称
    const department = this.data.hospitalList.find(item => item.id === departmentId);
    return department ? department.name : '';
  }
});