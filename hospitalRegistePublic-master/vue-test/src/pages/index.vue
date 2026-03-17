<template>
  <div class="index-container">
    <div class="header">
      <h1>医院排班系统</h1>
      <div class="user-info">
        <span>欢迎回来！</span>
        <button class="logout-btn" @click="logout">退出登录</button>
      </div>
    </div>
    <div class="content">
      <div class="welcome">
        <h2>首页</h2>
        <p>您已经成功登录医院排班系统</p>
      </div>
      <div class="menu">
        <div class="menu-item">
          <div class="menu-icon">📅</div>
          <div class="menu-text">智能排班</div>
        </div>
        <div class="menu-item">
          <div class="menu-icon">📋</div>
          <div class="menu-text">排班记录</div>
        </div>
        <div class="menu-item">
          <div class="menu-icon">🔄</div>
          <div class="menu-text">调班申请</div>
        </div>
        <div class="menu-item">
          <div class="menu-icon">💬</div>
          <div class="menu-text">排班反馈</div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Index',
  methods: {
    logout() {
      alert('退出登录')
      this.$router.push('/login')
    }
  }
}
</script>

<style>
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