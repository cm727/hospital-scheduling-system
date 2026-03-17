<template>
  <div class="page-container">
    <!-- 头像设置 -->
    <div class="section">
      <div class="avatar-section">
        <div class="avatar-container" @click="chooseAvatar">
          <img :src="userInfo.avatar" alt="用户头像" class="avatar-img" />
          <div class="avatar-edit">
            <u-icon name="camera" size="16" color="#fff" />
          </div>
        </div>
        <div class="avatar-tip">点击修改头像</div>
      </div>
    </div>
    
    <!-- 个人信息表单 -->
    <div class="section">
      <div class="form-group">
        <div class="form-item">
          <div class="form-label">姓名</div>
          <div class="form-value">{{ userInfo.name }}</div>
        </div>
        <div class="form-item">
          <div class="form-label">手机号</div>
          <div class="form-value">{{ userInfo.phone }}</div>
        </div>
        <div class="form-item">
          <div class="form-label">身份证号</div>
          <div class="form-value">{{ userInfo.idCard || '未设置' }}</div>
        </div>
        <div class="form-item">
          <div class="form-label">性别</div>
          <div class="form-value">{{ userInfo.gender || '未设置' }}</div>
        </div>
        <div class="form-item">
          <div class="form-label">年龄</div>
          <div class="form-value">{{ userInfo.age || '未设置' }}</div>
        </div>
        <div class="form-item">
          <div class="form-label">邮箱</div>
          <div class="form-value">{{ userInfo.email || '未设置' }}</div>
        </div>
      </div>
    </div>
    
    <!-- 操作按钮 -->
    <div class="action-buttons">
      <button class="btn-primary" @click="editInfo">编辑信息</button>
      <button class="btn-secondary" @click="bindCard">绑定就诊卡</button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'UserInfoPage',
  data() {
    return {
      userInfo: {
        id: 1,
        name: '测试用户',
        phone: '13800138000',
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=user%20avatar%20friendly%20chinese&image_size=square',
        idCard: '110101199001011234',
        gender: '男',
        age: 34,
        email: 'test@example.com'
      }
    }
  },
  mounted() {
    this.loadUserInfo()
  },
  methods: {
    loadUserInfo() {
      // 从本地存储获取用户信息
      const userInfo = uni.getStorageSync('userInfo')
      if (userInfo) {
        this.userInfo = { ...this.userInfo, ...userInfo }
      }
    },
    
    chooseAvatar() {
      // 选择头像
      uni.chooseImage({
        count: 1,
        sizeType: ['compressed'],
        sourceType: ['album', 'camera'],
        success: (res) => {
          // 模拟上传头像
          this.$utils.showToast('头像修改成功')
          // 更新头像
          this.userInfo.avatar = res.tempFilePaths[0]
          // 保存到本地存储
          uni.setStorageSync('userInfo', this.userInfo)
        }
      })
    },
    
    editInfo() {
      // 编辑个人信息
      this.$utils.showToast('跳转到编辑信息页面')
      // 这里可以跳转到编辑信息页面
    },
    
    bindCard() {
      // 绑定就诊卡
      this.$utils.showToast('跳转到绑定就诊卡页面')
      // 这里可以跳转到绑定就诊卡页面
    }
  }
}
</script>

<style scoped>
.page-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.section {
  background: white;
  margin-bottom: 16px;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.avatar-section {
  display: flex;
  flex-direction: column;
  align-items: center;
  padding: 32px 20px;
}

.avatar-container {
  position: relative;
  margin-bottom: 16px;
  cursor: pointer;
}

.avatar-img {
  width: 100px;
  height: 100px;
  border-radius: 50%;
  border: 2px solid #e0e0e0;
}

.avatar-edit {
  position: absolute;
  bottom: 0;
  right: 0;
  background-color: rgba(0, 0, 0, 0.6);
  width: 32px;
  height: 32px;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  border: 2px solid #fff;
}

.avatar-tip {
  font-size: 14px;
  color: #666;
}

.form-group {
  display: flex;
  flex-direction: column;
}

.form-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
}

.form-item:last-child {
  border-bottom: none;
}

.form-label {
  font-size: 15px;
  color: #333;
  width: 80px;
}

.form-value {
  flex: 1;
  font-size: 15px;
  color: #666;
  text-align: right;
}

.action-buttons {
  display: flex;
  gap: 16px;
  padding: 20px;
}

.action-buttons button {
  flex: 1;
  padding: 14px;
  border-radius: 8px;
  font-size: 16px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.action-buttons .btn-primary {
  background-color: #1976D2;
  color: white;
  border: none;
}

.action-buttons .btn-primary:hover {
  background-color: #1565C0;
}

.action-buttons .btn-secondary {
  background-color: #f5f5f5;
  color: #333;
  border: 1px solid #e0e0e0;
}

.action-buttons .btn-secondary:hover {
  background-color: #e0e0e0;
}
</style>