<template>
  <div class="navbar">
    <div class="navbar-left">
      <el-button
        type="text"
        class="sidebar-toggle"
        @click="toggleSidebar"
      >
        <i :class="sidebarOpened ? 'el-icon-s-fold' : 'el-icon-s-unfold'"></i>
      </el-button>
      <div class="navbar-title">{{ navbarTitle }}</div>
    </div>
    <div class="navbar-right">
      <el-dropdown>
        <span class="user-dropdown">
          <el-avatar size="small" :src="userInfo.avatar">{{ userInfo.nickname.charAt(0) }}</el-avatar>
          <span class="user-name">{{ userInfo.nickname }}</span>
          <i class="el-icon-arrow-down el-icon--right"></i>
        </span>
        <el-dropdown-menu slot="dropdown">
          <el-dropdown-item @click.native="goToProfile">
            <i class="el-icon-user"></i>
            <span>个人信息</span>
          </el-dropdown-item>
          <el-dropdown-item @click.native="goToSettings">
            <i class="el-icon-setting"></i>
            <span>系统设置</span>
          </el-dropdown-item>
          <el-dropdown-item divided @click.native="handleLogout">
            <i class="el-icon-switch-button"></i>
            <span>退出登录</span>
          </el-dropdown-item>
        </el-dropdown-menu>
      </el-dropdown>
    </div>
  </div>
</template>

<script>
import { mapState, mapMutations } from 'vuex'

export default {
  name: 'Navbar',
  data() {
    return {
      navbarTitle: '医院排班管理系统'
    }
  },
  computed: {
    ...mapState({
      userInfo: state => state.userInfo,
      sidebarOpened: state => state.sidebarOpened
    })
  },
  methods: {
    ...mapMutations(['TOGGLE_SIDEBAR']),
    toggleSidebar() {
      this.TOGGLE_SIDEBAR()
    },
    goToProfile() {
      // 根据角色跳转到不同的个人信息页面
      if (this.userInfo.roles.includes('doctor')) {
        this.$router.push('/doctor/info')
      } else if (this.userInfo.roles.includes('patient')) {
        this.$router.push('/patient/info')
      } else {
        this.$message.info('个人信息页面开发中')
      }
    },
    goToSettings() {
      this.$message.info('系统设置页面开发中')
    },
    handleLogout() {
      this.$confirm('确定要退出登录吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$store.dispatch('logout').then(() => {
          this.$router.push('/login')
          this.$message.success('退出登录成功')
        })
      }).catch(() => {
        this.$message.info('已取消退出')
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.navbar {
  height: 60px;
  background-color: #fff;
  border-bottom: 1px solid #eaeaea;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.09);

  .navbar-left {
    display: flex;
    align-items: center;

    .sidebar-toggle {
      font-size: 20px;
      margin-right: 20px;
      color: #333;

      i {
        font-size: 20px;
      }
    }

    .navbar-title {
      font-size: 18px;
      font-weight: 600;
      color: #333;
    }
  }

  .navbar-right {
    .user-dropdown {
      display: flex;
      align-items: center;
      cursor: pointer;
      padding: 8px 12px;
      border-radius: 4px;
      transition: all 0.3s;

      &:hover {
        background-color: #f5f7fa;
      }

      .user-name {
        margin: 0 8px;
        font-size: 14px;
        color: #333;
      }
    }
  }
}
</style>