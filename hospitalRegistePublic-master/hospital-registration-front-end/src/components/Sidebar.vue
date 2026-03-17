<template>
  <div class="sidebar" :class="{ 'sidebar-collapsed': !sidebarOpened }">
    <div class="sidebar-logo">
      <div class="logo-text">医院排班管理系统</div>
    </div>
    <div class="sidebar-menu">
      <el-menu
        :default-active="activeMenu"
        class="el-menu-vertical-demo"
        :collapse="!sidebarOpened"
        :collapse-transition="false"
        @select="handleMenuSelect"
      >
        <el-menu-item
          v-for="menu in menuList"
          :key="menu.path"
          :index="menu.path"
        >
          <i :class="menu.icon"></i>
          <span slot="title">{{ menu.title }}</span>
        </el-menu-item>
      </el-menu>
    </div>
  </div>
</template>

<script>
import { mapState } from 'vuex'

export default {
  name: 'Sidebar',
  computed: {
    ...mapState({
      menuList: state => state.menuList,
      sidebarOpened: state => state.sidebarOpened
    }),
    activeMenu() {
      const path = this.$route.path
      return path
    }
  },
  methods: {
    handleMenuSelect(key) {
      // 避免冗余导航错误
      if (this.$route.path !== key) {
        this.$router.push(key)
      }
    }
  },
  created() {
    // 确保菜单已加载
    if (this.menuList.length === 0) {
      this.$store.dispatch('getMenuList')
    }
  }
}
</script>

<style lang="scss" scoped>
.sidebar {
  width: 240px;
  height: 100vh;
  background-color: #2f3542;
  color: #fff;
  position: fixed;
  left: 0;
  top: 0;
  transition: width 0.3s;
  z-index: 100;
  overflow-y: auto;

  &.sidebar-collapsed {
    width: 64px;
  }

  .sidebar-logo {
    height: 60px;
    line-height: 60px;
    text-align: center;
    border-bottom: 1px solid #3a4151;

    .logo-text {
      font-size: 18px;
      font-weight: 600;
      color: #fff;
      transition: all 0.3s;
    }
  }

  .sidebar-menu {
    padding-top: 20px;

    .el-menu-vertical-demo {
      background-color: transparent;
      border-right: none;

      .el-menu-item {
        background-color: #2f3542;
        color: #a4b0be;
        border-radius: 0;
        margin: 0;

        &:hover {
          background-color: #3a4151;
          color: #fff;
        }

        &.is-active {
          background-color: #1890ff;
          color: #fff;
        }

        i {
          margin-right: 12px;
          font-size: 16px;
        }
      }
    }
  }

  &.sidebar-collapsed {
    .sidebar-logo {
      .logo-text {
        font-size: 0;
      }
    }

    .sidebar-menu {
      .el-menu-item {
        span {
          display: none;
        }

        i {
          margin-right: 0;
          font-size: 18px;
        }
      }
    }
  }
}
</style>