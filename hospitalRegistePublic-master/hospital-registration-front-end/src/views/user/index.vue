<template>
  <div class="user-container">
    <el-card shadow="never" class="user-card">
      <template slot="header">
        <div class="card-header">
          <span>用户管理</span>
          <el-button type="primary" size="small" @click="addUser">新增用户</el-button>
        </div>
      </template>
      <div class="user-search">
        <el-form :inline="true" :model="searchForm" class="user-search-form">
          <el-form-item label="用户名">
            <el-input id="search-username" name="username" v-model="searchForm.username" placeholder="请输入用户名" clearable></el-input>
          </el-form-item>
          <el-form-item label="状态">
            <el-select id="search-status" name="status" v-model="searchForm.status" placeholder="请选择状态" clearable>
              <el-option label="启用" value="1"></el-option>
              <el-option label="禁用" value="0"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="searchUser">查询</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div class="user-table">
        <el-table :data="userList" stripe style="width: 100%">
          <el-table-column prop="userId" label="用户ID" width="80"></el-table-column>
          <el-table-column prop="userName" label="用户名" width="120"></el-table-column>
          <el-table-column prop="nickName" label="昵称" width="120"></el-table-column>
          <el-table-column prop="email" label="邮箱" width="200"></el-table-column>
          <el-table-column prop="phonenumber" label="手机号" width="150"></el-table-column>
          <el-table-column prop="status" label="状态" width="80">
            <template slot-scope="scope">
              <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
                {{ scope.row.status === 1 ? '启用' : '禁用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="150" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="editUser(scope.row)">编辑</el-button>
              <el-button type="danger" size="small" @click="deleteUser(scope.row.userId)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="user-pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="currentPage"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
        ></el-pagination>
      </div>
    </el-card>

    <!-- 新增/编辑用户对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="用户名" prop="userName">
          <el-input id="form-username" name="username" v-model="formData.userName" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="昵称" prop="nickName">
          <el-input id="form-nickname" name="nickname" v-model="formData.nickName" placeholder="请输入昵称"></el-input>
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input id="form-email" name="email" v-model="formData.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="手机号" prop="phonenumber">
          <el-input id="form-phone" name="phone" v-model="formData.phonenumber" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input id="form-password" name="password" v-model="formData.password" type="password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select id="form-status" name="status" v-model="formData.status" placeholder="请选择状态">
            <el-option label="启用" value="1"></el-option>
            <el-option label="禁用" value="0"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="部门" prop="deptId">
          <el-select id="form-dept" name="deptId" v-model="formData.deptId" placeholder="请选择部门">
            <el-option label="默认部门" value="1"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="角色" prop="roleIds">
          <el-select id="form-role" name="roleIds" v-model="formData.roleIds" placeholder="请选择角色" multiple>
            <el-option label="普通用户" value="3"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveUser">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'User',
  data() {
    return {
      searchForm: {
        username: '',
        status: ''
      },
      userList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        userId: null,
        userName: '',
        nickName: '',
        email: '',
        phonenumber: '',
        password: '',
        status: '1',
        deptId: 1,
        roleIds: [3]
      },
      formRules: {
        userName: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        nickName: [
          { required: true, message: '请输入昵称', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' }
        ],
        phonenumber: [
          { required: true, message: '请输入手机号', trigger: 'blur' }
        ],
        password: [
          { required: true, message: '请输入密码', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ],
        deptId: [
          { required: true, message: '请选择部门', trigger: 'change' }
        ],
        roleIds: [
          { required: true, message: '请选择角色', trigger: 'change' }
        ]
      }
    }
  },
  created() {
    // 检查是否已登录
    const token = this.$cookies.get('token')
    if (!token) {
      this.$router.push('/login')
      return
    }
    this.getUserList()
  },
  methods: {
    // 获取用户列表
    getUserList() {
      this.$axios.get('/system/user/list', { params: this.searchForm })
        .then(response => {
          if (response && response.data) {
            this.userList = response.data.rows || []
            this.total = response.data.total || 0
          } else {
            this.userList = []
            this.total = 0
          }
        })
        .catch(error => {
          this.userList = []
          this.total = 0
          this.$message.error('获取用户列表失败')
          console.error('获取用户列表失败:', error)
        })
    },
    addUser() {
      this.dialogTitle = '新增用户'
      this.formData = {
        userId: null,
        userName: '',
        nickName: '',
        email: '',
        phonenumber: '',
        password: '',
        status: '1',
        deptId: 1,
        roleIds: [3]
      }
      this.dialogVisible = true
    },
    editUser(row) {
      this.dialogTitle = '编辑用户'
      this.formData = {
        userId: row.userId,
        userName: row.userName,
        nickName: row.nickName,
        email: row.email,
        phonenumber: row.phonenumber,
        password: '',
        status: row.status,
        deptId: row.deptId || 1,
        roleIds: [3]
      }
      this.dialogVisible = true
    },
    saveUser() {
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          const userData = {
            userId: this.formData.userId,
            userName: this.formData.userName,
            nickName: this.formData.nickName,
            email: this.formData.email,
            phonenumber: this.formData.phonenumber,
            password: this.formData.password,
            status: this.formData.status.toString(),
            delFlag: '0',
            deptId: this.formData.deptId,
            roleIds: this.formData.roleIds
          }
          if (this.formData.userId) {
            // 编辑用户
            this.$axios.put('/system/user', userData)
              .then(response => {
                if (response && response.data && response.data.code === 200) {
                  this.$message.success('编辑成功')
                  this.dialogVisible = false
                  this.getUserList()
                } else {
                  this.$message.error(response.data.msg || '编辑失败')
                }
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('编辑用户失败:', error)
              })
          } else {
            // 新增用户
            this.$axios.post('/system/user', userData)
              .then(response => {
                if (response && response.data && response.data.code === 200) {
                  this.$message.success('新增成功')
                  this.dialogVisible = false
                  this.getUserList()
                } else {
                  this.$message.error(response.data.msg || '新增失败')
                }
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('新增用户失败:', error)
              })
          }
        }
      })
    },
    deleteUser(id) {
      this.$confirm('确定要删除该用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete(`/system/user/${id}`)
          .then(response => {
            this.$message.success('删除成功')
            this.getUserList()
          })
          .catch(error => {
            this.$message.error('删除失败')
            console.error('删除用户失败:', error)
          })
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    searchUser() {
      this.getUserList()
    },
    resetForm() {
      this.searchForm = {
        username: '',
        status: ''
      }
      this.getUserList()
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.getUserList()
    },
    handleCurrentChange(current) {
      this.currentPage = current
      this.getUserList()
    }
  }
}
</script>

<style lang="scss" scoped>
.user-container {
  padding: 20px;

  .user-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .user-search {
      margin-bottom: 20px;
    }

    .user-table {
      margin-bottom: 20px;
    }

    .user-pagination {
      display: flex;
      justify-content: flex-end;
    }
  }
}
</style>