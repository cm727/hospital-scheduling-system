<template>
  <div class="scheduling-wish-container">
    <el-card shadow="never" class="scheduling-wish-card">
      <template slot="header">
        <div class="card-header">
          <span>排班意愿管理</span>
          <el-button type="primary" size="small" @click="openAddDialog">提交排班意愿</el-button>
        </div>
      </template>
      <div class="scheduling-wish-dashboard">
        <div class="search-section">
          <el-form :inline="true" :model="searchForm" class="search-form">
            <el-form-item label="医生姓名">
              <el-input v-model="searchForm.doctorName" placeholder="请输入医生姓名" clearable></el-input>
            </el-form-item>
            <el-form-item label="科室">
              <el-select v-model="searchForm.sectionId" placeholder="请选择科室" clearable>
                <el-option v-for="section in sectionList" :key="section.sectionId" :label="section.sectionName" :value="section.sectionId"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="期望日期">
              <el-date-picker
                v-model="searchForm.wishDate"
                type="date"
                placeholder="选择日期"
                format="yyyy-MM-dd"
                value-format="yyyy-MM-dd"
                clearable
              ></el-date-picker>
            </el-form-item>
            <el-form-item label="状态">
              <el-select v-model="searchForm.status" placeholder="请选择状态" clearable>
                <el-option label="待处理" value="0"></el-option>
                <el-option label="已确认" value="1"></el-option>
                <el-option label="已拒绝" value="2"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchWish">查询</el-button>
              <el-button @click="resetForm">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
        <div class="wish-list-section">
          <el-table :data="wishList" stripe style="width: 100%">
            <el-table-column prop="doctorName" label="医生姓名" width="120"></el-table-column>
            <el-table-column prop="sectionName" label="科室" width="120"></el-table-column>
            <el-table-column prop="wishDate" label="期望日期" width="120"></el-table-column>
            <el-table-column prop="schedulingTypeName" label="期望排班类型" width="150"></el-table-column>
            <el-table-column prop="wishType" label="意愿类型" width="100">
              <template slot-scope="scope">
                <el-tag :type="scope.row.wishType === '0' ? 'success' : 'info'">
                  {{ scope.row.wishType === '0' ? '希望上班' : '希望休息' }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="status" label="状态" width="100">
              <template slot-scope="scope">
                <el-tag :type="getStatusType(scope.row.status)">
                  {{ getStatusText(scope.row.status) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="remark" label="备注" show-overflow-tooltip></el-table-column>
            <el-table-column prop="createTime" label="提交时间" width="180"></el-table-column>
            <el-table-column label="操作" width="180" fixed="right">
              <template slot-scope="scope">
                <el-button type="primary" size="small" @click="viewDetails(scope.row)">查看详情</el-button>
                <el-button type="success" size="small" @click="handleWish(scope.row)" v-if="scope.row.status === '0'">处理</el-button>
                <el-button type="danger" size="small" @click="deleteWish(scope.row)" v-if="scope.row.status === '0'">删除</el-button>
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

    <!-- 提交排班意愿对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="600px"
    >
      <el-form :model="formData" :rules="formRules" ref="formDataRef" label-width="120px">
        <el-form-item label="医生姓名" prop="doctorName">
          <el-select v-model="formData.doctorId" placeholder="请选择医生" @change="handleDoctorChange">
            <el-option v-for="doctor in doctorList" :key="doctor.doctorId" :label="doctor.doctorName" :value="doctor.doctorId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="科室" prop="sectionName">
          <el-input v-model="formData.sectionName" placeholder="科室名称" disabled></el-input>
        </el-form-item>
        <el-form-item label="期望日期" prop="wishDate">
          <el-date-picker
            v-model="formData.wishDate"
            type="date"
            placeholder="选择日期"
            format="yyyy-MM-dd"
            value-format="yyyy-MM-dd"
            style="width: 100%"
          ></el-date-picker>
        </el-form-item>
        <el-form-item label="期望排班类型" prop="schedulingTypeId">
          <el-select v-model="formData.schedulingTypeId" placeholder="请选择排班类型" @change="handleSchedulingTypeChange">
            <el-option v-for="type in schedulingTypeList" :key="type.id" :label="type.typeName" :value="type.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="意愿类型" prop="wishType">
          <el-radio-group v-model="formData.wishType">
            <el-radio label="0">希望上班</el-radio>
            <el-radio label="1">希望休息</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="formData.remark" placeholder="请输入备注信息" type="textarea" :rows="3"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveWish">保存</el-button>
      </div>
    </el-dialog>

    <!-- 排班意愿详情对话框 -->
    <el-dialog
      :title="'排班意愿详情'"
      :visible.sync="detailDialogVisible"
      width="600px"
    >
      <div v-if="currentWish" class="wish-details">
        <el-descriptions :column="1" border>
          <el-descriptions-item label="医生姓名">
            {{ currentWish.doctorName }}
          </el-descriptions-item>
          <el-descriptions-item label="科室">
            {{ currentWish.sectionName }}
          </el-descriptions-item>
          <el-descriptions-item label="期望日期">
            {{ currentWish.wishDate }}
          </el-descriptions-item>
          <el-descriptions-item label="期望排班类型">
            {{ currentWish.schedulingTypeName }}
          </el-descriptions-item>
          <el-descriptions-item label="意愿类型">
            <el-tag :type="currentWish.wishType === '0' ? 'success' : 'info'">
              {{ currentWish.wishType === '0' ? '希望上班' : '希望休息' }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag :type="getStatusType(currentWish.status)">
              {{ getStatusText(currentWish.status) }}
            </el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="备注">
            {{ currentWish.remark || '无' }}
          </el-descriptions-item>
          <el-descriptions-item label="提交时间">
            {{ currentWish.createTime }}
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

    <!-- 处理排班意愿对话框 -->
    <el-dialog
      :title="'处理排班意愿 - ' + (currentWish ? currentWish.doctorName : '')"
      :visible.sync="handleDialogVisible"
      width="600px"
    >
      <div v-if="currentWish" class="handle-wish">
        <el-form :model="handleForm" :rules="handleRules" ref="handleFormRef" label-width="120px">
          <el-form-item label="当前状态">
            <el-tag :type="getStatusType(currentWish.status)">
              {{ getStatusText(currentWish.status) }}
            </el-tag>
          </el-form-item>
          <el-form-item label="处理结果" prop="status">
            <el-radio-group v-model="handleForm.status">
              <el-radio label="1">确认</el-radio>
              <el-radio label="2">拒绝</el-radio>
            </el-radio-group>
          </el-form-item>
          <el-form-item label="处理备注" prop="remark">
            <el-input v-model="handleForm.remark" placeholder="请输入处理备注" type="textarea" :rows="3"></el-input>
          </el-form-item>
        </el-form>
      </div>
      <div v-else>
        <el-empty description="暂无信息" />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="handleDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveHandleResult">保存处理结果</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import dayjs from 'dayjs'

export default {
  name: 'SchedulingWish',
  data() {
    return {
      searchForm: {
        doctorName: '',
        sectionId: '',
        wishDate: '',
        status: ''
      },
      wishList: [],
      doctorList: [],
      sectionList: [],
      schedulingTypeList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      detailDialogVisible: false,
      handleDialogVisible: false,
      dialogTitle: '提交排班意愿',
      formData: {
        id: null,
        doctorId: null,
        doctorName: '',
        sectionId: null,
        sectionName: '',
        wishDate: '',
        schedulingTypeId: null,
        schedulingTypeName: '',
        wishType: '0',
        remark: ''
      },
      handleForm: {
        status: '1',
        remark: ''
      },
      currentWish: null,
      formRules: {
        doctorId: [
          { required: true, message: '请选择医生', trigger: 'change' }
        ],
        wishDate: [
          { required: true, message: '请选择期望日期', trigger: 'change' }
        ],
        schedulingTypeId: [
          { required: true, message: '请选择排班类型', trigger: 'change' }
        ],
        wishType: [
          { required: true, message: '请选择意愿类型', trigger: 'change' }
        ]
      },
      handleRules: {
        status: [
          { required: true, message: '请选择处理结果', trigger: 'change' }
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
      this.getSectionList()
      this.getSchedulingTypeList()
      this.getWishList()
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
    // 获取科室列表
    getSectionList() {
      this.$axios.get('/system/section/list')
        .then(response => {
          if (response && response.data) {
            this.sectionList = response.data.rows || []
          } else {
            this.sectionList = []
          }
        })
        .catch(error => {
          this.sectionList = []
          console.error('获取科室列表失败:', error)
        })
    },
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
    // 获取排班意愿列表
    getWishList() {
      const params = {
        ...this.searchForm
      }
      this.$axios.get('/system/schedulingWish/list', { params })
        .then(response => {
          if (response && response.data) {
            this.wishList = response.data.rows || []
            this.total = response.data.total || 0
          } else {
            this.wishList = []
            this.total = 0
          }
        })
        .catch(error => {
          this.wishList = []
          this.total = 0
          console.error('获取排班意愿列表失败:', error)
        })
    },
    // 处理医生选择变化
    handleDoctorChange(doctorId) {
      const doctor = this.doctorList.find(item => item.doctorId === doctorId)
      if (doctor) {
        this.formData.doctorName = doctor.doctorName
        this.formData.sectionId = doctor.sectionId
        const section = this.sectionList.find(item => item.sectionId === doctor.sectionId)
        this.formData.sectionName = section ? section.sectionName : ''
      } else {
        this.formData.doctorName = ''
        this.formData.sectionId = null
        this.formData.sectionName = ''
      }
    },
    // 处理排班类型选择变化
    handleSchedulingTypeChange(schedulingTypeId) {
      const type = this.schedulingTypeList.find(item => item.id === schedulingTypeId)
      this.formData.schedulingTypeName = type ? type.typeName : ''
    },
    // 打开添加对话框
    openAddDialog() {
      this.dialogTitle = '提交排班意愿'
      this.formData = {
        id: null,
        doctorId: null,
        doctorName: '',
        sectionId: null,
        sectionName: '',
        wishDate: '',
        schedulingTypeId: null,
        schedulingTypeName: '',
        wishType: '0',
        remark: ''
      }
      this.dialogVisible = true
    },
    // 保存排班意愿
    saveWish() {
      this.$refs.formDataRef.validate((valid) => {
        if (valid) {
          const wishData = {
            ...this.formData,
            createBy: this.$cookies.get('username') || 'system',
            createTime: new Date()
          }
          this.$axios.post('/system/schedulingWish', wishData)
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                this.$message.success('提交成功')
                this.dialogVisible = false
                this.getWishList()
              } else {
                this.$message.error('提交失败')
              }
            })
            .catch(error => {
              this.$message.error('提交失败')
              console.error('提交排班意愿失败:', error)
            })
        }
      })
    },
    // 查看详情
    viewDetails(row) {
      this.currentWish = row
      this.detailDialogVisible = true
    },
    // 处理排班意愿
    handleWish(row) {
      this.currentWish = row
      this.handleForm = {
        status: '1',
        remark: ''
      }
      this.handleDialogVisible = true
    },
    // 保存处理结果
    saveHandleResult() {
      this.$refs.handleFormRef.validate((valid) => {
        if (valid && this.currentWish) {
          this.$axios.put(`/system/schedulingWish/handle/${this.currentWish.id}`, {
            status: this.handleForm.status,
            remark: this.handleForm.remark
          })
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                this.$message.success('处理成功')
                this.handleDialogVisible = false
                this.getWishList()
              } else {
                this.$message.error('处理失败')
              }
            })
            .catch(error => {
              this.$message.error('处理失败')
              console.error('处理排班意愿失败:', error)
            })
        }
      })
    },
    // 删除排班意愿
    deleteWish(row) {
      this.$confirm('确定要删除这条排班意愿吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
      .then(() => {
        this.$axios.delete(`/system/schedulingWish/delete/${row.id}`)
          .then(response => {
            if (response && response.data && response.data.code === 200) {
              this.$message.success('删除成功')
              this.getWishList()
            } else {
              this.$message.error('删除失败')
            }
          })
          .catch(error => {
            this.$message.error('删除失败')
            console.error('删除排班意愿失败:', error)
          })
      })
      .catch(() => {
        this.$message.info('已取消删除')
      })
    },
    // 搜索排班意愿
    searchWish() {
      this.currentPage = 1
      this.getWishList()
    },
    // 重置表单
    resetForm() {
      this.searchForm = {
        doctorName: '',
        sectionId: '',
        wishDate: '',
        status: ''
      }
      this.currentPage = 1
      this.getWishList()
    },
    // 处理分页大小变化
    handleSizeChange(size) {
      this.pageSize = size
      this.getWishList()
    },
    // 处理当前页码变化
    handleCurrentChange(current) {
      this.currentPage = current
      this.getWishList()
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
        case '0': return '待处理'
        case '1': return '已确认'
        case '2': return '已拒绝'
        default: return '未知'
      }
    }
  }
}
</script>

<style lang="scss" scoped>
.scheduling-wish-container {
  padding: 20px;

  .scheduling-wish-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .scheduling-wish-dashboard {
      .search-section {
        margin-bottom: 20px;
      }

      .wish-list-section {
        margin-bottom: 20px;

        .pagination-container {
          display: flex;
          justify-content: flex-end;
          margin-top: 20px;
        }
      }
    }

    .wish-details {
      padding: 10px 0;
    }

    .handle-wish {
      padding: 10px 0;
    }
  }
}
</style>
