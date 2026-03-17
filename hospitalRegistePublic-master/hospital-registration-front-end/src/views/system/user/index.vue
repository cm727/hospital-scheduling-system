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
          <el-form-item label="用户名" for="search-username">
            <el-input id="search-username" name="username" v-model="searchForm.userName" placeholder="请输入用户名" clearable></el-input>
          </el-form-item>
          <el-form-item label="姓名" for="search-name">
            <el-input id="search-name" name="name" v-model="searchForm.nickName" placeholder="请输入姓名" clearable></el-input>
          </el-form-item>
          <el-form-item label="部门" for="search-dept">
            <el-select id="search-dept" name="dept" v-model="searchForm.deptId" placeholder="请选择部门" clearable>
              <el-option v-for="dept in deptList" :key="dept.deptId" :label="dept.deptName" :value="dept.deptId"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="状态" for="search-status">
            <el-select id="search-status" name="status" v-model="searchForm.status" placeholder="请选择状态" clearable>
              <el-option label="正常" value="0"></el-option>
              <el-option label="禁用" value="1"></el-option>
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
          <el-table-column prop="nickName" label="姓名" width="120"></el-table-column>
          <el-table-column prop="deptName" label="部门" width="150"></el-table-column>
          <el-table-column prop="phonenumber" label="手机号" width="150"></el-table-column>
          <el-table-column prop="email" label="邮箱" width="200"></el-table-column>
          <el-table-column prop="status" label="状态" width="80">
            <template slot-scope="scope">
              <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
                {{ scope.row.status === '0' ? '正常' : '禁用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="200" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="editUser(scope.row)">编辑</el-button>
              <el-button type="success" size="small" @click="resetUserPwd(scope.row)">重置密码</el-button>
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
      width="600px"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="用户名" prop="userName" for="form-username">
          <el-input id="form-username" name="username" v-model="formData.userName" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="姓名" prop="nickName" for="form-name">
          <el-input id="form-name" name="name" v-model="formData.nickName" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password" v-if="!formData.userId" for="form-password">
          <el-input id="form-password" name="password" v-model="formData.password" type="password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item label="部门" prop="deptId" for="form-dept">
          <el-select id="form-dept" name="dept" v-model="formData.deptId" placeholder="请选择部门">
            <el-option v-for="dept in deptList" :key="dept.deptId" :label="dept.deptName" :value="dept.deptId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="手机号" prop="phonenumber" for="form-phone">
          <el-input id="form-phone" name="phone" v-model="formData.phonenumber" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="邮箱" prop="email" for="form-email">
          <el-input id="form-email" name="email" v-model="formData.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status" for="form-status">
          <el-select id="form-status" name="status" v-model="formData.status" placeholder="请选择状态">
            <el-option label="正常" value="0"></el-option>
            <el-option label="禁用" value="1"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="角色" prop="roleIds" for="form-roles">
          <el-select id="form-roles" name="roles" v-model="formData.roleIds" placeholder="请选择角色" multiple>
            <el-option v-for="role in roleList" :key="role.roleId" :label="role.roleName" :value="role.roleId"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveUser">保存</el-button>
      </div>
    </el-dialog>

    <!-- 重置密码对话框 -->
    <el-dialog
      title="重置密码"
      :visible.sync="resetPwdVisible"
      width="400px"
    >
      <el-form :model="resetPwdForm" :rules="resetPwdRules" ref="resetPwdRef" label-width="100px">
        <el-form-item label="新密码" prop="password" for="reset-password">
          <el-input id="reset-password" name="password" v-model="resetPwdForm.password" type="password" placeholder="请输入新密码"></el-input>
        </el-form-item>
        <el-form-item label="确认密码" prop="confirmPassword" for="reset-confirm-password">
          <el-input id="reset-confirm-password" name="confirmPassword" v-model="resetPwdForm.confirmPassword" type="password" placeholder="请确认新密码"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="resetPwdVisible = false">取消</el-button>
        <el-button type="primary" @click="saveResetPwd">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { mapActions } from 'vuex'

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
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      resetPwdVisible: false,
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
      },
      formRules: {
        userName: [
          { required: true, message: '请输入用户名', trigger: 'blur' }
        ],
        nickName: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        password: [
          { required: false, message: '请输入密码', trigger: 'blur' }
        ],
        deptId: [
          { required: true, message: '请选择部门', trigger: 'change' }
        ],
        phonenumber: [
          { required: true, message: '请输入手机号', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ],
        roleIds: [
          { required: true, message: '请选择角色', trigger: 'change' }
        ]
      },
      resetPwdRules: {
        password: [
          { required: true, message: '请输入新密码', trigger: 'blur' }
        ],
        confirmPassword: [
          { required: true, message: '请确认新密码', trigger: 'blur' },
          {
            validator: (rule, value, callback) => {
              if (value !== this.resetPwdForm.password) {
                callback(new Error('两次输入的密码不一致'))
              } else {
                callback()
              }
            },
            trigger: 'blur'
          }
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
    this.getDeptList()
    this.getRoleList()
    this.getUserList()
  },
  methods: {
    ...mapActions([
      'getOverviewData'
    ]),
    // 获取部门列表
    getDeptList() {
      this.$axios.get('/system/user/deptTree')
        .then(response => {
          if (response && response.data && response.data.code === 200) {
            // 转换部门数据格式，将id和label映射为deptId和deptName
            this.deptList = (response.data.data || []).map(dept => ({
              deptId: dept.id,
              deptName: dept.label
            }))
          } else {
            this.deptList = []
          }
        })
        .catch(error => {
          this.deptList = []
          console.error('获取部门列表失败:', error)
        })
    },
    // 获取角色列表
    getRoleList() {
      this.$axios.get('/system/role/optionselect')
        .then(response => {
          if (response && response.data && response.data.code === 200) {
            this.roleList = response.data.data || []
          } else {
            this.roleList = []
          }
        })
        .catch(error => {
          this.roleList = []
          console.error('获取角色列表失败:', error)
        })
    },
    // 获取用户列表
    getUserList() {
      console.log('开始获取用户列表...')
      console.log('搜索条件:', this.searchForm)
      console.log('分页参数:', { currentPage: this.currentPage, pageSize: this.pageSize })
      // 构建请求参数，包含搜索条件和分页参数
      const params = {
        pageNum: this.currentPage,
        pageSize: this.pageSize
      }
      // 只传递非空的搜索条件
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
      console.log('实际请求参数:', params)
      this.$axios.get('/system/user/list', { params })
        .then(response => {
          console.log('获取用户列表响应:', response.data)
          if (response && response.data) {
            if (response.data.code === 200) {
              // 确保rows是数组
              if (Array.isArray(response.data.rows)) {
                this.userList = response.data.rows
              } else {
                this.userList = []
                console.error('获取用户列表失败，rows不是数组:', response.data.rows)
              }
              // 确保total是数字
              if (typeof response.data.total === 'number') {
                this.total = response.data.total
              } else {
                this.total = 0
                console.error('获取用户列表失败，total不是数字:', response.data.total)
              }
              console.log('用户列表数据:', this.userList)
              console.log('用户总数:', this.total)
            } else {
              this.userList = []
              this.total = 0
              console.log('获取用户列表失败，响应数据:', response.data)
            }
          } else {
            this.userList = []
            this.total = 0
            console.log('获取用户列表失败，响应为空')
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
      // 获取用户详情
      this.$axios.get(`/system/user/${row.userId}`)
        .then(response => {
          console.log('获取用户详情响应:', response.data)
          if (response && response.data && response.data.code === 200) {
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
            console.log('设置formData:', this.formData)
            this.dialogVisible = true
          }
        })
        .catch(error => {
          this.$message.error('获取用户详情失败')
          console.error('获取用户详情失败:', error)
        })
    },
    saveUser() {
      console.log('开始保存用户...')
      this.$refs.formRef.validate((valid) => {
        console.log('表单验证结果:', valid)
        if (valid) {
          // 创建用户数据对象
          const userData = { ...this.formData }
          
          // 编辑用户时，不发送空密码
          if (this.formData.userId && !userData.password) {
            delete userData.password
          }
          
          console.log('保存用户数据:', userData)
          
          if (this.formData.userId) {
            // 编辑用户
            console.log('开始编辑用户...')
            this.$axios.put('/system/user', userData)
              .then(response => {
                console.log('编辑用户响应:', response.data)
                if (response && response.data) {
                  if (response.data.code === 200) {
                    this.$message.success('编辑成功')
                    this.dialogVisible = false
                    // 直接调用getUserList，不需要延迟
                    console.log('编辑成功后刷新用户列表...')
                    this.getUserList()
                    // 更新系统概览数据
                    this.getOverviewData()
                  } else {
                    this.$message.error(response.data.msg || '编辑失败')
                  }
                } else {
                  this.$message.error('编辑失败，响应为空')
                }
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('编辑用户失败:', error)
              })
          } else {
            // 新增用户
            console.log('开始新增用户...')
            this.$axios.post('/system/user', userData)
              .then(response => {
                console.log('新增用户响应:', response.data)
                if (response && response.data) {
                  if (response.data.code === 200) {
                    this.$message.success('新增成功')
                    this.dialogVisible = false
                    // 直接调用getUserList，不需要延迟
                    console.log('新增成功后刷新用户列表...')
                    this.getUserList()
                    // 更新系统概览数据
                    this.getOverviewData()
                  } else {
                    this.$message.error(response.data.msg || '新增失败')
                  }
                } else {
                  this.$message.error('新增失败，响应为空')
                }
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('新增用户失败:', error)
              })
          }
        } else {
          console.log('表单验证失败')
        }
      })
    },
    deleteUser(id) {
      if (!id) {
        this.$message.error('用户ID不能为空')
        return
      }
      this.$confirm('确定要删除该用户吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 确保传递的是数组格式的ID
        const ids = Array.isArray(id) ? id : [id];
        console.log('删除用户ID:', ids)
        this.$axios.delete(`/system/user/${ids.join(',')}`)
          .then(response => {
            console.log('删除用户响应:', response.data)
            if (response && response.data && response.data.code === 200) {
              this.$message.success('删除成功')
              this.getUserList()
              // 更新系统概览数据
              this.getOverviewData()
            } else {
              this.$message.error(response.data.msg || '删除失败')
            }
          })
          .catch(error => {
            this.$message.error('操作失败')
            console.error('删除用户失败:', error)
          })
      }).catch(() => {
        this.$message.info('已取消删除')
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
      this.$refs.resetPwdRef.validate((valid) => {
        if (valid) {
          const resetData = {
            userId: this.resetPwdUserId,
            password: this.resetPwdForm.password
          }
          this.$axios.put('/system/user/resetPwd', resetData)
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                this.$message.success('密码重置成功')
                this.resetPwdVisible = false
              } else {
                this.$message.error('密码重置失败')
              }
            })
            .catch(error => {
              this.$message.error('操作失败')
              console.error('重置密码失败:', error)
            })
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