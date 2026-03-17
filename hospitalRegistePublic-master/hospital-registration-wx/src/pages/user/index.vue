<template>
  <div class="user-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>用户管理</h1>
    </div>
    <div class="content">
      <div class="card">
        <div class="card-header">
          <span>用户管理</span>
          <button class="btn btn-primary" @click="addUser">新增用户</button>
        </div>
        <div class="search-form">
          <div class="form-item">
            <label>用户名</label>
            <input type="text" v-model="searchForm.userName" placeholder="请输入用户名">
          </div>
          <div class="form-item">
            <label>姓名</label>
            <input type="text" v-model="searchForm.nickName" placeholder="请输入姓名">
          </div>
          <div class="form-item">
            <label>部门</label>
            <select v-model="searchForm.deptId" placeholder="请选择部门">
              <option value="">请选择部门</option>
              <option v-for="dept in deptList" :key="dept.deptId" :value="dept.deptId">
                {{ dept.deptName }}
              </option>
            </select>
          </div>
          <div class="form-item">
            <label>状态</label>
            <select v-model="searchForm.status" placeholder="请选择状态">
              <option value="">请选择状态</option>
              <option value="0">正常</option>
              <option value="1">禁用</option>
            </select>
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="searchUser">查询</button>
            <button class="btn btn-default" @click="resetForm">重置</button>
          </div>
        </div>
      </div>
      
      <div class="card mt-20">
        <div class="card-header">
          <span>用户列表</span>
        </div>
        <div class="table-container">
          <table class="user-table">
            <thead>
              <tr>
                <th>用户ID</th>
                <th>用户名</th>
                <th>姓名</th>
                <th>部门</th>
                <th>手机号</th>
                <th>邮箱</th>
                <th>状态</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in userList" :key="item.userId">
                <td>{{ item.userId }}</td>
                <td>{{ item.userName }}</td>
                <td>{{ item.nickName }}</td>
                <td>{{ item.deptName }}</td>
                <td>{{ item.phonenumber }}</td>
                <td>{{ item.email }}</td>
                <td>
                  <span class="status-tag" :class="item.status === '0' ? 'status-normal' : 'status-disabled'">
                    {{ item.status === '0' ? '正常' : '禁用' }}
                  </span>
                </td>
                <td>
                  <button class="btn btn-sm btn-primary" @click="editUser(item)">编辑</button>
                  <button class="btn btn-sm btn-success" @click="resetUserPwd(item)">重置密码</button>
                  <button class="btn btn-sm btn-danger" @click="deleteUser(item.userId)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <div v-if="userList.length === 0" class="empty-state">
            <p>暂无用户信息</p>
          </div>
        </div>
      </div>
      
      <!-- 新增/编辑用户对话框 -->
      <div v-if="dialogVisible" class="dialog-overlay">
        <div class="dialog-content">
          <div class="dialog-header">
            <h3>{{ dialogTitle }}</h3>
            <button class="dialog-close" @click="dialogVisible = false">×</button>
          </div>
          <div class="dialog-body">
            <div class="form-item">
              <label>用户名</label>
              <input type="text" v-model="formData.userName" placeholder="请输入用户名">
            </div>
            <div class="form-item">
              <label>姓名</label>
              <input type="text" v-model="formData.nickName" placeholder="请输入姓名">
            </div>
            <div class="form-item" v-if="!formData.userId">
              <label>密码</label>
              <input type="password" v-model="formData.password" placeholder="请输入密码">
            </div>
            <div class="form-item">
              <label>部门</label>
              <select v-model="formData.deptId" placeholder="请选择部门">
                <option value="">请选择部门</option>
                <option v-for="dept in deptList" :key="dept.deptId" :value="dept.deptId">
                  {{ dept.deptName }}
                </option>
              </select>
            </div>
            <div class="form-item">
              <label>手机号</label>
              <input type="text" v-model="formData.phonenumber" placeholder="请输入手机号">
            </div>
            <div class="form-item">
              <label>邮箱</label>
              <input type="text" v-model="formData.email" placeholder="请输入邮箱">
            </div>
            <div class="form-item">
              <label>状态</label>
              <select v-model="formData.status">
                <option value="0">正常</option>
                <option value="1">禁用</option>
              </select>
            </div>
            <div class="form-item">
              <label>角色</label>
              <select v-model="formData.roleIds" multiple placeholder="请选择角色">
                <option v-for="role in roleList" :key="role.roleId" :value="role.roleId">
                  {{ role.roleName }}
                </option>
              </select>
            </div>
          </div>
          <div class="dialog-footer">
            <button class="btn btn-default" @click="dialogVisible = false">取消</button>
            <button class="btn btn-primary" @click="saveUser">保存</button>
          </div>
        </div>
      </div>
      
      <!-- 重置密码对话框 -->
      <div v-if="resetPwdVisible" class="dialog-overlay">
        <div class="dialog-content">
          <div class="dialog-header">
            <h3>重置密码</h3>
            <button class="dialog-close" @click="resetPwdVisible = false">×</button>
          </div>
          <div class="dialog-body">
            <div class="form-item">
              <label>新密码</label>
              <input type="password" v-model="resetPwdForm.password" placeholder="请输入新密码">
            </div>
            <div class="form-item">
              <label>确认密码</label>
              <input type="password" v-model="resetPwdForm.confirmPassword" placeholder="请确认新密码">
            </div>
          </div>
          <div class="dialog-footer">
            <button class="btn btn-default" @click="resetPwdVisible = false">取消</button>
            <button class="btn btn-primary" @click="saveResetPwd">保存</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'User',
  data() {
    return {
      searchForm: {
        userName: '',
        nickName: '',
        deptId: '',
        status: ''
      },
      userList: [],
      deptList: [],
      roleList: [],
      dialogVisible: false,
      resetPwdVisible: false,
      dialogTitle: '',
      resetPwdUserId: null,
      formData: {
        userId: null,
        userName: '',
        nickName: '',
        password: '',
        deptId: null,
        phonenumber: '',
        email: '',
        status: '0',
        roleIds: []
      },
      resetPwdForm: {
        password: '',
        confirmPassword: ''
      }
    }
  },
  mounted() {
    this.getDeptList()
    this.getRoleList()
    this.getUserList()
  },
  methods: {
    goBack() {
      this.$uni.navigateBack()
    },
    // 获取部门列表
    getDeptList() {
      this.$uni.request({
        url: 'http://localhost:8080/system/user/deptTree',
        method: 'GET',
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.data) {
            this.deptList = (response.data.data || []).map(dept => ({
              deptId: dept.id,
              deptName: dept.label
            }))
          } else {
            this.deptList = []
          }
        },
        fail: (error) => {
          this.deptList = []
          console.error('获取部门列表失败:', error)
        }
      })
    },
    // 获取角色列表
    getRoleList() {
      this.$uni.request({
        url: 'http://localhost:8080/system/role/optionselect',
        method: 'GET',
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.data) {
            this.roleList = response.data.data || []
          } else {
            this.roleList = []
          }
        },
        fail: (error) => {
          this.roleList = []
          console.error('获取角色列表失败:', error)
        }
      })
    },
    // 获取用户列表
    getUserList() {
      const params = {}
      if (this.searchForm.userName) {
        params.userName = this.searchForm.userName
      }
      if (this.searchForm.nickName) {
        params.nickName = this.searchForm.nickName
      }
      if (this.searchForm.deptId) {
        params.deptId = this.searchForm.deptId
      }
      if (this.searchForm.status) {
        params.status = this.searchForm.status
      }
      
      this.$uni.request({
        url: 'http://localhost:8080/system/user/list',
        method: 'GET',
        data: params,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.rows) {
            this.userList = response.data.rows
          } else {
            this.userList = []
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '获取用户列表失败', icon: 'none' })
          console.error('获取用户列表失败:', error)
        }
      })
    },
    searchUser() {
      this.getUserList()
    },
    resetForm() {
      this.searchForm = {
        userName: '',
        nickName: '',
        deptId: '',
        status: ''
      }
      this.getUserList()
    },
    addUser() {
      this.dialogTitle = '新增用户'
      this.formData = {
        userId: null,
        userName: '',
        nickName: '',
        password: '',
        deptId: null,
        phonenumber: '',
        email: '',
        status: '0',
        roleIds: []
      }
      this.dialogVisible = true
    },
    editUser(row) {
      this.dialogTitle = '编辑用户'
      this.$uni.request({
        url: `http://localhost:8080/system/user/${row.userId}`,
        method: 'GET',
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.data) {
            const userData = response.data.data
            this.formData = {
              userId: userData.userId,
              userName: userData.userName,
              nickName: userData.nickName,
              password: '',
              deptId: userData.deptId,
              phonenumber: userData.phonenumber,
              email: userData.email,
              status: userData.status,
              roleIds: response.data.roleIds || []
            }
            this.dialogVisible = true
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '获取用户详情失败', icon: 'none' })
          console.error('获取用户详情失败:', error)
        }
      })
    },
    saveUser() {
      if (!this.formData.userName) {
        this.$uni.showToast({ title: '请输入用户名', icon: 'none' })
        return
      }
      if (!this.formData.nickName) {
        this.$uni.showToast({ title: '请输入姓名', icon: 'none' })
        return
      }
      if (!this.formData.deptId) {
        this.$uni.showToast({ title: '请选择部门', icon: 'none' })
        return
      }
      if (!this.formData.phonenumber) {
        this.$uni.showToast({ title: '请输入手机号', icon: 'none' })
        return
      }
      if (!this.formData.email) {
        this.$uni.showToast({ title: '请输入邮箱', icon: 'none' })
        return
      }
      if (!this.formData.status) {
        this.$uni.showToast({ title: '请选择状态', icon: 'none' })
        return
      }
      if (!this.formData.roleIds || this.formData.roleIds.length === 0) {
        this.$uni.showToast({ title: '请选择角色', icon: 'none' })
        return
      }
      if (!this.formData.password && !this.formData.userId) {
        this.$uni.showToast({ title: '请输入密码', icon: 'none' })
        return
      }
      
      const userData = { ...this.formData }
      if (this.formData.userId && !userData.password) {
        delete userData.password
      }
      
      const url = 'http://localhost:8080/system/user'
      const method = this.formData.userId ? 'PUT' : 'POST'
      
      this.$uni.request({
        url: url,
        method: method,
        data: userData,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            this.$uni.showToast({ title: '保存成功', icon: 'success' })
            this.dialogVisible = false
            this.getUserList()
          } else {
            this.$uni.showToast({ title: '保存失败', icon: 'none' })
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('保存用户失败:', error)
        }
      })
    },
    deleteUser(userId) {
      this.$uni.showModal({
        title: '提示',
        content: '确定要删除该用户吗？',
        success: (res) => {
          if (res.confirm) {
            this.$uni.request({
              url: `http://localhost:8080/system/user/${userId}`,
              method: 'DELETE',
              header: {
                'Content-Type': 'application/json',
                'token': this.$uni.getStorageSync('token')
              },
              success: (response) => {
                if (response.data && response.data.code === 200) {
                  this.$uni.showToast({ title: '删除成功', icon: 'success' })
                  this.getUserList()
                } else {
                  this.$uni.showToast({ title: '删除失败', icon: 'none' })
                }
              },
              fail: (error) => {
                this.$uni.showToast({ title: '操作失败', icon: 'none' })
                console.error('删除用户失败:', error)
              }
            })
          }
        }
      })
    },
    resetUserPwd(row) {
      this.resetPwdUserId = row.userId
      this.resetPwdForm = {
        password: '',
        confirmPassword: ''
      }
      this.resetPwdVisible = true
    },
    saveResetPwd() {
      if (!this.resetPwdForm.password) {
        this.$uni.showToast({ title: '请输入新密码', icon: 'none' })
        return
      }
      if (this.resetPwdForm.password !== this.resetPwdForm.confirmPassword) {
        this.$uni.showToast({ title: '两次输入的密码不一致', icon: 'none' })
        return
      }
      
      const resetData = {
        userId: this.resetPwdUserId,
        password: this.resetPwdForm.password
      }
      
      this.$uni.request({
        url: 'http://localhost:8080/system/user/resetPwd',
        method: 'PUT',
        data: resetData,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            this.$uni.showToast({ title: '密码重置成功', icon: 'success' })
            this.resetPwdVisible = false
          } else {
            this.$uni.showToast({ title: '密码重置失败', icon: 'none' })
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('重置密码失败:', error)
        }
      })
    }
  }
}
</script>

<style scoped>
.user-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.header {
  background-color: #1976D2;
  color: white;
  padding: 16px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.back-btn {
  background: none;
  border: none;
  color: white;
  font-size: 24px;
  margin-right: 16px;
  cursor: pointer;
}

.header h1 {
  font-size: 18px;
  font-weight: bold;
}

.content {
  padding: 20px;
}

.card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.mt-20 {
  margin-top: 20px;
}

.card-header {
  background-color: #f8f9fa;
  padding: 16px;
  border-bottom: 1px solid #e9ecef;
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
  color: #333;
}

.search-form {
  padding: 20px;
}

.form-item {
  margin-bottom: 16px;
}

.form-item label {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.form-item input,
.form-item select {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
}

.form-actions {
  margin-top: 24px;
  display: flex;
  gap: 12px;
}

.btn {
  padding: 10px 24px;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-sm {
  padding: 6px 12px;
  font-size: 12px;
}

.btn-primary {
  background-color: #1976D2;
  color: white;
}

.btn-default {
  background-color: #f8f9fa;
  color: #333;
  border: 1px solid #ddd;
}

.btn-danger {
  background-color: #ff4d4f;
  color: white;
}

.table-container {
  padding: 20px;
  overflow-x: auto;
}

.user-table {
  width: 100%;
  border-collapse: collapse;
}

.user-table th,
.user-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.user-table th {
  background-color: #f8f9fa;
  font-weight: 500;
  font-size: 14px;
  color: #333;
}

.user-table td {
  font-size: 14px;
  color: #666;
}

.status-tag {
  display: inline-block;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.status-normal {
  background-color: #e6f7ee;
  color: #52c41a;
}

.status-disabled {
  background-color: #fff1f0;
  color: #ff4d4f;
}

.empty-state {
  padding: 40px 0;
  text-align: center;
  color: #999;
  font-size: 14px;
}

.dialog-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.dialog-content {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 500px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.dialog-header {
  padding: 16px;
  border-bottom: 1px solid #e9ecef;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dialog-header h3 {
  margin: 0;
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.dialog-close {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.dialog-body {
  padding: 20px;
}

.dialog-footer {
  padding: 16px;
  border-top: 1px solid #e9ecef;
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>