// pages/login/login.js
Page({
  /**
   * 页面的初始数据
   */
  data: {
    selectedRole: '',
    loginForm: {
      username: '',
      password: ''
    },
    roles: [
      {
        value: 'staff',
        label: '医院职工',
        icon: '👨‍⚕️'
      },
      {
        value: 'director',
        label: '科室主任',
        icon: '👩‍💼'
      },
      {
        value: 'admin',
        label: '管理员',
        icon: '🛠️'
      }
    ]
  },

  /**
   * 生命周期函数--监听页面加载
   */
  onLoad: function (options) {
    // 检查是否已登录
    const token = wx.getStorageSync('token')
    if (token) {
      wx.showToast({
        title: '您已登录',
        icon: 'none'
      })
      this.redirectToHome()
    }
  },

  /**
   * 生命周期函数--监听页面显示
   */
  onShow: function () {

  },

  /**
   * 选择角色
   */
  selectRole: function (e) {
    this.setData({
      selectedRole: e.currentTarget.dataset.role
    })
  },

  /**
   * 处理登录
   */
  handleLogin: function () {
    const { selectedRole, loginForm } = this.data
    
    if (!selectedRole) {
      wx.showToast({
        title: '请选择角色',
        icon: 'none'
      })
      return
    }
    
    if (!loginForm.username || !loginForm.password) {
      wx.showToast({
        title: '请输入用户名和密码',
        icon: 'none'
      })
      return
    }
    
    wx.showLoading({
      title: '登录中...',
      mask: true
    })
    
    // 模拟登录
    setTimeout(() => {
      // 保存登录信息
      wx.setStorageSync('token', 'test_token_' + Date.now())
      wx.setStorageSync('userInfo', {
        username: loginForm.username,
        role: selectedRole
      })
      wx.setStorageSync('role', selectedRole)
      
      wx.hideLoading()
      wx.showToast({
        title: '登录成功',
        icon: 'success'
      })
      
      this.redirectToHome()
    }, 1000)
  },

  /**
   * 绑定用户名输入
   */
  bindUsernameInput: function (e) {
    this.setData({
      'loginForm.username': e.detail.value
    })
  },

  /**
   * 绑定密码输入
   */
  bindPasswordInput: function (e) {
    this.setData({
      'loginForm.password': e.detail.value
    })
  },

  /**
   * 跳转到首页
   */
  redirectToHome: function () {
    wx.switchTab({
      url: '/pages/index/index'
    })
  }
})