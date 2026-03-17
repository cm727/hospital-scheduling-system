<template>
  <div class="scheduling-container">
    <el-card shadow="never" class="scheduling-card">
      <template slot="header">
        <div class="card-header">
          <span>排班管理</span>
          <div>
            <el-button type="primary" size="small" @click="addScheduling">新增排班</el-button>
            <el-button type="success" size="small" @click="showIntelligentSchedulingDialog">智能排班</el-button>
          </div>
        </div>
      </template>
      <div class="scheduling-search">
        <el-form :inline="true" :model="searchForm" class="scheduling-search-form">
          <el-form-item label="科室">
            <el-input id="search-sectionName" name="sectionName" v-model="searchForm.sectionName" placeholder="请输入科室名称" clearable></el-input>
          </el-form-item>
          <el-form-item label="医生">
            <el-input id="search-doctorName" name="doctorName" v-model="searchForm.doctorName" placeholder="请输入医生姓名" clearable></el-input>
          </el-form-item>
          <el-form-item label="排班日期">
            <el-date-picker
              id="search-schedulingDate"
              name="schedulingDate"
              v-model="searchForm.schedulingDate"
              type="date"
              placeholder="选择日期"
              format="yyyy-MM-dd"
              value-format="yyyy-MM-dd"
              clearable
            ></el-date-picker>
          </el-form-item>
          <el-form-item label="状态">
            <el-select id="search-status" name="status" v-model="searchForm.status" placeholder="请选择状态" clearable>
              <el-option label="正常" value="0"></el-option>
              <el-option label="停用" value="1"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="searchScheduling">查询</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div class="scheduling-table">
        <el-table :data="schedulingList" stripe style="width: 100%">
          <el-table-column prop="id" label="排班ID" width="80"></el-table-column>
          <el-table-column prop="sectionName" label="科室" width="120"></el-table-column>
          <el-table-column prop="doctorName" label="医生" width="120"></el-table-column>
          <el-table-column prop="schedulingDate" label="排班日期" width="120"></el-table-column>
          <el-table-column prop="schedulingTime" label="排班时间段" width="150"></el-table-column>
          <el-table-column prop="registrationFee" label="费用" width="100"></el-table-column>
          <el-table-column prop="maxNumber" label="可预约人数" width="100"></el-table-column>
          <el-table-column prop="currentNumber" label="已预约人数" width="100"></el-table-column>
          <el-table-column prop="status" label="状态" width="80">
            <template slot-scope="scope">
              <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
                {{ scope.row.status === '0' ? '正常' : '停用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="150" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="editScheduling(scope.row)">编辑</el-button>
              <el-button type="danger" size="small" @click="deleteScheduling(scope.row.id)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="scheduling-pagination">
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

    <!-- 新增/编辑排班对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="600px"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="科室ID" prop="sectionId">
          <el-input id="form-sectionId" name="sectionId" v-model="formData.sectionId" placeholder="请输入科室ID"></el-input>
        </el-form-item>
        <el-form-item label="科室名称" prop="sectionName">
          <el-input id="form-sectionName" name="sectionName" v-model="formData.sectionName" placeholder="请输入科室名称"></el-input>
        </el-form-item>
        <el-form-item label="医生ID" prop="doctorId">
          <el-input id="form-doctorId" name="doctorId" v-model="formData.doctorId" placeholder="请输入医生ID"></el-input>
        </el-form-item>
        <el-form-item label="医生姓名" prop="doctorName">
          <el-input id="form-doctorName" name="doctorName" v-model="formData.doctorName" placeholder="请输入医生姓名"></el-input>
        </el-form-item>
        <el-form-item label="排班日期" prop="schedulingDate">
          <el-date-picker
            id="form-schedulingDate"
            name="schedulingDate"
            v-model="formData.schedulingDate"
            type="date"
            placeholder="选择日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="排班类型" prop="schedulingTypeId">
          <el-select id="form-schedulingTypeId" name="schedulingTypeId" v-model="formData.schedulingTypeId" placeholder="请选择排班类型" @change="handleSchedulingTypeChange">
            <el-option v-for="type in schedulingTypeList" :key="type.id" :label="type.typeName" :value="type.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="排班时间段" prop="schedulingTime" v-if="false">
          <el-select id="form-schedulingTime" name="schedulingTime" v-model="formData.schedulingTime" placeholder="请选择排班时间段">
            <el-option label="上午" value="上午"></el-option>
            <el-option label="下午" value="下午"></el-option>
            <el-option label="晚上" value="晚上"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="费用" prop="registrationFee">
          <el-input id="form-registrationFee" name="registrationFee" v-model.number="formData.registrationFee" placeholder="请输入费用" type="number"></el-input>
        </el-form-item>
        <el-form-item label="可预约人数" prop="maxNumber">
          <el-input id="form-maxNumber" name="maxNumber" v-model.number="formData.maxNumber" placeholder="请输入可预约人数" type="number"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select id="form-status" name="status" v-model="formData.status" placeholder="请选择状态">
            <el-option label="正常" value="0"></el-option>
            <el-option label="停用" value="1"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="科室配置" prop="sectionConfig">
          <el-input id="form-sectionConfig" name="sectionConfig" v-model="formData.sectionConfig" placeholder="请输入科室特殊配置" type="textarea"></el-input>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input id="form-remark" name="remark" v-model="formData.remark" placeholder="请输入备注" type="textarea"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveScheduling">保存</el-button>
      </div>
    </el-dialog>

    <!-- 智能排班对话框 -->
    <el-dialog
      title="智能排班"
      :visible.sync="intelligentSchedulingVisible"
      width="600px"
    >
      <el-form :model="intelligentSchedulingForm" :rules="intelligentSchedulingRules" ref="intelligentSchedulingRef" label-width="120px">
        <el-form-item label="开始日期" prop="startDate">
          <el-date-picker
            id="intelligent-startDate"
            name="startDate"
            v-model="intelligentSchedulingForm.startDate"
            type="date"
            placeholder="选择开始日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="结束日期" prop="endDate">
          <el-date-picker
            id="intelligent-endDate"
            name="endDate"
            v-model="intelligentSchedulingForm.endDate"
            type="date"
            placeholder="选择结束日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="科室" prop="department">
          <el-input 
            id="intelligent-department"
            name="department"
            v-model="intelligentSchedulingForm.department" 
            placeholder="请输入科室名称，留空表示所有科室"
          ></el-input>
        </el-form-item>
        <el-form-item label="医生ID" prop="doctorId">
          <el-input 
            id="intelligent-doctorId"
            name="doctorId"
            v-model="intelligentSchedulingForm.doctorId" 
            placeholder="请输入医生ID，留空表示所有医生"
          ></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="intelligentSchedulingVisible = false">取消</el-button>
        <el-button type="primary" @click="executeIntelligentScheduling">执行智能排班</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'Scheduling',
  data() {
    return {
      searchForm: {
        sectionName: '',
        doctorName: '',
        schedulingDate: '',
        status: ''
      },
      schedulingList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      schedulingTypeList: [],
      formData: {
        id: null,
        sectionId: '',
        sectionName: '',
        doctorId: '',
        doctorName: '',
        schedulingDate: '',
        schedulingTime: '',
        schedulingTypeId: null,
        schedulingTypeName: '',
        registrationFee: 0,
        maxNumber: 0,
        currentNumber: 0,
        sectionConfig: '',
        status: '0',
        remark: ''
      },
      formRules: {
        sectionId: [
          { required: true, message: '请输入科室ID', trigger: 'blur' }
        ],
        sectionName: [
          { required: true, message: '请输入科室名称', trigger: 'blur' }
        ],
        doctorId: [
          { required: true, message: '请输入医生ID', trigger: 'blur' }
        ],
        doctorName: [
          { required: true, message: '请输入医生姓名', trigger: 'blur' }
        ],
        schedulingDate: [
          { required: true, message: '请选择排班日期', trigger: 'change' }
        ],
        schedulingTypeId: [
          { required: true, message: '请选择排班类型', trigger: 'change' }
        ],
        registrationFee: [
          { required: true, message: '请输入挂号费用', trigger: 'blur' },
          { type: 'number', min: 0, message: '请输入有效费用', trigger: 'blur', transform: (value) => Number(value) }
        ],
        maxNumber: [
          { required: true, message: '请输入可预约人数', trigger: 'blur' },
          { type: 'number', min: 1, message: '可预约人数至少为1', trigger: 'blur' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ]
      },
      // 智能排班表单数据
      intelligentSchedulingVisible: false,
      intelligentSchedulingForm: {
        startDate: '',
        endDate: '',
        department: '',
        doctorId: ''
      },
      // 智能排班表单验证规则
      intelligentSchedulingRules: {
        startDate: [
          { required: true, message: '请选择开始日期', trigger: 'change' }
        ],
        endDate: [
          { required: true, message: '请选择结束日期', trigger: 'change' }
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
    this.getSchedulingTypeList()
    this.getSchedulingList()
  },
  methods: {
    // 获取排班类型列表
    getSchedulingTypeList() {
      this.$axios.get('/system/schedulingType/list')
        .then(response => {
          if (response && response.data) {
            this.schedulingTypeList = response.data.rows || []
          } else {
            this.schedulingTypeList = []
          }
        })
        .catch(error => {
          this.schedulingTypeList = []
          console.error('获取排班类型列表失败:', error)
        })
    },
    // 处理排班类型选择变化
    handleSchedulingTypeChange(value) {
      const selectedType = this.schedulingTypeList.find(type => type.id === value)
      if (selectedType) {
        this.formData.schedulingTypeName = selectedType.typeName
        this.formData.schedulingTime = selectedType.typeName
      }
    },
    // 获取排班列表
    getSchedulingList() {
      const params = {
        ...this.searchForm,
        pageNum: this.currentPage,
        pageSize: this.pageSize
      }
      this.$axios.get('/system/scheduling/list', { params })
        .then(response => {
          if (response && response.data) {
            this.schedulingList = response.data.rows || []
            this.total = response.data.total || 0
          } else {
            this.schedulingList = []
            this.total = 0
          }
        })
        .catch(error => {
          this.$message.error('获取排班列表失败')
          console.error('获取排班列表失败:', error)
        })
    },
    addScheduling() {
      this.dialogTitle = '新增排班'
      this.formData = {
        id: null,
        sectionId: '',
        sectionName: '',
        doctorId: '',
        doctorName: '',
        schedulingDate: '',
        schedulingTime: '',
        registrationFee: 0,
        maxNumber: 0,
        currentNumber: 0,
        sectionConfig: '',
        status: '0',
        remark: ''
      }
      this.dialogVisible = true
    },
    editScheduling(row) {
      this.dialogTitle = '编辑排班'
      this.formData = {
        id: row.id,
        sectionId: row.sectionId,
        sectionName: row.sectionName,
        doctorId: row.doctorId,
        doctorName: row.doctorName,
        schedulingDate: row.schedulingDate,
        schedulingTime: row.schedulingTime,
        schedulingTypeId: row.schedulingTypeId,
        schedulingTypeName: row.schedulingTypeName,
        registrationFee: row.registrationFee,
        maxNumber: row.maxNumber,
        currentNumber: row.currentNumber,
        sectionConfig: row.sectionConfig || '',
        status: row.status,
        remark: row.remark
      }
      this.dialogVisible = true
    },
    saveScheduling() {
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          console.log('保存排班请求参数:', this.formData)
          if (this.formData.id) {
            // 编辑排班
            console.log('发送编辑排班请求')
            this.$axios.put('/system/scheduling', this.formData)
              .then(response => {
                console.log('编辑排班请求响应:', response)
                if (response && response.data && response.data.code === 200) {
                  this.$message.success('编辑成功')
                  this.dialogVisible = false
                  // 重置搜索条件并重新获取列表
                  this.searchForm = {
                    sectionName: '',
                    doctorName: '',
                    schedulingDate: '',
                    status: ''
                  }
                  this.getSchedulingList()
                } else {
                  this.$message.error('编辑失败')
                  console.log('编辑排班失败原因:', response.data)
                }
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('编辑排班失败:', error)
                console.error('编辑排班失败详情:', error.response)
              })
          } else {
            // 新增排班
            console.log('发送新增排班请求')
            this.$axios.post('/system/scheduling', this.formData)
              .then(response => {
                console.log('新增排班请求响应:', response)
                if (response && response.data && response.data.code === 200) {
                  this.$message.success('新增成功')
                  this.dialogVisible = false
                  // 重置搜索条件并重新获取列表
                  this.searchForm = {
                    sectionName: '',
                    doctorName: '',
                    schedulingDate: '',
                    status: ''
                  }
                  this.getSchedulingList()
                } else {
                  this.$message.error('新增失败')
                  console.log('新增排班失败原因:', response.data)
                }
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('新增排班失败:', error)
                console.error('新增排班失败详情:', error.response)
              })
          }
        }
      })
    },
    deleteScheduling(id) {
      this.$confirm('确定要删除该排班吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete(`/system/scheduling/${id}`)
          .then(response => {
            if (response && response.data && response.data.code === 200) {
              this.$message.success('删除成功')
              this.getSchedulingList()
            } else {
              this.$message.error('删除失败')
            }
          })
          .catch(error => {
            this.$message.error('操作失败')
            console.error('删除排班失败:', error)
          })
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    searchScheduling() {
      this.getSchedulingList()
    },
    resetForm() {
      this.searchForm = {
        sectionName: '',
        doctorName: '',
        schedulingDate: '',
        status: ''
      }
      this.getSchedulingList()
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.getSchedulingList()
    },
    handleCurrentChange(current) {
      this.currentPage = current
      this.getSchedulingList()
    },
    // 显示智能排班对话框
    showIntelligentSchedulingDialog() {
      this.intelligentSchedulingForm = {
        startDate: '',
        endDate: '',
        department: '',
        doctorId: ''
      }
      this.intelligentSchedulingVisible = true
    },
    // 执行智能排班
    executeIntelligentScheduling() {
      this.$refs.intelligentSchedulingRef.validate((valid) => {
        if (valid) {
          const formData = this.intelligentSchedulingForm
          
          // 根据不同条件调用不同的智能排班接口
          let apiUrl = ''
          let params = {
            startDate: formData.startDate,
            endDate: formData.endDate
          }
          
          if (formData.doctorId) {
            // 为单个医生排班
            apiUrl = `/system/scheduling/intelligent/doctor/${formData.doctorId}`
          } else if (formData.department) {
            // 为特定科室排班
            apiUrl = `/system/scheduling/intelligent/department`
            params.department = formData.department
          } else {
            // 为所有科室排班
            apiUrl = `/system/scheduling/intelligent`
          }
          
          this.$axios.post(apiUrl, params)
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                this.$message.success('智能排班执行成功')
                this.intelligentSchedulingVisible = false
                // 刷新排班列表
                this.getSchedulingList()
              } else {
                this.$message.error('智能排班执行失败')
              }
            })
            .catch(error => {
              this.$message.error('操作失败')
              console.error('执行智能排班失败:', error)
            })
        }
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.scheduling-container {
  padding: 20px;

  .scheduling-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .scheduling-search {
      margin-bottom: 20px;
    }

    .scheduling-table {
      margin-bottom: 20px;
    }

    .scheduling-pagination {
      display: flex;
      justify-content: flex-end;
    }
  }
}
</style>
