// pages/registrationRecord/registrationRecord.js
Page({
  data: {
    departments: [
      {
        id: 1,
        name: '内科'
      },
      {
        id: 2,
        name: '外科'
      },
      {
        id: 3,
        name: '儿科'
      },
      {
        id: 4,
        name: '妇产科'
      },
      {
        id: 5,
        name: '眼科'
      }
    ],
    selectedDepartmentId: 1,
    doctors: [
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
    ],
    registrationList: [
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
  },
  
  onLoad(options) {
    // 页面加载时获取科室和医生列表
    if (options.departmentId) {
      this.setData({
        selectedDepartmentId: parseInt(options.departmentId)
      });
    }
    this.getDoctorsByDepartment();
    this.getRegistrationList();
  },
  
  selectDepartment(e) {
    // 选择科室
    const departmentId = parseInt(e.currentTarget.dataset.departmentId);
    this.setData({
      selectedDepartmentId: departmentId
    });
    this.getDoctorsByDepartment();
  },
  
  getDoctorsByDepartment() {
    // 模拟根据科室获取医生列表
    const doctors = this.data.doctors.filter(doctor => doctor.departmentId === this.data.selectedDepartmentId);
    this.setData({
      doctors: doctors
    });
  },
  
  getRegistrationList() {
    // 模拟获取挂号记录
    this.setData({
      registrationList: this.data.registrationList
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
    const department = this.data.departments.find(item => item.id === departmentId);
    return department ? department.name : '';
  }
});