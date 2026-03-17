// pages/user/info/info.js
Page({
  data: {
    userInfo: {
      id: 1,
      name: '测试用户',
      phone: '13800138000',
      gender: '男',
      age: 30,
      idCard: '110101199001011234',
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
  
  editUserInfo() {
    // 编辑个人信息
    wx.showToast({
      title: '功能开发中',
      icon: 'none'
    });
  },
  
  goBack() {
    // 返回上一页
    wx.navigateBack({
      delta: 1
    });
  }
});