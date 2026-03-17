<template>
  <div class="page-container">
    <!-- 排班状态筛选 -->
    <div class="section">
      <div class="section-title">排班状态</div>
      <div class="status-tabs">
        <div 
          v-for="status in statusList" 
          :key="status.value"
          class="status-tab"
          :class="{ active: currentStatus === status.value }"
          @click="selectStatus(status.value)"
        >
          {{ status.label }}
        </div>
      </div>
    </div>
    
    <!-- 排班记录 -->
    <div class="section">
      <div class="section-title">排班记录</div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="filteredSchedulingList.length === 0" class="empty">
        <div class="empty-icon">📅</div>
        <div class="empty-text">暂无排班记录</div>
      </div>
      <div v-else class="scheduling-list">
        <div 
          v-for="item in filteredSchedulingList" 
          :key="item.id"
          class="scheduling-item"
        >
          <div class="scheduling-header">
            <div class="scheduling-date">{{ item.date }}</div>
            <div class="scheduling-status" :class="getStatusClass(item.status)">{{ item.status }}</div>
          </div>
          <div class="scheduling-body">
            <div class="scheduling-shift">班次：{{ item.shiftType }}</div>
            <div class="scheduling-department">科室：{{ getDepartmentName(item.departmentId || 1) }}</div>
          </div>
          <div class="scheduling-footer">
            <div class="scheduling-doctor">医生：{{ item.doctorName || '张医生' }}</div>
            <button 
              v-if="item.status === '待确认'" 
              class="btn-secondary small"
              @click="confirmScheduling(item)"
            >
              确认排班
            </button>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 排班统计 -->
    <div class="section">
      <div class="section-title">
        <span>排班统计</span>
        <button class="export-btn" @click="exportSchedule">导出排班表</button>
      </div>
      <div class="statistics-container">
        <div class="statistic-item">
          <div class="statistic-value">{{ totalScheduling }}</div>
          <div class="statistic-label">总排班数</div>
        </div>
        <div class="statistic-item">
          <div class="statistic-value">{{ confirmedScheduling }}</div>
          <div class="statistic-label">已确认</div>
        </div>
        <div class="statistic-item">
          <div class="statistic-value">{{ pendingScheduling }}</div>
          <div class="statistic-label">待确认</div>
        </div>
        <div class="statistic-item">
          <div class="statistic-value">{{ nightShiftCount }}</div>
          <div class="statistic-label">夜班数</div>
        </div>
      </div>
      
      <!-- 排班统计分析 -->
      <div class="statistics-analysis">
        <div class="analysis-title">排班分析</div>
        <div class="analysis-content">
          <div class="analysis-item">
            <div class="analysis-label">班次分布</div>
            <div class="analysis-chart">
              <div class="chart-bar">
                <div class="bar-item">
                  <div class="bar-label">上午</div>
                  <div class="bar-container">
                    <div class="bar" style="width: 40%"></div>
                  </div>
                  <div class="bar-value">40%</div>
                </div>
                <div class="bar-item">
                  <div class="bar-label">下午</div>
                  <div class="bar-container">
                    <div class="bar" style="width: 35%"></div>
                  </div>
                  <div class="bar-value">35%</div>
                </div>
                <div class="bar-item">
                  <div class="bar-label">晚上</div>
                  <div class="bar-container">
                    <div class="bar" style="width: 25%"></div>
                  </div>
                  <div class="bar-value">25%</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 快速操作 -->
    <div class="quick-actions">
      <button class="btn-primary" @click="submitShiftRequest">提交调班申请</button>
      <button class="btn-secondary" @click="feedbackScheduleIssue">反馈排班问题</button>
    </div>
    
    <!-- 查看科室排班 -->
    <div class="section">
      <div class="section-title">科室排班</div>
      <div class="department-schedule">
        <div class="schedule-item">
          <div class="schedule-date">2024-01-30</div>
          <div class="schedule-details">
            <div class="shift-info">
              <span class="shift-type">上午</span>
              <span class="shift-doctors">张医生、李医生</span>
            </div>
            <div class="shift-info">
              <span class="shift-type">下午</span>
              <span class="shift-doctors">王医生、赵医生</span>
            </div>
            <div class="shift-info">
              <span class="shift-type">晚上</span>
              <span class="shift-doctors">钱医生、孙医生</span>
            </div>
          </div>
        </div>
        <div class="schedule-item">
          <div class="schedule-date">2024-01-31</div>
          <div class="schedule-details">
            <div class="shift-info">
              <span class="shift-type">上午</span>
              <span class="shift-doctors">李医生、王医生</span>
            </div>
            <div class="shift-info">
              <span class="shift-type">下午</span>
              <span class="shift-doctors">赵医生、钱医生</span>
            </div>
            <div class="shift-info">
              <span class="shift-type">晚上</span>
              <span class="shift-doctors">孙医生、张医生</span>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { schedulingApi } from '../../api/api'

export default {
  name: 'SchedulingRecordPage',
  data() {
    return {
      loading: false,
      currentStatus: 'all',
      statusList: [
        { label: '全部', value: 'all' },
        { label: '已确认', value: '已确认' },
        { label: '待确认', value: '待确认' },
        { label: '已拒绝', value: '已拒绝' }
      ],
      schedulingList: [],
      hospitalList: []
    }
  },
  computed: {
    
    filteredSchedulingList() {
      if (this.currentStatus === 'all') {
        return this.schedulingList
      }
      return this.schedulingList.filter(item => item.status === this.currentStatus)
    },
    
    totalScheduling() {
      return this.schedulingList.length
    },
    
    confirmedScheduling() {
      return this.schedulingList.filter(item => item.status === '已确认').length
    },
    
    pendingScheduling() {
      return this.schedulingList.filter(item => item.status === '待确认').length
    },
    
    nightShiftCount() {
      return this.schedulingList.filter(item => item.shiftType === '晚上' || item.shiftType === '夜班').length
    }
  },
  mounted() {
    this.loadSchedulingList()
  },
  methods: {
    
    loadSchedulingList() {
      this.loading = true
      console.log('开始加载排班记录...')
      
      // 直接使用模拟数据
      this.useMockData()
      this.loading = false
    },
    
    useMockData() {
      const mockData = [
        {
          id: 1,
          date: '2024-01-30',
          shiftType: '上午',
          status: '已确认',
          departmentId: 1,
          doctorName: '张医生'
        },
        {
          id: 2,
          date: '2024-01-31',
          shiftType: '下午',
          status: '已确认',
          departmentId: 1,
          doctorName: '张医生'
        },
        {
          id: 3,
          date: '2024-02-01',
          shiftType: '晚上',
          status: '已确认',
          departmentId: 1,
          doctorName: '张医生'
        },
        {
          id: 4,
          date: '2024-02-02',
          shiftType: '上午',
          status: '待确认',
          departmentId: 1,
          doctorName: '张医生'
        },
        {
          id: 5,
          date: '2024-02-03',
          shiftType: '下午',
          status: '待确认',
          departmentId: 1,
          doctorName: '张医生'
        }
      ]
      this.schedulingList = mockData
      console.log('使用模拟数据')
    },
    
    selectStatus(status) {
      this.currentStatus = status
    },
    
    getStatusClass(status) {
      switch (status) {
        case '已确认':
          return 'status-confirmed'
        case '待确认':
          return 'status-pending'
        case '已拒绝':
          return 'status-rejected'
        default:
          return ''
      }
    },
    
    getDepartmentName(departmentId) {
      const department = this.hospitalList.find(item => item.deptId === departmentId)
      return department ? department.deptName : '内科'
    },
    
    confirmScheduling(item) {
      // 模拟确认排班
      uni.showToast({
        title: '确认排班成功',
        icon: 'success'
      })
      // 更新状态
      const updatedList = this.schedulingList.map(schedule => {
        if (schedule.id === item.id) {
          return { ...schedule, status: '已确认' }
        }
        return schedule
      })
      this.schedulingList = updatedList
    },
    
    submitShiftRequest() {
      // 提交调班申请
      uni.navigateTo({
        url: '/pages/shiftRequest/shiftRequest'
      })
    },
    
    feedbackScheduleIssue() {
      // 反馈排班问题
      uni.navigateTo({
        url: '/pages/scheduleFeedback/scheduleFeedback'
      })
    },
    
    exportSchedule() {
      // 导出排班表
      uni.showLoading({ title: '导出中...' })
      setTimeout(() => {
        uni.hideLoading()
        uni.showToast({ title: '导出成功', icon: 'success' })
      }, 1000)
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
  margin-bottom: 12px;
  color: #333;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.export-btn {
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 12px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.export-btn:hover {
  background-color: #45a049;
}

.status-tabs {
  display: flex;
  overflow-x: auto;
  gap: 12px;
  padding-bottom: 8px;
}

.status-tab {
  padding: 8px 16px;
  background-color: #f5f5f5;
  border-radius: 20px;
  font-size: 14px;
  color: #666;
  white-space: nowrap;
  cursor: pointer;
  transition: all 0.3s;
}

.status-tab.active {
  background-color: #1976D2;
  color: white;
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

.scheduling-list {
  display: flex;
  flex-direction: column;
}

.scheduling-item {
  padding: 16px;
  border: 1px solid #f0f0f0;
  border-radius: 8px;
  margin-bottom: 12px;
  background-color: #FAFAFA;
}

.scheduling-item:last-child {
  margin-bottom: 0;
}

.scheduling-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.scheduling-date {
  font-size: 15px;
  font-weight: 500;
  color: #333;
}

.scheduling-status {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.scheduling-status.status-confirmed {
  background-color: #E8F5E9;
  color: #4CAF50;
}

.scheduling-status.status-pending {
  background-color: #FFF3E0;
  color: #FF9800;
}

.scheduling-status.status-rejected {
  background-color: #FFEBEE;
  color: #F44336;
}

.scheduling-body {
  margin-bottom: 12px;
}

.scheduling-shift {
  font-size: 14px;
  color: #666;
  margin-bottom: 4px;
}

.scheduling-department {
  font-size: 14px;
  color: #666;
}

.scheduling-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.scheduling-doctor {
  font-size: 13px;
  color: #999;
}

.btn-secondary.small {
  padding: 6px 12px;
  font-size: 12px;
}

.statistics-container {
  display: flex;
  justify-content: space-around;
  align-items: center;
  padding: 16px 0;
}

.statistic-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.statistic-value {
  font-size: 20px;
  font-weight: bold;
  color: #1976D2;
  margin-bottom: 4px;
}

.statistic-label {
  font-size: 12px;
  color: #666;
}

.quick-actions {
  display: flex;
  gap: 12px;
  padding: 16px;
  background-color: white;
  margin-top: 10px;
}

.quick-actions button {
  flex: 1;
  padding: 12px;
  border-radius: 8px;
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.quick-actions .btn-primary {
  background-color: #1976D2;
  color: white;
  border: none;
}

.quick-actions .btn-secondary {
  background-color: #f5f5f5;
  color: #333;
  border: 1px solid #e0e0e0;
}

.quick-actions .btn-primary:hover {
  background-color: #1565C0;
}

.quick-actions .btn-secondary:hover {
  background-color: #e0e0e0;
}

/* 滚动条样式 */
.status-tabs::-webkit-scrollbar {
  height: 4px;
}

.status-tabs::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 2px;
}

.status-tabs::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 2px;
}

.status-tabs::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}

/* 科室排班样式 */
.department-schedule {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.schedule-item {
  padding: 16px;
  border: 1px solid #f0f0f0;
  border-radius: 8px;
  background-color: #FAFAFA;
}

.schedule-date {
  font-size: 15px;
  font-weight: 500;
  color: #333;
  margin-bottom: 12px;
}

.schedule-details {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.shift-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 8px 12px;
  background-color: white;
  border-radius: 6px;
  border-left: 3px solid #1976D2;
}

.shift-type {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.shift-doctors {
  font-size: 13px;
  color: #666;
}

/* 统计分析样式 */
.statistics-analysis {
  margin-top: 20px;
  padding-top: 16px;
  border-top: 1px solid #f0f0f0;
}

.analysis-title {
  font-size: 14px;
  font-weight: 500;
  color: #333;
  margin-bottom: 12px;
}

.analysis-content {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.analysis-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.analysis-label {
  font-size: 13px;
  color: #666;
}

.analysis-chart {
  background-color: #fafafa;
  padding: 16px;
  border-radius: 8px;
}

.chart-bar {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.bar-item {
  display: flex;
  align-items: center;
  gap: 12px;
}

.bar-label {
  width: 40px;
  font-size: 13px;
  color: #333;
  flex-shrink: 0;
}

.bar-container {
  flex: 1;
  height: 20px;
  background-color: #e0e0e0;
  border-radius: 10px;
  overflow: hidden;
}

.bar {
  height: 100%;
  background-color: #1976D2;
  border-radius: 10px;
  transition: width 0.3s ease;
}

.bar-value {
  width: 50px;
  font-size: 13px;
  color: #666;
  text-align: right;
  flex-shrink: 0;
}
</style>