<template>
  <div class="test-container">
    <h1>测试页面</h1>
    <p>这是一个测试页面，用于验证小程序的基本功能。</p>
    
    <div class="menu">
      <div class="menu-item" @click="navigateTo('/scheduling')">
        <div class="menu-icon">📅</div>
        <div class="menu-text">智能排班</div>
      </div>
      <div class="menu-item" @click="navigateTo('/schedulingRecord')">
        <div class="menu-icon">📋</div>
        <div class="menu-text">排班记录</div>
      </div>
      <div class="menu-item" @click="navigateTo('/schedulingChange')">
        <div class="menu-icon">🔄</div>
        <div class="menu-text">调班申请</div>
      </div>
      <div class="menu-item" @click="navigateTo('/schedulingWish')">
        <div class="menu-icon">💭</div>
        <div class="menu-text">排班意愿</div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Test',
  methods: {
    navigateTo(path) {
      this.$uni.showToast({
        title: '导航到：' + path,
        duration: 1000
      })
      
      setTimeout(() => {
        this.$uni.navigateTo({ 
          url: path
        })
      }, 1000)
    }
  }
}
</script>

<style scoped>
.test-container {
  min-height: 100vh;
  background-color: #f5f5f5;
  padding: 20px;
}

h1 {
  color: #1976D2;
  margin-bottom: 20px;
}

p {
  color: #666;
  margin-bottom: 30px;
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