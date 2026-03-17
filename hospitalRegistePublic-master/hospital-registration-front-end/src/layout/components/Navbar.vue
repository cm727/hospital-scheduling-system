<template>
  <div class="navbar">
    <div class="navbar-right">
      <el-dropdown trigger="click" class="user-dropdown">
        <div class="user-info">
          <el-avatar :size="32" :src="avatarUrl">{{ (userInfo.nickname || '').charAt(0) }}</el-avatar>
          <span class="user-name">{{ userInfo.nickname || '用户' }}</span>
          <i class="el-icon-arrow-down"></i>
        </div>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item @click.native="goToProfile">
            <i class="el-icon-user"></i> 个人信息
          </el-dropdown-item>
          <el-dropdown-item @click.native="goToConfig" v-if="isAdmin">
            <i class="el-icon-setting"></i> 系统设置
          </el-dropdown-item>
          <el-dropdown-item divided @click.native="loginOut">
            <i class="el-icon-switch-button"></i> 退出登录
          </el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Navbar',
  data() {
    return {
      userInfo: {
        nickname: '',
        avatar: '',
        roles: []
      }
    }
  },
  computed: {
    avatarUrl() {
      return this.userInfo.avatar || require('../../assets/images/profile.jpg')
    },
    isAdmin() {
      return this.userInfo.roles && this.userInfo.roles.includes('admin')
    }
  },
  created() {
    this.getUserInfo()
  },
  methods: {
    getUserInfo() {
      // 从Vuex store获取用户信息
      this.userInfo = this.$store.state.userInfo
    },
    goToProfile() {
      // 跳转到个人信息页面
      this.$router.push('/profile')
    },
    goToConfig() {
      // 跳转到系统设置页面
      this.$router.push('/config')
    },
    loginOut() {
      // 退出登录
      this.$store.dispatch('logout').then(() => {
        this.$router.replace({ path: '/login' })
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.navbar {
  height: 60px;
  background-color: #fff;
  border-bottom: 1px solid #e6e6e6;
  display: flex;
  align-items: center;
  justify-content: flex-end;
  padding: 0 20px;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);

  .navbar-right {
    display: flex;
    align-items: center;
  }

  .user-dropdown {
    cursor: pointer;

    .user-info {
      display: flex;
      align-items: center;

      .user-name {
        margin: 0 8px;
        font-size: 14px;
        color: #303133;
      }

      i {
        font-size: 12px;
        color: #909399;
      }
    }
  }
}
</style>