<template>
  <div class="index-container">
    <div class="header">
      <h1>医院排班系统</h1>
      <div class="user-info">
        <span>{{ userInfo.name }}</span>
        <button class="logout-btn" @click="logout">退出登录</button>
      </div>
    </div>
    <div class="content">
      <div class="welcome">
        <h2>欢迎回来，{{ userInfo.name }}！</h2>
        <p>您的角色：{{ getRoleName(userInfo.role) }}</p>
      </div>
      <div class="menu">
        <!-- 智能排班 -->
        <div class="menu-item" @click="navigateTo('/scheduling')">
          <div class="menu-icon">📅</div>
          <div class="menu-text">智能排班</div>
        </div>
        
        <!-- 排班记录 -->
        <div class="menu-item" @click="navigateTo('/schedulingRecord')">
          <div class="menu-icon">📋</div>
          <div class="menu-text">排班记录</div>
        </div>
        
        <!-- 调班申请 -->
        <div class="menu-item" @click="navigateTo('/schedulingChange')">
          <div class="menu-icon">🔄</div>
          <div class="menu-text">调班申请</div>
        </div>
        
        <!-- 排班意愿 -->
        <div class="menu-item" @click="navigateTo('/schedulingWish')">
          <div class="menu-icon">💭</div>
          <div class="menu-text">排班意愿</div>
        </div>
        
        <!-- 考勤管理 -->
        <div class="menu-item" @click="navigateTo('/attendance')">
          <div class="menu-icon">📊</div>
          <div class="menu-text">考勤管理</div>
        </div>
        
        <!-- 工作量管理 -->
        <div class="menu-item" @click="navigateTo('/workload')">
          <div class="menu-icon">⚖️</div>
          <div class="menu-text">工作量管理</div>
        </div>
        
        <!-- 科室管理 -->
        <div class="menu-item" @click="navigateTo('/department')">
          <div class="menu-icon">🏥</div>
          <div class="menu-text">科室管理</div>
        </div>
        
        <!-- 医生管理 -->
        <div class="menu-item" @click="navigateTo('/doctor')">
          <div class="menu-icon">👨‍⚕️</div>
          <div class="menu-text">医生管理</div>
        </div>
        
        <!-- 用户管理 -->
        <div class="menu-item" @click="navigateTo('/user')">
          <div class="menu-icon">👥</div>
          <div class="menu-text">用户管理</div>
        </div>
        
        <!-- 排班问题反馈 -->
        <div class="menu-item" @click="navigateTo('/schedulingFeedback')">
          <div class="menu-icon">📝</div>
          <div class="menu-text">排班问题反馈</div>
        </div>
        
        <!-- 系统管理 -->
        <div class="menu-item" @click="navigateTo('/config')">
          <div class="menu-icon">⚙️</div>
          <div class="menu-text">系统管理</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Index',
  data() {
    return {
      userInfo: {
        name: '',
        role: ''
      }
    }
  },
  mounted() {
    this.getUserInfo()
  },
  methods: {
    getUserInfo() {
      const userInfo = uni.getStorageSync('userInfo')
      const role = uni.getStorageSync('role')
      if (userInfo) {
        this.userInfo = {
          name: userInfo.name,
          role: role
        }
      } else {
        // 测试数据，确保菜单显示
        this.userInfo = {
          name: '管理员测试账号',
          role: 'admin'
        }
      }
    },
    getRoleName(role) {
      const roleNames = {
        staff: '医院职工',
        director: '科室主任',
        admin: '管理员'
      }
      return roleNames[role] || role
    },
    logout() {
      uni.removeStorageSync('token')
      uni.removeStorageSync('userInfo')
      uni.removeStorageSync('role')
      uni.redirectTo({ url: '/login' })
    },
    navigateTo(path) {
      // 实际导航
      console.log('Navigate to:', path)
      uni.showToast({
        title: '导航到：' + path,
        duration: 1000
      })
      
      // 延迟导航，确保toast显示
      setTimeout(() => {
        uni.navigateTo({ 
          url: path
        })
      }, 1000)
    }
  }
}
</script>

<style scoped>
.index-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.header {
  background-color: #1976D2;
  color: white;
  padding: 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.header h1 {
  font-size: 18px;
  font-weight: bold;
}

.user-info {
  display: flex;
  align-items: center;
  gap: 12px;
}

.logout-btn {
  background-color: rgba(255, 255, 255, 0.2);
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 14px;
  cursor: pointer;
}

.content {
  padding: 20px;
}

.welcome {
  background: white;
  border-radius: 8px;
  padding: 20px;
  margin-bottom: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.welcome h2 {
  font-size: 18px;
  color: #333;
  margin-bottom: 8px;
}

.welcome p {
  font-size: 14px;
  color: #666;
}

.menu {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 16px;
  background: white;
  border-radius: 8px;
  padding: 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  margin-top: 20px;
}

.menu-item {
  background: white;
  border-radius: 8px;
  padding: 20px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 12px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  cursor: pointer;
  transition: all 0.3s;
}

.menu-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.12);
}

.menu-icon {
  font-size: 32px;
}

.menu-text {
  font-size: 16px;
  color: #333;
  font-weight: 500;
}
</style>