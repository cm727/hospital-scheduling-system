<template>
  <div class="work-container">
    <el-card shadow="never" class="work-card">
      <template slot="header">
        <div class="card-header">
          <span>工作管理</span>
          <el-button type="primary" size="small" @click="refreshWork">刷新工作安排</el-button>
        </div>
      </template>
      <div class="work-dashboard">
        <div class="dashboard-section">
          <h3 class="section-title">今日工作安排</h3>
          <div class="today-work">
            <el-empty v-if="todayWorkList.length === 0" description="今日暂无工作安排" />
            <div v-else class="work-list">
              <el-card v-for="work in todayWorkList" :key="work.schedulingId" class="work-item">
                <div class="work-item-header">
                  <span class="work-title">{{ work.doctorName }} - {{ work.sectionName }}</span>
                  <el-tag :type="getStatusType(work.status)">{{ getStatusText(work.status) }}</el-tag>
                </div>
                <div class="work-item-content">
                  <p><i class="el-icon-time"></i> 排班时间：{{ work.schedulingDate }} {{ work.schedulingTypeName }}</p>
                  <p><i class="el-icon-place"></i> 工作地点：{{ work.sectionName }}诊室</p>
                  <p><i class="el-icon-user"></i> 患者数量：{{ work.currentNumber }}/{{ work.maxNumber }}</p>
                </div>
              </el-card>
            </div>
          </div>
        </div>
        <div class="dashboard-section">
          <h3 class="section-title">本周工作概览</h3>
          <div class="week-overview">
            <el-calendar v-model="currentDate">
              <template slot="dateCell" slot-scope="{date, data}">
                <div class="calendar-cell">
                  <span class="date-text">{{ data.day }}</span>
                  <div class="work-indicators">
                    <span v-for="(item, index) in getDayWork(date)" :key="index" class="work-indicator" :class="getStatusClass(item.status)"></span>
                  </div>
                </div>
              </template>
            </el-calendar>
          </div>
        </div>
      </div>
      <div class="work-search">
        <el-form :inline="true" :model="searchForm" class="work-search-form">
          <el-form-item label="科室">
            <el-select id="search-sectionId" name="sectionId" v-model="searchForm.sectionId" placeholder="请选择科室" clearable>
              <el-option v-for="section in sectionList" :key="section.sectionId" :label="section.sectionName" :value="section.sectionId"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="医生">
            <el-select id="search-doctorId" name="doctorId" v-model="searchForm.doctorId" placeholder="请选择医生" clearable>
              <el-option v-for="doctor in doctorList" :key="doctor.doctorId" :label="doctor.doctorName" :value="doctor.doctorId"></el-option>
            </el-select>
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
          <el-form-item>
            <el-button type="primary" @click="searchWork">查询</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div class="work-table">
        <el-table :data="workList" stripe style="width: 100%">
          <el-table-column prop="schedulingDate" label="排班日期" width="120"></el-table-column>
          <el-table-column prop="sectionName" label="科室" width="120"></el-table-column>
          <el-table-column prop="doctorName" label="医生" width="120"></el-table-column>
          <el-table-column prop="schedulingTypeName" label="排班类型" width="150"></el-table-column>
          <el-table-column prop="maxNumber" label="可预约人数" width="100"></el-table-column>
          <el-table-column prop="currentNumber" label="已预约人数" width="100"></el-table-column>
          <el-table-column prop="status" label="状态" width="80">
            <template slot-scope="scope">
              <el-tag :type="getStatusType(scope.row.status)">{{ getStatusText(scope.row.status) }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="150" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="viewDetails(scope.row)">查看详情</el-button>
              <el-button type="success" size="small" @click="updateStatus(scope.row)">更新状态</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="work-pagination">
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

    <!-- 工作详情对话框 -->
    <el-dialog
      :title="'工作详情 - ' + (currentWork ? currentWork.doctorName : '')"
      :visible.sync="detailDialogVisible"
      width="600px"
    >
      <div v-if="currentWork" class="work-details">
        <el-descriptions :column="1" border>
          <el-descriptions-item label="科室">
            {{ currentWork.sectionName }}
          </el-descriptions-item>
          <el-descriptions-item label="医生">
            {{ currentWork.doctorName }}
          </el-descriptions-item>
          <el-descriptions-item label="排班日期">
            {{ currentWork.schedulingDate }}
          </el-descriptions-item>
          <el-descriptions-item label="排班类型">
            {{ currentWork.schedulingTypeName }}
          </el-descriptions-item>
          <el-descriptions-item label="可预约人数">
            {{ currentWork.maxNumber }}
          </el-descriptions-item>
          <el-descriptions-item label="已预约人数">
            {{ currentWork.currentNumber }}
          </el-descriptions-item>
          <el-descriptions-item label="状态">
            <el-tag :type="getStatusType(currentWork.status)">{{ getStatusText(currentWork.status) }}</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="创建时间">
            {{ currentWork.createTime }}
          </el-descriptions-item>
          <el-descriptions-item label="备注">
            {{ currentWork.remark || '无' }}
          </el-descriptions-item>
        </el-descriptions>
      </div>
      <div v-else>
        <el-empty description="暂无工作详情" />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailDialogVisible = false">关闭</el-button>
      </div>
    </el-dialog>

    <!-- 状态更新对话框 -->
    <el-dialog
      :title="'更新工作状态 - ' + (currentWork ? currentWork.doctorName : '')"
      :visible.sync="statusDialogVisible"
      width="400px"
    >
      <div v-if="currentWork" class="status-update">
        <el-form :model="statusForm" :rules="statusRules" ref="statusForm" label-width="80px">
          <el-form-item label="当前状态">
            <el-tag :type="getStatusType(currentWork.status)">{{ getStatusText(currentWork.status) }}</el-tag>
          </el-form-item>
          <el-form-item label="新状态" prop="status">
            <el-select id="status-form-status" name="status" v-model="statusForm.status" placeholder="请选择新状态">
              <el-option label="正常" value="0"></el-option>
              <el-option label="停用" value="1"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item label="备注" prop="remark">
            <el-input id="status-form-remark" name="remark" v-model="statusForm.remark" placeholder="请输入备注" type="textarea"></el-input>
          </el-form-item>
        </el-form>
      </div>
      <div v-else>
        <el-empty description="暂无工作信息" />
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="statusDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveStatus">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import dayjs from 'dayjs'

export default {
  name: 'Work',
  data() {
    return {
      searchForm: {
        sectionId: '',
        doctorId: '',
        schedulingDate: ''
      },
      workList: [],
      todayWorkList: [],
      weekWorkList: [],
      sectionList: [],
      doctorList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      currentDate: new Date(),
      detailDialogVisible: false,
      statusDialogVisible: false,
      currentWork: null,
      statusForm: {
        status: '',
        remark: ''
      },
      statusRules: {
        status: [
          { required: true, message: '请选择新状态', trigger: 'change' }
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
      this.getSectionList()
      this.getDoctorList()
      this.getWorkList()
      this.getTodayWork()
      this.getWeekWork()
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
    // 获取工作列表
    getWorkList() {
      this.$axios.get('/system/scheduling/list', { params: this.searchForm })
        .then(response => {
          if (response && response.data) {
            this.workList = response.data.rows || []
            this.total = response.data.total || 0
          } else {
            this.workList = []
            this.total = 0
          }
        })
        .catch(error => {
          this.workList = []
          this.total = 0
          this.$message.error('获取工作列表失败')
          console.error('获取工作列表失败:', error)
        })
    },
    // 获取今日工作安排
    getTodayWork() {
      const today = new Date().toISOString().split('T')[0]
      this.$axios.get('/system/scheduling/list', { params: { schedulingDate: today } })
        .then(response => {
          if (response && response.data) {
            this.todayWorkList = response.data.rows || []
          } else {
            this.todayWorkList = []
          }
        })
        .catch(error => {
          this.todayWorkList = []
          console.error('获取今日工作安排失败:', error)
        })
    },
    // 获取本周工作安排
    getWeekWork() {
      this.$axios.get('/system/scheduling/list')
        .then(response => {
          if (response && response.data) {
            this.weekWorkList = response.data.rows || []
          } else {
            this.weekWorkList = []
          }
        })
        .catch(error => {
          this.weekWorkList = []
          console.error('获取本周工作安排失败:', error)
        })
    },
    // 获取某天的工作安排
    getDayWork(date) {
      // 使用dayjs格式化日期
      const dateStr = dayjs(date).format('YYYY-MM-DD')
      return this.weekWorkList.filter(item => item.schedulingDate === dateStr)
    },
    // 获取状态类型
    getStatusType(status) {
      return status === '0' ? 'success' : 'danger'
    },
    // 获取状态文本
    getStatusText(status) {
      return status === '0' ? '正常' : '停用'
    },
    // 获取状态样式类
    getStatusClass(status) {
      return status === '0' ? 'status-normal' : 'status-disabled'
    },
    // 查看工作详情
    viewDetails(row) {
      this.currentWork = row
      this.detailDialogVisible = true
    },
    // 更新状态
    updateStatus(row) {
      this.currentWork = row
      this.statusForm = {
        status: row.status,
        remark: ''
      }
      this.statusDialogVisible = true
    },
    // 保存状态
    saveStatus() {
      this.$refs.statusForm.validate((valid) => {
        if (valid) {
          const statusData = {
            id: this.currentWork.id,
            status: this.statusForm.status,
            remark: this.statusForm.remark
          }
          this.$axios.put('/system/scheduling', statusData)
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                this.$message.success('状态更新成功')
                this.statusDialogVisible = false
                this.getWorkList()
                this.getTodayWork()
                this.getWeekWork()
              } else {
                this.$message.error(response.data.msg || '状态更新失败')
              }
            })
            .catch(error => {
              this.$message.error('操作失败')
              console.error('更新状态失败:', error)
            })
        }
      })
    },
    // 刷新工作安排
    refreshWork() {
      this.getWorkList()
      this.getTodayWork()
      this.getWeekWork()
      this.$message.success('工作安排已刷新')
    },
    // 搜索工作
    searchWork() {
      this.getWorkList()
    },
    // 重置表单
    resetForm() {
      this.searchForm = {
        sectionId: '',
        doctorId: '',
        schedulingDate: ''
      }
      this.getWorkList()
    },
    // 处理分页大小变化
    handleSizeChange(size) {
      this.pageSize = size
      this.getWorkList()
    },
    // 处理当前页码变化
    handleCurrentChange(current) {
      this.currentPage = current
      this.getWorkList()
    }
  }
}
</script>

<style lang="scss" scoped>
.work-container {
  padding: 20px;

  .work-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .work-dashboard {
      display: flex;
      gap: 20px;
      margin-bottom: 30px;

      .dashboard-section {
        flex: 1;

        .section-title {
          font-size: 18px;
          font-weight: 600;
          margin-bottom: 15px;
          color: #1e3c72;
          border-bottom: 2px solid #667eea;
          padding-bottom: 8px;
        }

        .today-work {
          min-height: 200px;

          .work-list {
            display: flex;
            flex-direction: column;
            gap: 15px;

            .work-item {
              .work-item-header {
                display: flex;
                justify-content: space-between;
                align-items: center;
                margin-bottom: 10px;

                .work-title {
                  font-weight: 600;
                  color: #1e3c72;
                }
              }

              .work-item-content {
                p {
                  margin: 5px 0;
                  display: flex;
                  align-items: center;
                  font-size: 14px;
                  color: #606266;

                  i {
                    margin-right: 8px;
                    color: #667eea;
                  }
                }
              }
            }
          }
        }

        .week-overview {
          .calendar-cell {
            position: relative;
            padding: 10px;

            .date-text {
              font-size: 16px;
              font-weight: 600;
              margin-bottom: 5px;
              display: block;
            }

            .work-indicators {
              display: flex;
              gap: 4px;
              margin-top: 5px;

              .work-indicator {
                width: 8px;
                height: 8px;
                border-radius: 50%;

                &.status-normal {
                  background-color: #67c23a;
                }

                &.status-disabled {
                  background-color: #f56c6c;
                }
              }
            }
          }
        }
      }
    }

    .work-search {
      margin-bottom: 20px;
    }

    .work-table {
      margin-bottom: 20px;
    }

    .work-pagination {
      display: flex;
      justify-content: flex-end;
    }

    .work-details {
      padding: 10px 0;
    }

    .status-update {
      padding: 10px 0;
    }
  }
}
</style>