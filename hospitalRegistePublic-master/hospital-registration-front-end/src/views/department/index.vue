<template>
  <div class="department-container">
    <el-card shadow="never" class="department-card">
      <template slot="header">
        <div class="card-header">
          <span>科室管理</span>
          <el-button type="primary" size="small" @click="addDepartment">新增科室</el-button>
        </div>
      </template>
      <div class="department-search">
        <el-form :inline="true" :model="searchForm" class="department-search-form">
          <el-form-item label="科室名称">
            <el-input id="search-sectionName" name="sectionName" v-model="searchForm.sectionName" placeholder="请输入科室名称" clearable></el-input>
          </el-form-item>
          <el-form-item label="状态">
            <el-select id="search-status" name="status" v-model="searchForm.status" placeholder="请选择状态" clearable>
              <el-option label="正常" value="0"></el-option>
              <el-option label="停用" value="1"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="searchDepartment">查询</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div class="department-table">
        <el-table :data="departmentList" stripe style="width: 100%">
          <el-table-column prop="sectionId" label="科室ID" width="80"></el-table-column>
          <el-table-column prop="sectionName" label="科室名称" width="150"></el-table-column>
          <el-table-column prop="sectionDesc" label="科室描述" min-width="200"></el-table-column>
          <el-table-column prop="status" label="状态" width="80">
            <template slot-scope="scope">
              <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
                {{ scope.row.status === '0' ? '正常' : '停用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="200" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="editDepartment(scope.row)">编辑</el-button>
              <el-button type="success" size="small" @click="manageDoctors(scope.row)">管理医生</el-button>
              <el-button type="danger" size="small" @click="deleteDepartment(scope.row.sectionId)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="department-pagination">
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

    <!-- 新增/编辑科室对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="科室名称" prop="sectionName">
          <el-input id="form-sectionName" name="sectionName" v-model="formData.sectionName" placeholder="请输入科室名称"></el-input>
        </el-form-item>
        <el-form-item label="科室描述" prop="sectionDesc">
          <el-input id="form-sectionDesc" name="sectionDesc" v-model="formData.sectionDesc" placeholder="请输入科室描述" type="textarea"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select id="form-status" name="status" v-model="formData.status" placeholder="请选择状态">
            <el-option label="正常" value="0"></el-option>
            <el-option label="停用" value="1"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveDepartment">保存</el-button>
      </div>
    </el-dialog>

    <!-- 医生管理对话框 -->
    <el-dialog
      :title="doctorDialogTitle"
      :visible.sync="doctorDialogVisible"
      width="800px"
    >
      <div class="doctor-management">
        <div class="doctor-search">
          <el-form :inline="true" :model="doctorSearchForm" class="doctor-search-form">
            <el-form-item label="医生姓名">
              <el-input id="doctor-search-name" name="doctorName" v-model="doctorSearchForm.doctorName" placeholder="请输入医生姓名" clearable></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchDoctors">查询</el-button>
              <el-button @click="resetDoctorForm">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
        <div class="doctor-table">
          <el-table :data="doctorList" stripe style="width: 100%">
            <el-table-column prop="doctorId" label="医生ID" width="80"></el-table-column>
            <el-table-column prop="doctorName" label="医生姓名" width="120"></el-table-column>
            <el-table-column prop="title" label="职称" width="120"></el-table-column>
            <el-table-column prop="specialty" label="专长" width="200"></el-table-column>
            <el-table-column prop="status" label="状态" width="80">
              <template slot-scope="scope">
                <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
                  {{ scope.row.status === '0' ? '正常' : '停用' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="150" fixed="right">
              <template slot-scope="scope">
                <el-button type="primary" size="small" @click="editDoctor(scope.row)">编辑</el-button>
                <el-button type="danger" size="small" @click="deleteDoctor(scope.row.doctorId)">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
        </div>
        <div class="doctor-pagination">
          <el-pagination
            @size-change="handleDoctorSizeChange"
            @current-change="handleDoctorCurrentChange"
            :current-page="doctorCurrentPage"
            :page-sizes="[10, 20, 50, 100]"
            :page-size="doctorPageSize"
            layout="total, sizes, prev, pager, next, jumper"
            :total="doctorTotal"
          ></el-pagination>
        </div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="doctorDialogVisible = false">关闭</el-button>
        <el-button type="primary" @click="addDoctor">新增医生</el-button>
      </div>
    </el-dialog>

    <!-- 新增/编辑医生对话框 -->
    <el-dialog
      :title="doctorFormTitle"
      :visible.sync="doctorFormVisible"
      width="600px"
    >
      <el-form :model="doctorForm" :rules="doctorFormRules" ref="doctorFormRef" label-width="120px">
        <el-form-item label="医生姓名" prop="doctorName">
          <el-input id="doctor-form-name" name="doctorName" v-model="doctorForm.doctorName" placeholder="请输入医生姓名"></el-input>
        </el-form-item>
        <el-form-item label="职称" prop="title">
          <el-input id="doctor-form-title" name="title" v-model="doctorForm.title" placeholder="请输入职称"></el-input>
        </el-form-item>
        <el-form-item label="专长" prop="specialty">
          <el-input id="doctor-form-specialty" name="specialty" v-model="doctorForm.specialty" placeholder="请输入专长" type="textarea"></el-input>
        </el-form-item>
        <el-form-item label="科室" prop="sectionId">
          <el-select id="doctor-form-section" name="sectionId" v-model="doctorForm.sectionId" placeholder="请选择科室">
            <el-option v-if="currentDepartment" :label="currentDepartment.sectionName" :value="currentDepartment.sectionId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select id="doctor-form-status" name="status" v-model="doctorForm.status" placeholder="请选择状态">
            <el-option label="正常" value="0"></el-option>
            <el-option label="停用" value="1"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="备注">
          <el-input id="doctor-form-remark" name="remark" v-model="doctorForm.remark" placeholder="请输入备注" type="textarea"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="doctorFormVisible = false">取消</el-button>
        <el-button type="primary" @click="saveDoctor">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Department',
  data() {
    return {
      searchForm: {
        sectionName: '',
        status: ''
      },
      departmentList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        sectionId: null,
        sectionName: '',
        sectionDesc: '',
        status: '0'
      },
      formRules: {
        sectionName: [
          { required: true, message: '请输入科室名称', trigger: 'blur' }
        ],
        sectionDesc: [
          { required: true, message: '请输入科室描述', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ]
      },
      loading: false,
      doctorDialogVisible: false,
      doctorDialogTitle: '',
      currentDepartment: null,
      doctorSearchForm: {
        doctorName: ''
      },
      doctorList: [],
      doctorCurrentPage: 1,
      doctorPageSize: 10,
      doctorTotal: 0,
      doctorFormVisible: false,
      doctorFormTitle: '',
      doctorForm: {
        doctorId: null,
        doctorName: '',
        title: '',
        specialty: '',
        sectionId: null,
        status: '0',
        remark: ''
      },
      doctorFormRules: {
        doctorName: [
          { required: true, message: '请输入医生姓名', trigger: 'blur' }
        ],
        title: [
          { required: true, message: '请输入职称', trigger: 'blur' }
        ],
        specialty: [
          { required: true, message: '请输入专长', trigger: 'blur' }
        ],
        sectionId: [
          { required: true, message: '请选择科室', trigger: 'change' }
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
    this.getDepartmentList()
  },
  methods: {
    // 获取科室列表
    async getDepartmentList() {
      if (this.loading) return
      try {
        const response = await this.$axios.get('/system/section/list', { params: this.searchForm })
        if (response && response.data) {
          this.departmentList = response.data.rows || []
          this.total = response.data.total || 0
        } else {
          this.departmentList = []
          this.total = 0
        }
      } catch (error) {
        this.departmentList = []
        this.total = 0
        this.$message.error('获取科室列表失败')
        console.error('获取科室列表失败:', error)
      }
    },
    addDepartment() {
      this.dialogTitle = '新增科室'
      this.formData = {
        sectionId: null,
        sectionName: '',
        sectionDesc: '',
        status: '0'
      }
      this.dialogVisible = true
    },
    editDepartment(row) {
      this.dialogTitle = '编辑科室'
      this.formData = {
        sectionId: row.sectionId,
        sectionName: row.sectionName,
        sectionDesc: row.sectionDesc,
        status: row.status
      }
      this.dialogVisible = true
    },
    saveDepartment() {
      this.$refs.formRef.validate(async (valid) => {
        if (valid && !this.loading) {
          this.loading = true
          const departmentData = {
            sectionId: this.formData.sectionId,
            sectionName: this.formData.sectionName,
            sectionDesc: this.formData.sectionDesc,
            status: this.formData.status
          }
          try {
            let response
            if (this.formData.sectionId) {
              // 编辑科室
              response = await this.$axios.put('/system/section', departmentData)
            } else {
              // 新增科室
              response = await this.$axios.post('/system/section', departmentData)
            }
            
            if (response && response.data && response.data.code === 200) {
              this.$message.success(this.formData.sectionId ? '编辑成功' : '新增成功')
              // 先重新获取列表，再关闭对话框
              await this.getDepartmentList()
              this.dialogVisible = false
            } else {
              this.$message.error(this.formData.sectionId ? '编辑失败' : '新增失败')
            }
          } catch (error) {
            this.$message.error('操作失败')
            console.error(this.formData.sectionId ? '编辑科室失败:' : '新增科室失败:', error)
          } finally {
            this.loading = false
          }
        }
      })
    },
    deleteDepartment(id) {
      if (this.loading) return
      this.$confirm('确定要删除该科室吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        this.loading = true
        try {
          console.log('删除科室请求参数:', { ids: [id] })
          const response = await this.$axios.post('/system/section/remove', { ids: [id] })
          console.log('删除科室请求响应:', response)
          
          if (response && response.data) {
            if (response.data.code === 200) {
              this.$message.success('删除成功')
              await this.getDepartmentList()
            } else {
              this.$message.error('删除失败: ' + (response.data.msg || '未知错误'))
              console.log('删除科室失败原因:', response.data)
            }
          } else {
            this.$message.error('删除失败: 无效的响应数据')
            console.log('删除科室失败原因: 无效的响应数据', response)
          }
        } catch (error) {
          this.$message.error('操作失败: ' + (error.message || '未知错误'))
          console.error('删除科室失败:', error)
          console.error('删除科室失败详情:', error.response)
        } finally {
          this.loading = false
        }
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    manageDoctors(row) {
      this.currentDepartment = row
      this.doctorDialogTitle = `${row.sectionName} - 医生管理`
      this.doctorDialogVisible = true
      this.getDoctorList()
    },
    async getDoctorList() {
      // 不检查loading状态，确保在saveDoctor和deleteDoctor调用时能够执行
      // 不修改loading状态，让调用方负责管理loading状态
      try {
        if (!this.currentDepartment) {
          this.doctorList = []
          this.doctorTotal = 0
          return
        }
        const params = {
          name: this.doctorSearchForm.doctorName,
          department: this.currentDepartment.sectionId
        }
        const response = await this.$axios.get('/system/doctor/list', { params })
        console.log('获取医生列表响应:', response)
        if (response && response.data) {
          // 转换后端返回的数据结构为前端期望的格式
          this.doctorList = (response.data.rows || []).map(item => ({
            doctorId: item.id,
            doctorName: item.name,
            title: item.title,
            specialty: item.specialty,
            status: item.status,
            sectionId: item.department
          }))
          console.log('转换后的医生列表:', this.doctorList)
          this.doctorTotal = response.data.total || 0
        } else {
          this.doctorList = []
          this.doctorTotal = 0
        }
      } catch (error) {
        this.doctorList = []
        this.doctorTotal = 0
        this.$message.error('获取医生列表失败')
        console.error('获取医生列表失败:', error)
      }
    },
    addDoctor() {
      this.doctorFormTitle = '新增医生'
      this.doctorForm = {
        doctorId: null,
        doctorName: '',
        title: '',
        specialty: '',
        sectionId: this.currentDepartment.sectionId,
        status: '0',
        remark: ''
      }
      this.doctorFormVisible = true
    },
    editDoctor(row) {
      this.doctorFormTitle = '编辑医生'
      this.doctorForm = {
        doctorId: row.doctorId,
        doctorName: row.doctorName,
        title: row.title,
        specialty: row.specialty,
        sectionId: row.sectionId,
        status: row.status,
        remark: row.remark || ''
      }
      this.doctorFormVisible = true
    },
    saveDoctor() {
      this.$refs.doctorFormRef.validate(async (valid) => {
        if (valid && !this.loading) {
          this.loading = true
          const doctorData = {
            id: this.doctorForm.doctorId,
            name: this.doctorForm.doctorName,
            title: this.doctorForm.title,
            specialty: this.doctorForm.specialty,
            department: Number(this.doctorForm.sectionId), // 确保是数字类型
            status: this.doctorForm.status,
            remark: this.doctorForm.remark
          }
          console.log('保存医生请求参数:', doctorData)
          try {
            let response
            if (this.doctorForm.doctorId) {
              // 编辑医生
              console.log('发送编辑医生请求')
              response = await this.$axios.post('/system/doctor/edit', doctorData)
            } else {
              // 新增医生
              console.log('发送新增医生请求')
              response = await this.$axios.post('/system/doctor/add', doctorData)
            }
            console.log('保存医生请求响应:', response)
            
            if (response && response.data && response.data.code === 200) {
              this.$message.success(this.doctorForm.doctorId ? '编辑成功' : '新增成功')
              // 先重新获取列表，再关闭对话框
              await this.getDoctorList()
              this.doctorFormVisible = false
            } else {
              this.$message.error(response.data.msg || (this.doctorForm.doctorId ? '编辑失败' : '新增失败'))
              console.log('保存医生失败原因:', response.data)
            }
          } catch (error) {
            this.$message.error('操作失败')
            console.error(this.doctorForm.doctorId ? '编辑医生失败:' : '新增医生失败:', error)
            console.error('保存医生失败详情:', error.response)
          } finally {
            this.loading = false
          }
        }
      })
    },
    deleteDoctor(id) {
      if (this.loading) return
      console.log('开始删除医生，ID:', id)
      if (!id) {
        this.$message.error('删除失败: 医生ID为空')
        return
      }
      this.$confirm('确定要删除该医生吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(async () => {
        this.loading = true
        try {
          const deleteData = { ids: [id.toString()] }
          console.log('删除医生请求参数:', deleteData)
          console.log('发送删除医生请求')
          // 手动设置Content-Type头，确保请求体被正确发送
          const response = await this.$axios.post('/system/doctor/remove', deleteData, {
            headers: {
              'Content-Type': 'application/json;charset=UTF-8'
            }
          })
          console.log('删除医生请求响应:', response)
          
          if (response && response.data) {
            if (response.data.code === 200) {
              this.$message.success('删除成功')
              await this.getDoctorList()
            } else {
              this.$message.error('删除失败: ' + (response.data.msg || '未知错误'))
              console.log('删除医生失败原因:', response.data)
            }
          } else {
            this.$message.error('删除失败: 无效的响应数据')
            console.log('删除医生失败原因: 无效的响应数据', response)
          }
        } catch (error) {
          this.$message.error('操作失败: ' + (error.message || '未知错误'))
          console.error('删除医生失败:', error)
          console.error('删除医生失败详情:', error.response)
        } finally {
          this.loading = false
        }
      }).catch(() => {
        this.$message.info('已取消删除')
        console.log('用户取消删除操作')
      })
    },
    searchDepartment() {
      this.getDepartmentList()
    },
    resetForm() {
      this.searchForm = {
        sectionName: '',
        status: ''
      }
      this.getDepartmentList()
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.getDepartmentList()
    },
    handleCurrentChange(current) {
      this.currentPage = current
      this.getDepartmentList()
    },
    searchDoctors() {
      this.getDoctorList()
    },
    resetDoctorForm() {
      this.doctorSearchForm = {
        doctorName: ''
      }
      this.getDoctorList()
    },
    handleDoctorSizeChange(size) {
      this.doctorPageSize = size
      this.getDoctorList()
    },
    handleDoctorCurrentChange(current) {
      this.doctorCurrentPage = current
      this.getDoctorList()
    }
  }
}
</script>

<style lang="scss" scoped>
.department-container {
  padding: 20px;

  .department-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .department-search {
      margin-bottom: 20px;
    }

    .department-table {
      margin-bottom: 20px;
    }

    .department-pagination {
      display: flex;
      justify-content: flex-end;
    }

    .doctor-management {
      .doctor-search {
        margin-bottom: 20px;
      }

      .doctor-table {
        margin-bottom: 20px;
      }

      .doctor-pagination {
        display: flex;
        justify-content: flex-end;
        margin-bottom: 20px;
      }
    }
  }
}
</style>