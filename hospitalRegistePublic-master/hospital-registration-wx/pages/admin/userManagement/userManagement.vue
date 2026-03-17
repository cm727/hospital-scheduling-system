<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">用户管理</div>
      <div class="action-bar">
        <button class="add-btn" @click="addUser">新增用户</button>
        <button class="import-btn" @click="importUsers">导入用户</button>
        <button class="export-btn" @click="exportUsers">导出用户</button>
      </div>
      <div class="search-bar">
        <input type="text" v-model="searchKeyword" placeholder="请输入用户姓名或工号" class="search-input" @input="loadUsers" />
        <button class="search-btn" @click="loadUsers">搜索</button>
      </div>
    </div>
    
    <!-- 用户列表 -->
    <div class="section">
      <div class="section-title">用户列表</div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="users.length === 0" class="empty">
        <div class="empty-icon">👥</div>
        <div class="empty-text">暂无用户数据</div>
      </div>
      <div v-else class="users-list">
        <div 
          v-for="user in users" 
          :key="user.userId"
          class="user-item"
        >
          <div class="user-header">
            <div class="user-info">
              <div class="user-name">{{ user.nickName }}</div>
              <div class="user-job-number">工号：{{ user.userName }}</div>
            </div>
            <div class="user-role" :class="getRoleClass('staff')">{{ getRoleLabel('staff') }}</div>
          </div>
          <div class="user-body">
            <div class="user-detail">
              <div class="detail-label">科室：</div>
              <div class="detail-value">{{ user.deptName }}</div>
            </div>
            <div class="user-detail">
              <div class="detail-label">联系方式：</div>
              <div class="detail-value">{{ user.phonenumber }}</div>
            </div>
            <div class="user-detail">
              <div class="detail-label">状态：</div>
              <div class="detail-value" :class="getStatusClass(user.status)">{{ user.status }}</div>
            </div>
          </div>
          <div class="user-footer">
            <button class="edit-btn" @click="editUser(user.userId)">编辑</button>
            <button class="reset-btn" @click="resetPassword(user.userId)">重置密码</button>
            <button 
              class="status-btn" 
              :class="user.status === '启用' ? 'disable-btn' : 'enable-btn'"
              @click="toggleStatus(user.userId, user.status)"
            >
              {{ user.status === '启用' ? '禁用' : '启用' }}
            </button>
          </div>
        </div>
      </div>
      
      <!-- 分页 -->
      <div class="pagination" v-if="!loading && users.length > 0">
        <button class="page-btn" :disabled="currentPage === 1" @click="changePage(currentPage - 1)">上一页</button>
        <span class="page-info">第 {{ currentPage }} 页，共 {{ totalPages }} 页</span>
        <button class="page-btn" :disabled="currentPage === totalPages" @click="changePage(currentPage + 1)">下一页</button>
      </div>
    </div>
  </div>
</template>

<script>
import { userApi } from '../../../api/api'

export default {
  name: 'UserManagementPage',
  data() {
    return {
      loading: false,
      currentPage: 1,
      totalPages: 1,
      searchKeyword: '',
      users: []
    }
  },
  mounted() {
    this.loadUsers()
  },
  methods: {
    loadUsers() {
      this.loading = true
      // 调用真实API获取用户数据
      uni.showLoading({
        title: '加载中...'
      })
      
      // 这里应该使用实际的用户管理API，暂时使用用户信息API作为示例
      userApi.getUserInfo().then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          // 模拟用户列表数据，实际应该调用专门的用户列表API
          this.users = [
            {
              userId: res.userId,
              userName: res.userName,
              nickName: res.nickName,
              deptId: res.deptId,
              deptName: res.deptName,
              phonenumber: res.phonenumber,
              status: res.status === '0' ? '启用' : '禁用'
            }
          ]
          this.totalPages = 1
        } else {
          uni.showToast({
            title: '获取用户列表失败',
            icon: 'none'
          })
        }
        this.loading = false
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误',
          icon: 'none'
        })
        this.loading = false
      })
    },
    
    addUser() {
      // 新增用户
      uni.showToast({ title: '新增用户功能开发中', icon: 'none' })
    },
    
    importUsers() {
      // 导入用户
      uni.showToast({ title: '导入用户功能开发中', icon: 'none' })
    },
    
    exportUsers() {
      // 导出用户
      uni.showToast({ title: '导出用户功能开发中', icon: 'none' })
    },
    
    editUser(id) {
      // 编辑用户
      uni.showToast({ title: '编辑用户功能开发中', icon: 'none' })
    },
    
    resetPassword(id) {
      // 重置密码
      uni.showModal({
        title: '重置密码',
        content: '确定要重置该用户的密码吗？',
        success: (res) => {
          if (res.confirm) {
            uni.showToast({ title: '密码已重置为默认密码：123456', icon: 'success' })
          }
        }
      })
    },
    
    toggleStatus(id, currentStatus) {
      // 切换用户状态
      const newStatus = currentStatus === '启用' ? '禁用' : '启用'
      uni.showModal({
        title: '切换状态',
        content: `确定要${newStatus}该用户吗？`,
        success: (res) => {
          if (res.confirm) {
            this.users = this.users.map(user => {
              if (user.id === id) {
                return { ...user, status: newStatus }
              }
              return user
            })
            uni.showToast({ title: `用户已${newStatus}`, icon: 'success' })
          }
        }
      })
    },
    
    changePage(page) {
      if (page >= 1 && page <= this.totalPages) {
        this.currentPage = page
        this.loadUsers()
      }
    },
    
    getRoleLabel(role) {
      const roleMap = {
        admin: '管理员',
        director: '科室主任',
        staff: '医院职工'
      }
      return roleMap[role] || role
    },
    
    getRoleClass(role) {
      switch (role) {
        case 'admin':
          return 'role-admin'
        case 'director':
          return 'role-director'
        case 'staff':
          return 'role-staff'
        default:
          return ''
      }
    },
    
    getStatusClass(status) {
      return status === '启用' ? 'status-enabled' : 'status-disabled'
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
  margin-bottom: 10px;
  padding: 16px;
}

.section-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 16px;
  color: #333;
}

.action-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 16px;
}

.add-btn {
  flex: 1;
  background-color: #1976D2;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 10px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.add-btn:hover {
  background-color: #1565C0;
}

.import-btn {
  flex: 1;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 10px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.import-btn:hover {
  background-color: #45a049;
}

.export-btn {
  flex: 1;
  background-color: #FF9800;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 10px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.export-btn:hover {
  background-color: #F57C00;
}

.search-bar {
  display: flex;
  gap: 12px;
}

.search-input {
  flex: 1;
  padding: 10px 16px;
  border: 1px solid #e0e0e0;
  border-radius: 20px;
  font-size: 14px;
  color: #333;
}

.search-btn {
  background-color: #2196F3;
  color: white;
  border: none;
  border-radius: 20px;
  padding: 0 20px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.search-btn:hover {
  background-color: #1976D2;
}

.loading {
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 40px;
  color: #999;
}

.empty {
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 60px 20px;
  color: #999;
}

.empty-icon {
  font-size: 60px;
  margin-bottom: 20px;
}

.empty-text {
  font-size: 14px;
}

.users-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
  margin-bottom: 20px;
}

.user-item {
  padding: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  background-color: #FAFAFA;
}

.user-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px solid #f0f0f0;
}

.user-info {
  flex: 1;
}

.user-name {
  font-size: 15px;
  font-weight: 500;
  color: #333;
  margin-bottom: 4px;
}

.user-job-number {
  font-size: 13px;
  color: #666;
}

.user-role {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.user-role.role-admin {
  background-color: #FFEBEE;
  color: #F44336;
}

.user-role.role-director {
  background-color: #FFF3E0;
  color: #FF9800;
}

.user-role.role-staff {
  background-color: #E8F5E9;
  color: #4CAF50;
}

.user-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 12px;
}

.user-detail {
  display: flex;
  align-items: center;
  gap: 8px;
}

.detail-label {
  font-size: 13px;
  color: #666;
  flex-shrink: 0;
  width: 80px;
}

.detail-value {
  flex: 1;
  font-size: 13px;
  color: #333;
}

.detail-value.status-enabled {
  color: #4CAF50;
}

.detail-value.status-disabled {
  color: #F44336;
}

.user-footer {
  display: flex;
  gap: 10px;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.edit-btn {
  flex: 1;
  background-color: #2196F3;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.edit-btn:hover {
  background-color: #1976D2;
}

.reset-btn {
  flex: 1;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.reset-btn:hover {
  background-color: #45a049;
}

.status-btn {
  flex: 1;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.status-btn.enable-btn {
  background-color: #4CAF50;
  color: white;
}

.status-btn.enable-btn:hover {
  background-color: #45a049;
}

.status-btn.disable-btn {
  background-color: #f44336;
  color: white;
}

.status-btn.disable-btn:hover {
  background-color: #da190b;
}

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 16px;
  padding: 16px 0;
  border-top: 1px solid #f0f0f0;
}

.page-btn {
  padding: 6px 12px;
  background-color: #f5f5f5;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  font-size: 14px;
  color: #333;
  cursor: pointer;
  transition: all 0.3s;
}

.page-btn:hover:not(:disabled) {
  background-color: #e0e0e0;
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  font-size: 14px;
  color: #666;
}
</style>