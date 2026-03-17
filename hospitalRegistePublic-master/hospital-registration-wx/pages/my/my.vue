<template>
  <div class="page-container">
    <!-- 用户信息 -->
    <div class="user-info">
      <div class="user-avatar">
        <img :src="userInfo.avatar" alt="用户头像" class="avatar-img" />
      </div>
      <div class="user-details">
        <div class="user-name">{{ userInfo.name }}</div>
        <div class="user-phone">{{ userInfo.phone }}</div>
      </div>
      <div class="user-edit" @click="goToUserInfo">
        <u-icon name="arrow-right" size="20" color="#fff" />
      </div>
    </div>
    
    <!-- 功能列表 -->
    <div class="section">
      <div class="function-group">
        <div class="function-item" @click="goToRegistrationRecord">
          <div class="function-icon">
            <img src="static/registrationRecord.png" alt="挂号记录" class="function-img" />
          </div>
          <div class="function-text">挂号记录</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
        <div class="function-item" @click="goToSchedulingRecord">
          <div class="function-icon">
            <img src="static/smartLeadingExamining.png" alt="排班记录" class="function-img" />
          </div>
          <div class="function-text">排班记录</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
        <div class="function-item" @click="goToPayRecord">
          <div class="function-icon">
            <img src="static/payRecord.png" alt="支付记录" class="function-img" />
          </div>
          <div class="function-text">支付记录</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
      </div>
    </div>
    
    <div class="section">
      <div class="function-group">
        <div class="function-item" @click="goToMyVisitors">
          <div class="function-icon">
            <img src="static/informationSearch.png" alt="我的访客" class="function-img" />
          </div>
          <div class="function-text">我的访客</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
        <div class="function-item" @click="goToSubscribeInfo">
          <div class="function-icon">
            <img src="static/subscribeInfo.png" alt="订阅信息" class="function-img" />
          </div>
          <div class="function-text">订阅信息</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
        <div class="function-item" @click="goToNucleicAcidPayStatus">
          <div class="function-icon">
            <img src="static/nucleicAcidTesting.png" alt="核酸检测" class="function-img" />
          </div>
          <div class="function-text">核酸检测</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
      </div>
    </div>
    
    <!-- 系统设置 -->
    <div class="section">
      <div class="function-group">
        <div class="function-item" @click="goToSettings">
          <div class="function-icon">
            <u-icon name="settings" size="24" color="#1976D2" />
          </div>
          <div class="function-text">系统设置</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
        <div class="function-item" @click="goToAbout">
          <div class="function-icon">
            <u-icon name="info-circle" size="24" color="#1976D2" />
          </div>
          <div class="function-text">关于我们</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
        <div class="function-item" @click="logout">
          <div class="function-icon">
            <u-icon name="logout" size="24" color="#F44336" />
          </div>
          <div class="function-text" style="color: #F44336;">退出登录</div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
      </div>
    </div>
    
    <!-- 版本信息 -->
    <div class="version-info">
      <div class="version-text">版本 1.0.0</div>
    </div>
  </div>
</template>

<script>
import { mapState, mapActions } from 'vuex'

export default {
  name: 'MyPage',
  data() {
    return {
      userInfo: {
        id: 1,
        name: '测试用户',
        phone: '13800138000',
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=user%20avatar%20friendly%20chinese&image_size=square'
      }
    }
  },
  computed: {
    ...mapState({
      userInfo: state => state.app.userInfo || {
        id: 1,
        name: '测试用户',
        phone: '13800138000',
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=user%20avatar%20friendly%20chinese&image_size=square'
      }
    })
  },
  mounted() {
    // 获取用户信息
    this.getUserInfo()
  },
  methods: {
    ...mapActions([
      'Logout'
    ]),
    
    getUserInfo() {
      // 从本地存储获取用户信息
      const userInfo = uni.getStorageSync('userInfo')
      if (userInfo) {
        this.userInfo = userInfo
      }
    },
    
    goToUserInfo() {
      // 跳转到个人信息页面
      uni.navigateTo({
        url: '/pages/user/info/info'
      })
    },
    
    goToRegistrationRecord() {
      // 跳转到挂号记录页面
      uni.navigateTo({
        url: '/pages/registrationRecord/registrationRecord'
      })
    },
    
    goToSchedulingRecord() {
      // 跳转到排班记录页面
      uni.navigateTo({
        url: '/pages/schedulingRecord/schedulingRecord'
      })
    },
    
    goToPayRecord() {
      // 跳转到支付记录页面
      uni.navigateTo({
        url: '/pages/payRecord/payRecord'
      })
    },
    
    goToMyVisitors() {
      // 跳转到我的访客页面
      uni.navigateTo({
        url: '/pages/myVisitors/myVisitors'
      })
    },
    
    goToSubscribeInfo() {
      // 跳转到订阅信息页面
      uni.navigateTo({
        url: '/pages/subscribeInfo/subscribeInfo'
      })
    },
    
    goToNucleicAcidPayStatus() {
      // 跳转到核酸检测支付状态页面
      uni.navigateTo({
        url: '/pages/nucleicAcidPayStatus/nucleicAcidPayStatus'
      })
    },
    
    goToSettings() {
      // 跳转到系统设置页面
      this.$utils.showToast('跳转到系统设置页面')
    },
    
    goToAbout() {
      // 跳转到关于我们页面
      this.$utils.showToast('跳转到关于我们页面')
    },
    
    logout() {
      // 退出登录
      uni.showModal({
        title: '退出登录',
        content: '确定要退出登录吗？',
        success: (res) => {
          if (res.confirm) {
            this.Logout().then(() => {
              this.$utils.showToast('退出登录成功')
              // 重新加载页面
              setTimeout(() => {
                uni.reLaunch({
                  url: '/pages/index/index'
                })
              }, 1000)
            })
          }
        }
      })
    }
  }
}
</script>

<style scoped>
.page-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.user-info {
  display: flex;
  align-items: center;
  padding: 32px 20px;
  background: linear-gradient(135deg, #1976D2 0%, #2196F3 100%);
  color: white;
  margin-bottom: 16px;
}

.user-avatar {
  margin-right: 16px;
}

.avatar-img {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  border: 3px solid rgba(255, 255, 255, 0.3);
}

.user-details {
  flex: 1;
}

.user-name {
  font-size: 20px;
  font-weight: bold;
  margin-bottom: 4px;
}

.user-phone {
  font-size: 14px;
  opacity: 0.9;
}

.user-edit {
  padding: 8px;
}

.section {
  background: white;
  margin-bottom: 16px;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.function-group {
  display: flex;
  flex-direction: column;
}

.function-item {
  display: flex;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
  transition: background-color 0.3s;
}

.function-item:last-child {
  border-bottom: none;
}

.function-item:hover {
  background-color: #f9f9f9;
}

.function-icon {
  margin-right: 16px;
  width: 32px;
  height: 32px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.function-img {
  width: 24px;
  height: 24px;
}

.function-text {
  flex: 1;
  font-size: 15px;
  color: #333;
}

.version-info {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 32px 20px;
  color: #999;
}

.version-text {
  font-size: 13px;
}
</style>