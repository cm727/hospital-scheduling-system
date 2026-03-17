<template>
  <div class="doctor-container">
    <el-card shadow="never" class="doctor-card">
      <template slot="header">
        <div class="card-header">
          <span>医生管理</span>
          <el-button type="primary" size="small" @click="addDoctor">新增医生</el-button>
        </div>
      </template>
      <div class="doctor-search">
        <el-form :inline="true" :model="searchForm" class="doctor-search-form">
          <el-form-item label="医生姓名">
            <el-input id="search-name" name="name" v-model="searchForm.name" placeholder="请输入医生姓名" clearable></el-input>
          </el-form-item>
          <el-form-item label="科室">
            <el-select id="search-department" name="department" v-model="searchForm.department" placeholder="请选择科室" clearable>
              <el-option label="内科" value="1"></el-option>
              <el-option label="外科" value="2"></el-option>
              <el-option label="儿科" value="3"></el-option>
              <el-option label="妇产科" value="4"></el-option>
              <el-option label="眼科" value="5"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="searchDoctor">查询</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div class="doctor-table">
        <el-table :data="doctorList" stripe style="width: 100%">
          <el-table-column prop="id" label="医生ID" width="80"></el-table-column>
          <el-table-column prop="name" label="姓名" width="100"></el-table-column>
          <el-table-column prop="department" label="科室" width="100"></el-table-column>
          <el-table-column prop="title" label="职称" width="100"></el-table-column>
          <el-table-column prop="phone" label="手机号" width="150"></el-table-column>
          <el-table-column prop="email" label="邮箱" width="200"></el-table-column>
          <el-table-column prop="specialty" label="专长" width="200"></el-table-column>
          <el-table-column prop="status" label="状态" width="80">
            <template slot-scope="scope">
              <el-tag :type="(scope.row.status == 1 || scope.row.status == '1') ? 'success' : 'danger'">
                {{ (scope.row.status == 1 || scope.row.status == '1') ? '在岗' : '离岗' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="150" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="editDoctor(scope.row)">编辑</el-button>
              <el-button type="danger" size="small" @click="deleteDoctor(scope.row.id)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="doctor-pagination">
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

    <!-- 新增/编辑医生对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="姓名" prop="name">
          <el-input id="form-name" name="name" v-model="formData.name" placeholder="请输入姓名"></el-input>
        </el-form-item>
        <el-form-item label="科室" prop="department">
          <el-select id="form-department" name="department" v-model="formData.department" placeholder="请选择科室">
            <el-option label="内科" value="1"></el-option>
            <el-option label="外科" value="2"></el-option>
            <el-option label="儿科" value="3"></el-option>
            <el-option label="妇产科" value="4"></el-option>
            <el-option label="眼科" value="5"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="职称" prop="title">
          <el-input id="form-title" name="title" v-model="formData.title" placeholder="请输入职称"></el-input>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input id="form-phone" name="phone" v-model="formData.phone" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input id="form-email" name="email" v-model="formData.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="专长" prop="specialty">
          <el-input id="form-specialty" name="specialty" v-model="formData.specialty" placeholder="请输入专长"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select id="form-status" name="status" v-model="formData.status" placeholder="请选择状态">
            <el-option label="在岗" value="1"></el-option>
            <el-option label="离岗" value="0"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveDoctor">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { mapActions } from 'vuex'

export default {
  name: 'Doctor',
  data() {
    return {
      searchForm: {
        name: '',
        department: ''
      },
      doctorList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        id: null,
        name: '',
        department: '',
        title: '',
        phone: '',
        email: '',
        specialty: '',
        status: 1
      },
      formRules: {
        name: [
          { required: true, message: '请输入姓名', trigger: 'blur' }
        ],
        department: [
          { required: true, message: '请选择科室', trigger: 'change' }
        ],
        title: [
          { required: true, message: '请输入职称', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '请输入手机号', trigger: 'blur' }
        ],
        email: [
          { required: true, message: '请输入邮箱', trigger: 'blur' }
        ],
        specialty: [
          { required: true, message: '请输入专长', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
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
    this.getDoctorList()
  },
  methods: {
    ...mapActions([
      'getOverviewData'
    ]),
    // 获取医生列表
    getDoctorList() {
      console.log('开始获取医生列表...')
      console.log('搜索参数:', this.searchForm)
      console.log('分页参数:', { currentPage: this.currentPage, pageSize: this.pageSize })
      // 构建请求参数，包含搜索条件和分页参数
      const params = {
        ...this.searchForm,
        pageNum: this.currentPage,
        pageSize: this.pageSize
      }
      this.$axios.get('/system/doctor/list', { params })
        .then(response => {
          console.log('API响应:', response)
          if (response && response.data) {
            console.log('响应数据:', response.data)
            console.log('医生列表数据:', response.data.rows)
            // 转换后端返回的数据结构为前端期望的格式
            this.doctorList = (response.data.rows || []).map(item => ({
              id: item.id,
              name: item.name,
              department: item.department,
              title: item.title,
              phone: item.phone,
              email: item.email,
              specialty: item.specialty,
              // 确保status字段为字符串类型，与后端保持一致
              status: item.status != null ? item.status.toString() : '0'
            }))
            console.log('转换后的医生列表:', this.doctorList)
            this.total = response.data.total || 0
          } else {
            console.log('响应数据为空')
            this.doctorList = []
            this.total = 0
          }
        })
        .catch(error => {
          console.error('获取医生列表失败:', error)
          this.doctorList = []
          this.total = 0
          this.$message.error('获取医生列表失败')
        })
    },
    addDoctor() {
      this.dialogTitle = '新增医生'
      this.formData = {
        id: null,
        name: '',
        department: null,
        title: '',
        phone: '',
        email: '',
        specialty: '',
        status: 1
      }
      this.dialogVisible = true
    },
    editDoctor(row) {
      this.dialogTitle = '编辑医生'
      this.formData = {
        id: row.id,
        name: row.name,
        department: row.department,
        title: row.title,
        phone: row.phone,
        email: row.email,
        specialty: row.specialty,
        status: parseInt(row.status) || 1
      }
      this.dialogVisible = true
    },
    saveDoctor() {
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          // 确保status字段是字符串类型，与后端匹配
          const doctorData = {
            ...this.formData,
            status: this.formData.status.toString()
          }
          if (this.formData.id) {
            // 编辑医生
            this.$axios.post('/system/doctor/edit', doctorData)
              .then(response => {
                this.$message.success('编辑成功')
                this.dialogVisible = false
                // 直接重新获取列表，保持当前搜索条件
                this.getDoctorList()
                // 更新系统概览数据
                this.getOverviewData()
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('编辑医生失败:', error)
              })
          } else {
            // 新增医生
            this.$axios.post('/system/doctor/add', doctorData)
              .then(response => {
                this.$message.success('新增成功')
                this.dialogVisible = false
                // 直接重新获取列表，保持当前搜索条件
                this.getDoctorList()
                // 更新系统概览数据
                this.getOverviewData()
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('新增医生失败:', error)
              })
          }
        }
      })
    },
    deleteDoctor(id) {
      this.$confirm('确定要删除该医生吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.post('/system/doctor/remove', { ids: [id.toString()] })
          .then(response => {
            if (response && response.data && response.data.code === 200) {
              this.$message.success('删除成功')
              this.getDoctorList()
              // 更新系统概览数据
              this.getOverviewData()
            } else {
              this.$message.error('删除失败: ' + (response.data.msg || '未知错误'))
              console.log('删除医生失败原因:', response.data)
            }
          })
          .catch(error => {
            this.$message.error('操作失败: ' + (error.message || '未知错误'))
            console.error('删除医生失败:', error)
            console.error('删除医生失败详情:', error.response)
          })
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    searchDoctor() {
      this.getDoctorList()
    },
    resetForm() {
      this.searchForm = {
        name: '',
        department: ''
      }
      this.getDoctorList()
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.getDoctorList()
    },
    handleCurrentChange(current) {
      this.currentPage = current
      this.getDoctorList()
    }
  }
}
</script>

<style lang="scss" scoped>
.doctor-container {
  padding: 20px;

  .doctor-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .doctor-search {
      margin-bottom: 20px;
    }

    .doctor-table {
      margin-bottom: 20px;
    }

    .doctor-pagination {
      display: flex;
      justify-content: flex-end;
    }
  }
}
</style>