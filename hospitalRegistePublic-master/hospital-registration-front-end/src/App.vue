<template>
  <div id="app">
    <template v-if="$route.path !== '/login'">
      <!-- 侧边栏 -->
      <Sidebar />
      <!-- 主内容区 -->
      <div class="main-container">
        <!-- 导航栏 -->
        <Navbar />
        <!-- 内容区 -->
        <div class="content-wrapper">
          <transition name="fade-transform" mode="out-in">
            <router-view v-if="$route.meta.keepAlive" v-slot="{ Component }">
              <keep-alive>
                <component :is="Component" />
              </keep-alive>
            </router-view>
            <router-view v-else v-slot="{ Component }">
              <component :is="Component" />
            </router-view>
          </transition>
        </div>
      </div>
    </template>
    <template v-else>
      <!-- 登录页面 -->
      <transition name="fade-transform" mode="out-in">
        <router-view v-slot="{ Component }">
          <component :is="Component" />
        </router-view>
      </transition>
    </template>
  </div>
</template>

<script>
import Navbar from './layout/components/Navbar.vue'
import Sidebar from './components/Sidebar.vue'

export default {
  name: 'App',
  components: {
    Navbar,
    Sidebar
  },
  data() {
    return {
      // 应用数据
    }
  },
  computed: {
    // 计算属性
  },
  watch: {
    // 监听属性
  },
  created() {
    // 组件创建时执行
    this.initApp()
  },
  mounted() {
    // 组件挂载后执行
  },
  methods: {
    // 初始化应用
    initApp() {
      console.log('App initialized')
      // 检查用户登录状态
      this.checkLoginStatus()
    },
    checkLoginStatus() {
      // 从本地存储获取用户信息
      const userInfo = localStorage.getItem('userInfo')
      if (userInfo) {
        try {
          const parsedUserInfo = JSON.parse(userInfo)
          // 可以在这里验证用户信息
        } catch (error) {
          console.error('解析用户信息失败:', error)
        }
      }
    }
  }
}
</script>

<style lang="scss">
// 应用容器样式
#app {
  width: 100%;
  height: 100vh;
  overflow: hidden;
  background-color: #f5f7fa;
}

// 主容器
.main-container {
  margin-left: 240px;
  height: 100vh;
  transition: margin-left 0.3s;
}

// 内容包装器
.content-wrapper {
  padding: 20px;
  height: calc(100vh - 60px);
  overflow-y: auto;
}

// 响应式布局
@media (max-width: 768px) {
  .main-container {
    margin-left: 0;
  }
}

// 过渡动画
.fade-transform {
  &-enter-active,
  &-leave-active {
    transition: all 0.3s ease;
  }

  &-enter-from,
  &-leave-to {
    opacity: 0;
    transform: translateX(30px);
  }
}

// 滚动条样式
::-webkit-scrollbar {
  width: 8px;
  height: 8px;
}

::-webkit-scrollbar-track {
  background-color: #f1f1f1;
}

::-webkit-scrollbar-thumb {
  background-color: #c1c1c1;
  border-radius: 4px;

  &:hover {
    background-color: #a8a8a8;
  }
}

// 全局重置
* {
  box-sizing: border-box;
  margin: 0;
  padding: 0;
}

html,
body {
  width: 100%;
  height: 100%;
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Hiragino Sans GB', 'Microsoft YaHei', '微软雅黑', Arial, sans-serif;
  font-size: 14px;
  line-height: 1.5;
  color: #303133;
  background-color: #f5f7fa;
  -webkit-font-smoothing: antialiased;
  -moz-osx-font-smoothing: grayscale;
}

// 链接样式
a {
  color: #409eff;
  text-decoration: none;

  &:hover {
    color: #66b1ff;
  }

  &:active {
    color: #3a8ee6;
  }
}

// 按钮基础样式
button {
  cursor: pointer;
  border: none;
  outline: none;
  background: none;
  font-family: inherit;
  font-size: inherit;
  color: inherit;
}

// 输入框基础样式
input,
textarea,
select {
  font-family: inherit;
  font-size: inherit;
  color: inherit;
  outline: none;
}

// 列表基础样式
ul,
ol {
  list-style: none;
}

// 图片基础样式
img {
  max-width: 100%;
  height: auto;
  border: none;
  vertical-align: middle;
}

// 表格基础样式
table {
  border-collapse: collapse;
  border-spacing: 0;
  width: 100%;
}

// 清除浮动
.clearfix::after {
  content: '';
  display: block;
  height: 0;
  clear: both;
  visibility: hidden;
}

// 浮动样式
.fl {
  float: left;
}

.fr {
  float: right;
}

// 文本对齐
.text-left {
  text-align: left;
}

.text-center {
  text-align: center;
}

.text-right {
  text-align: right;
}

// 文本溢出
.text-ellipsis {
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
}

// 弹性布局
.flex {
  display: flex;
}

.flex-column {
  flex-direction: column;
}

.flex-center {
  display: flex;
  align-items: center;
  justify-content: center;
}

.flex-between {
  display: flex;
  align-items: center;
  justify-content: space-between;
}

.flex-around {
  display: flex;
  align-items: center;
  justify-content: space-around;
}

.flex-start {
  display: flex;
  align-items: flex-start;
  justify-content: flex-start;
}

.flex-end {
  display: flex;
  align-items: flex-end;
  justify-content: flex-end;
}

// 定位样式
.position-relative {
  position: relative;
}

.position-absolute {
  position: absolute;
}

.position-fixed {
  position: fixed;
}

.position-sticky {
  position: sticky;
}

// 显示隐藏
.display-none {
  display: none;
}

.display-block {
  display: block;
}

.display-inline {
  display: inline;
}

.display-inline-block {
  display: inline-block;
}

// 间距样式
.mt-5 {
  margin-top: 5px;
}

.mt-10 {
  margin-top: 10px;
}

.mt-15 {
  margin-top: 15px;
}

.mt-20 {
  margin-top: 20px;
}

.mt-30 {
  margin-top: 30px;
}

.mb-5 {
  margin-bottom: 5px;
}

.mb-10 {
  margin-bottom: 10px;
}

.mb-15 {
  margin-bottom: 15px;
}

.mb-20 {
  margin-bottom: 20px;
}

.mb-30 {
  margin-bottom: 30px;
}

.ml-5 {
  margin-left: 5px;
}

.ml-10 {
  margin-left: 10px;
}

.ml-15 {
  margin-left: 15px;
}

.ml-20 {
  margin-left: 20px;
}

.ml-30 {
  margin-left: 30px;
}

.mr-5 {
  margin-right: 5px;
}

.mr-10 {
  margin-right: 10px;
}

.mr-15 {
  margin-right: 15px;
}

.mr-20 {
  margin-right: 20px;
}

.mr-30 {
  margin-right: 30px;
}

.p-5 {
  padding: 5px;
}

.p-10 {
  padding: 10px;
}

.p-15 {
  padding: 15px;
}

.p-20 {
  padding: 20px;
}

.p-30 {
  padding: 30px;
}

// 边框样式
.border {
  border: 1px solid #ebeef5;
}

.border-top {
  border-top: 1px solid #ebeef5;
}

.border-bottom {
  border-bottom: 1px solid #ebeef5;
}

.border-left {
  border-left: 1px solid #ebeef5;
}

.border-right {
  border-right: 1px solid #ebeef5;
}

.border-radius {
  border-radius: 4px;
}

.border-radius-8 {
  border-radius: 8px;
}

.border-radius-12 {
  border-radius: 12px;
}

.border-radius-circle {
  border-radius: 50%;
}

// 阴影样式
.box-shadow {
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.box-shadow-hover {
  transition: box-shadow 0.3s ease;

  &:hover {
    box-shadow: 0 4px 20px 0 rgba(0, 0, 0, 0.15);
  }
}

// 过渡效果
.transition {
  transition: all 0.3s ease;
}

.transition-fast {
  transition: all 0.2s ease;
}

.transition-slow {
  transition: all 0.5s ease;
}
</style>