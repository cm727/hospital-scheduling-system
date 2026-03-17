<template>
  <div class="login-container">
    <div class="login-content">
      <h3 class="login-title">医院排班系统</h3>
      <p class="login-desc">请选择角色登录</p>
      <div class="role-selector">
        <button class="role-btn" @click="loginAsRole('staff')">医院职工</button>
        <button class="role-btn" @click="loginAsRole('director')">科室主任</button>
        <button class="role-btn" @click="loginAsRole('admin')">管理员</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Login',
  methods: {
    loginAsRole(role) {
      alert('登录成功，角色：' + role)
      this.$router.push('/index')
    }
  }
}
</script>

<style>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #1976D2 0%, #2196F3 100%);
}

.login-content {
  background: white;
  border-radius: 12px;
  padding: 30px;
  text-align: center;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.1);
  width: 90%;
  max-width: 350px;
}

.login-title {
  font-size: 20px;
  font-weight: bold;
  color: #1976D2;
  margin-bottom: 10px;
}

.login-desc {
  font-size: 14px;
  color: #666;
  margin-bottom: 20px;
}

.role-selector {
  display: flex;
  flex-direction: column;
  gap: 10px;
  margin-top: 10px;
}

.role-btn {
  background-color: white;
  color: #1976D2;
  border: 2px solid #1976D2;
  border-radius: 25px;
  padding: 12px 24px;
  font-size: 16px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.role-btn:hover {
  background-color: #1976D2;
  color: white;
}
</style>