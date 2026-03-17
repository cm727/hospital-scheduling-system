// pages/my/my.js
Page({
  data: {
    userInfo: {
      id: 1,
      name: '测试用户',
      phone: '13800138000',
      avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=user%20avatar%20friendly%20chinese&image_size=square'
    }
  },
  
  onLoad() {
    // 页面加载时获取用户信息
    this.getUserInfo();
  },
  
  getUserInfo() {
    // 模拟获取用户信息
    const userInfo = uni.getStorageSync('userInfo');
    if (userInfo) {
      this.setData({
        userInfo: userInfo
      });
    } else {
      // 如果没有用户信息，使用默认值
      this.setData({
        userInfo: this.data.userInfo
      });
    }
  },
  
  goToUserInfo() {
    // 跳转到个人信息页面
    wx.navigateTo({
      url: '../user/info/info'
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
  
  goToPayRecord() {
    // 跳转到缴费记录页面
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  goToInspectionReport() {
    // 跳转到检查报告页面
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  goToMyVisitors() {
    // 跳转到我的就诊人页面
    wx.navigateTo({
      url: '../myVisitors/myVisitors'
    });
  },
  
  goToCollectRecord() {
    // 跳转到收藏记录页面
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  goToEvaluateRecord() {
    // 跳转到评价记录页面
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  goToSettings() {
    // 跳转到设置页面
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  logout() {
    // 退出登录
    uni.showModal({
      title: '退出登录',
      content: '确定要退出登录吗？',
      success: (res) => {
        if (res.confirm) {
          // 清除登录状态
          uni.removeStorageSync('token');
          uni.removeStorageSync('userInfo');
          
          // 跳转到登录页面
          wx.reLaunch({
            url: '../index/index'
          });
        }
      }
    });
  }
});