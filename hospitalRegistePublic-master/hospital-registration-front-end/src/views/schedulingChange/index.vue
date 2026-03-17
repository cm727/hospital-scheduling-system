<template>
  <div class="scheduling-change-container">
    <el-card shadow="never" class="scheduling-change-card">
      <template slot="header">
        <div class="card-header">
          <span>调班申请管理</span>
          <el-button type="primary" size="small" @click="openAddDialog">提交调班申请</el-button>
        </div>
      </template>
      <div class="scheduling-change-dashboard">
        <div class="search-section">
          <el-form :inline="true" :model="searchForm" class="search-form">
            <el-form-item label="申请人">
              <el-input v-model="searchForm.applicantName" placeholder="请输入申请人姓名" clearable></el-input>
            </el-form-item>
            <el-form-item label="调班对象">
              <el-input v-model="searchForm.targetName" placeholder="请输入调班对象姓名" clearable></el-input>
            </el-form-item>
            <el-form-item label="原排班日期">
              <el-date-picker
                v-model="searchForm.originalDate"
                type="date"
                placeholder="选择日期"
                format="yyyy-MM-dd"
                value-format="yyyy-MM-dd"
                clearable
              ></el-date-picker>
            </el-form-item>
            <el-form-item label="状态">
              <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
                <el-option label="待审批" value="0"></el-option>
                <el-option label="已同意" value="1"></el-option>
                <el-option label="已拒绝" value="2"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchChange">查询</el-button>
              <el-button @click="resetForm">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
        <div class="change-list-section">
          <el-table :data="changeList" stripe style="width: 100%">
            <el-table-column prop="applicantName" label="申请人" width="120"></el-table-column>
            <el-table-column prop="applicantSectionName" label="申请人科室" width="150"></el-table-column>
            <el-table-column prop="originalDate" label="原排班日期" width="120"></el-table-column>
            <el-table-column prop="originalSchedulingTypeName" label="原排班类型" width="150"></el-table-column>
            <el-table-column prop="targetName" label="调班对象" width="120"></el-table-column>
            <el-table-column prop="targetSectionName" label="调班对象科室" width="150"></el-table-column>
            <el-table-column prop="targetDate" label="目标排班日期" width="120"></el-table-column>
            <el-table-column prop="targetSchedulingTypeName" label="目标排班类型" width="150"></el-table-column>
            <el-table-column prop="changeReason" label="调班原因" show-overflow-tooltip></el-table-column>
            <el-table-column prop="status" label="状态" width="100">
              <template slot-scope="scope">
                <el-tag :type="getStatusType(scope.row.status)">
                  {{ getStatusText(scope.row.status) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="approvalRemark" label="审批意见" show-overflow-tooltip></el-table-column>
            <el-table-column prop="createTime" label="提交时间" width="180"></el-table-column>
            <el-table-column label="操作" width="200" fixed="right">
              <template slot-scope="scope">
                <el-button type="primary" size="small" @click="viewDetails(scope.row)">查看详情</el-button>
                <el-button type="success" size="small" @click="approveChange(scope.row)" v-if="scope.row.status === '0'">审批</el-button>
                <el-button type="danger" size="small" @click="deleteChange(scope.row)" v-if="scope.row.status === '0'">删除</el-button>
              </template>
            </el-table-column>
          </el-table>
          <div class="pagination-container">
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
        </div>
      </div>
    </el-card>

    <!-- 提交调班申请对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="800px"
    >
      <el-form :model="formData" :rules="formRules" ref="formDataRef" label-width="120px">
        <el-form-item label="申请人" prop="applicantId">
          <el-select v-model="formData.applicantId" placeholder="请选择申请人" @change="handleApplicantChange">
            <el-option v-for="doctor in doctorList" :key="doctor.doctorId" :label="doctor.doctorName" :value="doctor.doctorId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="原排班" prop="originalSchedulingId">
          <el-select v-model="formData.originalSchedulingId" placeholder="请选择原排班" @change="handleOriginalSchedulingChange">
            <el-option v-for="scheduling in originalSchedulingList" :key="scheduling.id" :label="scheduling.schedulingDate + ' ' + scheduling.schedulingTypeName" :value="scheduling.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="调班对象" prop="targetId">
          <el-select v-model="formData.targetId" placeholder="请选择调班对象" @change="handleTargetChange">
            <el-option v-for="doctor in doctorList" :key="doctor.doctorId" :label="doctor.doctorName" :value="doctor.doctorId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="目标排班" prop="targetSchedulingId">
          <el-select v-model="formData.targetSchedulingId" placeholder="请选择目标排班" @change="handleTargetSchedulingChange">
            <el-option v-for="scheduling in targetSchedulingList" :key="scheduling.id" :label="scheduling.schedulingDate + ' ' + scheduling.schedulingTypeName" :value="scheduling.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="调班原因" prop="changeReason">
          <el-input v-model="formData.changeReason" placeholder="请输入调班原因" type="textarea" :rows="3"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveChange">保存</el-button>
      </div>
    </el-dialog>

    <!-- 调班申请详情对话框 -->
    <el-dialog
      :title="'调班申请详情'"
      :visible.sync="detailDialogVisible"
      width="800px"
    >
      <div v-if="currentChange" class="change-details">
        <el-descriptions :column="1" border>
          <el-descriptions-item label="申请人">
            {{ currentChange.applicantName }}
          </el-descriptions-item>
          <el-descriptions-item label="申请人科室">
            {{ currentChange.applicantSectionName }}
          </el-descriptions-item>
          <el-descriptions-item label="原排班日期">
            {{ currentChange.originalDate }}
          </el-descriptions-item>
          <el-descriptions-item label="原排班类型">
            {{ currentChange.originalSchedulingTypeName }}
          </el-descriptions-item>
          <el-descriptions-item label="调班对象">
            {{ currentChange.targetName }}
          </el-descriptions-item>
          <el-descriptions-item label="调班对象科室">
            {{ currentChange.targetSectionName }}
          </el-descriptions-item>
          <el-descriptions-item label="目标排班日期">
            {{ currentChange.targetDate }}
          </el-descriptions-item>
          <el-descriptions-item label="目标排班类型">
            {{ currentChange.targetSchedulingTypeName }}
          </el-descriptions-item>
          <el-descriptions-item label="调班原因">
            {{ currentChange.changeReason }}
          </el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag :type="getStatusType(currentChange.status)">
              {{ getStatusText(currentChange.status) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="审批意见">
            {{ currentChange.approvalRemark || '无' }}
          </el-descriptions-item>
          <el-descriptions-item label="提交时间">
            {{ currentChange.createTime }}
          </el-descriptions-item>
        </el-descriptions>
      </div>
      <div v-else>
        <el-empty description="暂无详情信息" />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">关闭</el-button>
      </div>
    </el-dialog>

    <!-- 审批调班申请对话框 -->
    <el-dialog
      :title="'审批调班申请 - ' + (currentChange ? currentChange.applicantName : '')"
      :visible.sync="approveDialogVisible"
      width="600px"
    >
      <div v-if="currentChange" class="approve-change">
        <el-form :model="approveForm" :rules="approveRules" ref="approveFormRef" label-width="120px">
          <el-form-item label="当前状态">
            <el-tag :type="getStatusType(currentChange.status)">
              {{ getStatusText(currentChange.status) }}
            </el-tag>
          </el-form-item>
          <el-form-item label="审批结果" prop="status">
            <el-radio-group v-model="approveForm.status">
              <el-radio label="1">同意</el-radio>
              <el-radio label="2">拒绝</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="审批意见" prop="approvalRemark">
            <el-input v-model="approveForm.approvalRemark" placeholder="请输入审批意见" type="textarea" :rows="3"></el-input>
          </el-form-item>
        </el-form>
      </div>
      <div v-else>
        <el-empty description="暂无信息" />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="approveDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveApproveResult">保存审批结果</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import dayjs from 'dayjs'

export default {
  name: 'SchedulingChange',
  data() {
    return {
      searchForm: {
        applicantName: '',
        targetName: '',
        originalDate: '',
        status: ''
      },
      changeList: [],
      doctorList: [],
      originalSchedulingList: [],
      targetSchedulingList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      detailDialogVisible: false,
      approveDialogVisible: false,
      dialogTitle: '提交调班申请',
      formData: {
        id: null,
        applicantId: null,
        applicantName: '',
        applicantSectionId: null,
        applicantSectionName: '',
        originalSchedulingId: null,
        originalDate: '',
        originalSchedulingTypeId: null,
        originalSchedulingTypeName: '',
        targetId: null,
        targetName: '',
        targetSectionId: null,
        targetSectionName: '',
        targetSchedulingId: null,
        targetDate: '',
        targetSchedulingTypeId: null,
        targetSchedulingTypeName: '',
        changeReason: ''
      },
      approveForm: {
        status: '1',
        approvalRemark: ''
      },
      currentChange: null,
      formRules: {
        applicantId: [
          { required: true, message: '请选择申请人', trigger: 'change' }
        ],
        originalSchedulingId: [
          { required: true, message: '请选择原排班', trigger: 'change' }
        ],
        targetId: [
          { required: true, message: '请选择调班对象', trigger: 'change' }
        ],
        targetSchedulingId: [
          { required: true, message: '请选择目标排班', trigger: 'change' }
        ],
        changeReason: [
          { required: true, message: '请输入调班原因', trigger: 'blur' }
        ]
      },
      approveRules: {
        status: [
          { required: true, message: '请选择审批结果', trigger: 'change' }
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
    this.initData()
  },
  methods: {
    // 初始化数据
    initData() {
      this.getDoctorList()
      this.getChangeList()
    },
    // 获取医生列表
    getDoctorList() {
      this.$axios.get('/system/doctor/list')
        .then(response => {
          if (response && response.data) {
            this.doctorList = response.data.rows || []
          } else {
            this.doctorList = []
          }
        })
        .catch(error => {
          this.doctorList = []
          console.error('获取医生列表失败:', error)
        })
    },
    // 获取调班申请列表
    getChangeList() {
      const params = {
        ...this.searchForm
      }
      this.$axios.get('/system/schedulingChange/list', { params })
        .then(response => {
          if (response && response.data) {
            this.changeList = response.data.rows || []
            this.total = response.data.total || 0
          } else {
            this.changeList = []
            this.total = 0
          }
        })
        .catch(error => {
          this.changeList = []
          this.total = 0
          console.error('获取调班申请列表失败:', error)
        })
    },
    // 处理申请人选择变化
    handleApplicantChange(applicantId) {
      const doctor = this.doctorList.find(item => item.doctorId === applicantId)
      if (doctor) {
        this.formData.applicantName = doctor.doctorName
        this.formData.applicantSectionId = doctor.sectionId
        // 获取申请人的排班列表
        this.getOriginalSchedulingList(doctor.doctorId)
      } else {
        this.formData.applicantName = ''
        this.formData.applicantSectionId = null
        this.originalSchedulingList = []
        this.formData.originalSchedulingId = null
        this.formData.originalDate = ''
        this.formData.originalSchedulingTypeId = null
        this.formData.originalSchedulingTypeName = ''
      }
    },
    // 处理原排班选择变化
    handleOriginalSchedulingChange(schedulingId) {
      const scheduling = this.originalSchedulingList.find(item => item.id === schedulingId)
      if (scheduling) {
        this.formData.originalDate = scheduling.schedulingDate
        this.formData.originalSchedulingTypeId = scheduling.schedulingTypeId
        this.formData.originalSchedulingTypeName = scheduling.schedulingTypeName
      } else {
        this.formData.originalDate = ''
        this.formData.originalSchedulingTypeId = null
        this.formData.originalSchedulingTypeName = ''
      }
    },
    // 处理调班对象选择变化
    handleTargetChange(targetId) {
      const doctor = this.doctorList.find(item => item.doctorId === targetId)
      if (doctor) {
        this.formData.targetName = doctor.doctorName
        this.formData.targetSectionId = doctor.sectionId
        // 获取调班对象的排班列表
        this.getTargetSchedulingList(doctor.doctorId)
      } else {
        this.formData.targetName = ''
        this.formData.targetSectionId = null
        this.targetSchedulingList = []
        this.formData.targetSchedulingId = null
        this.formData.targetDate = ''
        this.formData.targetSchedulingTypeId = null
        this.formData.targetSchedulingTypeName = ''
      }
    },
    // 处理目标排班选择变化
    handleTargetSchedulingChange(schedulingId) {
      const scheduling = this.targetSchedulingList.find(item => item.id === schedulingId)
      if (scheduling) {
        this.formData.targetDate = scheduling.schedulingDate
        this.formData.targetSchedulingTypeId = scheduling.schedulingTypeId
        this.formData.targetSchedulingTypeName = scheduling.schedulingTypeName
      } else {
        this.formData.targetDate = ''
        this.formData.targetSchedulingTypeId = null
        this.formData.targetSchedulingTypeName = ''
      }
    },
    // 获取申请人的排班列表
    getOriginalSchedulingList(doctorId) {
      this.$axios.get('/system/scheduling/list', { params: { doctorId } })
        .then(response => {
          if (response && response.data) {
            this.originalSchedulingList = response.data.rows || []
          } else {
            this.originalSchedulingList = []
          }
        })
        .catch(error => {
          this.originalSchedulingList = []
          console.error('获取排班列表失败:', error)
        })
    },
    // 获取调班对象的排班列表
    getTargetSchedulingList(doctorId) {
      this.$axios.get('/system/scheduling/list', { params: { doctorId } })
        .then(response => {
          if (response && response.data) {
            this.targetSchedulingList = response.data.rows || []
          } else {
            this.targetSchedulingList = []
          }
        })
        .catch(error => {
          this.targetSchedulingList = []
          console.error('获取排班列表失败:', error)
        })
    },
    // 打开添加对话框
    openAddDialog() {
      this.dialogTitle = '提交调班申请'
      this.formData = {
        id: null,
        applicantId: null,
        applicantName: '',
        applicantSectionId: null,
        applicantSectionName: '',
        originalSchedulingId: null,
        originalDate: '',
        originalSchedulingTypeId: null,
        originalSchedulingTypeName: '',
        targetId: null,
        targetName: '',
        targetSectionId: null,
        targetSectionName: '',
        targetSchedulingId: null,
        targetDate: '',
        targetSchedulingTypeId: null,
        targetSchedulingTypeName: '',
        changeReason: ''
      }
      this.originalSchedulingList = []
      this.targetSchedulingList = []
      this.dialogVisible = true
    },
    // 保存调班申请
    saveChange() {
      this.$refs.formDataRef.validate((valid) => {
        if (valid) {
          const changeData = {
            ...this.formData,
            createBy: this.$cookies.get('username') || 'system',
            createTime: new Date()
          }
          this.$axios.post('/system/schedulingChange', changeData)
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                this.$message.success('提交成功')
                this.dialogVisible = false
                this.getChangeList()
              } else {
                this.$message.error('提交失败')
              }
            })
            .catch(error => {
              this.$message.error('提交失败')
              console.error('提交调班申请失败:', error)
            })
        }
      })
    },
    // 查看详情
    viewDetails(row) {
      this.currentChange = row
      this.detailDialogVisible = true
    },
    // 审批调班申请
    approveChange(row) {
      this.currentChange = row
      this.approveForm = {
        status: '1',
        approvalRemark: ''
      }
      this.approveDialogVisible = true
    },
    // 保存审批结果
    saveApproveResult() {
      this.$refs.approveFormRef.validate((valid) => {
        if (valid && this.currentChange) {
          this.$axios.put(`/system/schedulingChange/approve/${this.currentChange.id}`, {
            status: this.approveForm.status,
            approvalRemark: this.approveForm.approvalRemark
          })
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                this.$message.success('审批成功')
                this.approveDialogVisible = false
                this.getChangeList()
              } else {
                this.$message.error('审批失败')
              }
            })
            .catch(error => {
              this.$message.error('审批失败')
              console.error('审批调班申请失败:', error)
            })
        }
      })
    },
    // 删除调班申请
    deleteChange(row) {
      this.$confirm('确定要删除这条调班申请吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
      .then(() => {
        this.$axios.delete(`/system/schedulingChange/delete/${row.id}`)
          .then(response => {
            if (response && response.data && response.data.code === 200) {
              this.$message.success('删除成功')
              this.getChangeList()
            } else {
              this.$message.error('删除失败')
            }
          })
          .catch(error => {
            this.$message.error('删除失败')
            console.error('删除调班申请失败:', error)
          })
      })
      .catch(() => {
        this.$message.info('已取消删除')
      })
    },
    // 搜索调班申请
    searchChange() {
      this.currentPage = 1
      this.getChangeList()
    },
    // 重置表单
    resetForm() {
      this.searchForm = {
        applicantName: '',
        targetName: '',
        originalDate: '',
        status: ''
      }
      this.currentPage = 1
      this.getChangeList()
    },
    // 处理分页大小变化
    handleSizeChange(size) {
      this.pageSize = size
      this.getChangeList()
    },
    // 处理当前页码变化
    handleCurrentChange(current) {
      this.currentPage = current
      this.getChangeList()
    },
    // 获取状态类型
    getStatusType(status) {
      switch (status) {
        case '0': return 'info'
        case '1': return 'success'
        case '2': return 'danger'
        default: return 'info'
      }
    },
    // 获取状态文本
    getStatusText(status) {
      switch (status) {
        case '0': return '待审批'
        case '1': return '已同意'
        case '2': return '已拒绝'
        default: return '未知'
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.scheduling-change-container {
  padding: 20px;

  .scheduling-change-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .scheduling-change-dashboard {
      .search-section {
        margin-bottom: 20px;
      }

      .change-list-section {
        margin-bottom: 20px;

        .pagination-container {
          display: flex;
          justify-content: flex-end;
          margin-top: 20px;
        }
      }
    }

    .change-details {
      padding: 10px 0;
    }

    .approve-change {
      padding: 10px 0;
    }
  }
}
</style>
