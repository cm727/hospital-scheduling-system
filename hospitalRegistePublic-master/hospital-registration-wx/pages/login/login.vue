<template>
  <view class="login-container">
    <view class="login-header">
      <u-avatar :src="'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=hospital%20logo%20minimalist%20blue%20cross&image_size=square'" size="120" shape="circle" bg-color="#fff"></u-avatar>
      <text class="login-title">医院排班系统</text>
      <text class="login-subtitle">请选择您的角色并登录</text>
    </view>
    
    <view class="login-content">
      <!-- 角色选择 -->
      <view class="role-selection">
        <u-grid :col="3" :gap="16">
          <u-grid-item 
            v-for="role in roles" 
            :key="role.value"
            :custom-style="{ 
              border: selectedRole === role.value ? '2rpx solid #1976D2' : '2rpx solid #e0e0e0',
              borderRadius: '12rpx',
              backgroundColor: selectedRole === role.value ? '#e3f2fd' : '#fff',
              padding: '20rpx'
            }"
            @click="selectedRole = role.value"
          >
            <view class="role-icon">{{ role.icon }}</view>
            <text class="role-name">{{ role.label }}</text>
          </u-grid-item>
        </u-grid>
      </view>
      
      <!-- 登录表单 -->
      <view class="login-form">
        <u-form :model="loginForm">
          <u-form-item label-width="0">
            <u-input 
              v-model="loginForm.username" 
              placeholder="请输入用户名" 
              prefix-icon="account" 
              :border="'bottom'"
              height="80"
            />
          </u-form-item>
          
          <u-form-item label-width="0">
            <u-input 
              v-model="loginForm.password" 
              placeholder="请输入密码" 
              prefix-icon="lock" 
              :border="'bottom'"
              type="password"
              height="80"
            />
          </u-form-item>
          
          <u-button 
            type="primary" 
            size="large" 
            @click="handleLogin" 
            :disabled="!selectedRole || !loginForm.username || !loginForm.password"
            :custom-style="{ marginTop: '40rpx' }"
          >
            登录
          </u-button>
        </u-form>
      </view>
      
      <!-- 测试账号提示 -->
      <view class="test-account">
        <view class="test-title">测试账号</view>
        <u-cell-group>
          <u-cell 
            v-for="(item, index) in testAccounts" 
            :key="index"
            :title="item.role"
            :value="item.info"
            :border-bottom="true"
          />
        </u-cell-group>
      </view>
    </view>
  </view>
</template>

<script>
import { userApi } from '../../api/api'

export default {
  name: 'LoginPage',
  data() {
    return {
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
      ],
      testAccounts: [
        {
          role: '医院职工',
          info: '用户名: staff | 密码: 123456'
        },
        {
          role: '科室主任',
          info: '用户名: director | 密码: 123456'
        },
        {
          role: '管理员',
          info: '用户名: admin | 密码: 123456'
        }
      ]
    }
  },
  mounted() {
    // 检查是否已登录
    if (uni.getStorageSync('token')) {
      uni.showToast({
        title: '您已登录'
      })
      this.redirectToHome()
    }
  },
  methods: {
    /**
     * 处理登录
     */
    handleLogin() {
      if (!this.selectedRole) {
        uni.showToast({
          title: '请选择角色',
          icon: 'none'
        })
        return
      }
      
      if (!this.loginForm.username || !this.loginForm.password) {
        uni.showToast({
          title: '请输入用户名和密码',
          icon: 'none'
        })
        return
      }
      
      uni.showLoading({
        title: '登录中...'
      })
      
      // 调用登录API
      userApi.login({
        username: this.loginForm.username,
        password: this.loginForm.password,
        loginType: 'MA'
      }).then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          // 保存token和用户信息
          uni.setStorageSync('token', res.token)
          uni.setStorageSync('userId', res.userInfo.userId)
          uni.setStorageSync('role', this.selectedRole)
          
          uni.showToast({
            title: '登录成功'
          })
          this.redirectToHome()
        } else {
          uni.showToast({
            title: '登录失败：' + res.msg,
            icon: 'none'
          })
        }
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误，请重试',
          icon: 'none'
        })
      })
    },
    
    /**
     * 跳转到首页
     */
    redirectToHome() {
      // 根据角色跳转到对应首页
      uni.switchTab({
        url: '/pages/index/index'
      })
    }
  }
}
</script>

<style scoped>
.login-container {
  min-height: 100vh;
  background-color: #f5f5f5;
  display: flex;
  flex-direction: column;
}

.login-header {
  text-align: center;
  padding: 60rpx 0 40rpx;
  background-color: #1976D2;
  color: white;
}

.login-title {
  font-size: 24px;
  font-weight: bold;
  margin-bottom: 8rpx;
  display: block;
}

.login-subtitle {
  font-size: 14px;
  opacity: 0.9;
  display: block;
}

.login-content {
  flex: 1;
  padding: 40rpx 30rpx;
}

.role-selection {
  margin-bottom: 40rpx;
}

.role-icon {
  font-size: 48rpx;
  margin-bottom: 12rpx;
  text-align: center;
}

.role-name {
  font-size: 14px;
  color: #333;
  text-align: center;
}

.login-form {
  background-color: white;
  border-radius: 12rpx;
  padding: 40rpx 30rpx;
  box-shadow: 0 2rpx 10rpx rgba(0, 0, 0, 0.1);
}

.test-account {
  margin-top: 40rpx;
  background-color: white;
  border-radius: 12rpx;
  padding: 24rpx;
  box-shadow: 0 2rpx 10rpx rgba(0, 0, 0, 0.1);
}

.test-title {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 16rpx;
}
</style>