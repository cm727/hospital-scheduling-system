<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">全院排班监管</div>
      <div class="filter-bar">
        <div class="filter-item">
          <label class="filter-label">科室：</label>
          <select v-model="filters.departmentId" class="filter-select" @change="loadSchedule">
            <option value="">全部科室</option>
            <option value="1">内科</option>
            <option value="2">外科</option>
            <option value="3">儿科</option>
            <option value="4">妇产科</option>
            <option value="5">眼科</option>
          </select>
        </div>
        <div class="filter-item">
          <label class="filter-label">日期：</label>
          <input type="date" v-model="filters.date" class="filter-input" @change="loadSchedule" />
        </div>
        <div class="filter-item">
          <label class="filter-label">班次：</label>
          <select v-model="filters.shiftType" class="filter-select" @change="loadSchedule">
            <option value="">全部班次</option>
            <option value="morning">早班</option>
            <option value="afternoon">中班</option>
            <option value="evening">晚班</option>
            <option value="night">夜班</option>
          </select>
        </div>
        <div class="filter-item">
          <button class="intelligent-btn" @click="showIntelligentSchedulingDialog">智能排班</button>
        </div>
      </div>
    </div>
    
    <!-- 排班监管 -->
    <div class="section">
      <div class="section-title">排班情况</div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="scheduleList.length === 0" class="empty">
        <div class="empty-icon">📋</div>
        <div class="empty-text">暂无排班数据</div>
      </div>
      <div v-else class="schedule-list">
        <div 
          v-for="item in scheduleList" 
          :key="item.id"
          class="schedule-item"
        >
          <div class="schedule-header">
            <div class="schedule-department">{{ item.departmentName }}</div>
            <div class="schedule-date">{{ item.date }}</div>
          </div>
          <div class="schedule-body">
            <div class="shift-info">
              <div class="shift-type">{{ getShiftTypeLabel(item.shiftType) }}</div>
              <div class="shift-doctors">
                <div v-for="(doctor, index) in item.doctors" :key="index" class="doctor-tag">
                  {{ doctor.name }}
                </div>
              </div>
              <div class="shift-status" :class="getStatusClass(item.status)">{{ item.status }}</div>
            </div>
          </div>
          <div class="schedule-footer">
            <button class="detail-btn" @click="viewDetail(item.id)">查看详情</button>
            <button class="adjust-btn" @click="adjustSchedule(item.id)">调整排班</button>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 科室协调 -->
    <div class="section">
      <div class="section-title">科室协调</div>
      <div class="coordination-section">
        <div class="coordination-item">
          <div class="coordination-title">人员不足科室</div>
          <div class="coordination-list">
            <div class="coordination-tag">内科 (缺2人)</div>
            <div class="coordination-tag">外科 (缺1人)</div>
          </div>
        </div>
        <div class="coordination-item">
          <div class="coordination-title">人员冗余科室</div>
          <div class="coordination-list">
            <div class="coordination-tag">儿科 (多1人)</div>
            <div class="coordination-tag">眼科 (多2人)</div>
          </div>
        </div>
        <button class="coordinate-btn" @click="coordinateStaff">协调人员</button>
      </div>
    </div>
    
    <!-- 智能排班对话框 -->
    <div v-if="intelligentSchedulingVisible" class="dialog-overlay" @click="intelligentSchedulingVisible = false">
      <div class="dialog-content" @click.stop>
        <div class="dialog-header">
          <h3>智能排班</h3>
          <button class="close-btn" @click="intelligentSchedulingVisible = false">&times;</button>
        </div>
        <div class="dialog-body">
          <div class="form-item">
            <label class="form-label">开始日期：</label>
            <input type="date" v-model="intelligentSchedulingForm.startDate" class="form-input" />
          </div>
          <div class="form-item">
            <label class="form-label">结束日期：</label>
            <input type="date" v-model="intelligentSchedulingForm.endDate" class="form-input" />
          </div>
          <div class="form-item">
            <label class="form-label">科室：</label>
            <input type="text" v-model="intelligentSchedulingForm.department" class="form-input" placeholder="请输入科室ID，留空表示所有科室" />
          </div>
          <div class="form-item">
            <label class="form-label">医生ID：</label>
            <input type="text" v-model="intelligentSchedulingForm.doctorId" class="form-input" placeholder="请输入医生ID，留空表示所有医生" />
          </div>
        </div>
        <div class="dialog-footer">
          <button class="cancel-btn" @click="intelligentSchedulingVisible = false">取消</button>
          <button class="confirm-btn" @click="executeIntelligentScheduling" :disabled="executingIntelligentScheduling">
            {{ executingIntelligentScheduling ? '执行中...' : '执行智能排班' }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { schedulingApi } from '../../../api/api'

export default {
  name: 'HospitalSchedulePage',
  data() {
    return {
      loading: false,
      filters: {
        departmentId: '',
        date: new Date().toISOString().split('T')[0],
        shiftType: ''
      },
      scheduleList: [],
      // 智能排班相关
      intelligentSchedulingVisible: false,
      executingIntelligentScheduling: false,
      intelligentSchedulingForm: {
        startDate: new Date().toISOString().split('T')[0],
        endDate: new Date().toISOString().split('T')[0],
        department: '',
        doctorId: ''
      }
    }
  },
  mounted() {
    this.loadSchedule()
  },
  methods: {
    loadSchedule() {
      this.loading = true
      uni.showLoading({
        title: '加载中...'
      })
      
      // 调用真实API获取排班数据
      schedulingApi.getSchedulingList({
        deptId: this.filters.departmentId,
        schedulingDate: this.filters.date,
        shiftType: this.filters.shiftType
      }).then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          // 转换数据结构以匹配前端显示需求
          this.scheduleList = res.rows.map(item => ({
            id: item.schedulingId,
            departmentId: item.deptId,
            departmentName: item.deptName,
            date: item.schedulingDate,
            shiftType: item.shiftType,
            doctors: item.doctors ? JSON.parse(item.doctors) : [],
            status: item.status === '0' ? '已确认' : '待确认'
          }))
        } else {
          uni.showToast({
            title: '获取排班数据失败',
            icon: 'none'
          })
        }
        this.loading = false
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误',
          icon: 'none'
        })
        this.loading = false
      })
    },
    
    viewDetail(id) {
      // 查看排班详情
      uni.showToast({ title: '查看详情功能开发中', icon: 'none' })
    },
    
    adjustSchedule(id) {
      // 调整排班
      uni.showToast({ title: '调整排班功能开发中', icon: 'none' })
    },
    
    coordinateStaff() {
      // 协调人员
      uni.showToast({ title: '人员协调功能开发中', icon: 'none' })
    },
    
    getShiftTypeLabel(type) {
      const typeMap = {
        morning: '早班',
        afternoon: '中班',
        evening: '晚班',
        night: '夜班'
      }
      return typeMap[type] || type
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
    
    // 显示智能排班对话框
    showIntelligentSchedulingDialog() {
      this.intelligentSchedulingForm = {
        startDate: new Date().toISOString().split('T')[0],
        endDate: new Date().toISOString().split('T')[0],
        department: '',
        doctorId: ''
      }
      this.intelligentSchedulingVisible = true
    },
    
    // 执行智能排班
    executeIntelligentScheduling() {
      const formData = this.intelligentSchedulingForm
      
      // 验证日期
      if (!formData.startDate || !formData.endDate) {
        uni.showToast({ title: '请选择开始和结束日期', icon: 'none' })
        return
      }
      
      // 验证日期范围
      const startDate = new Date(formData.startDate)
      const endDate = new Date(formData.endDate)
      if (startDate > endDate) {
        uni.showToast({ title: '开始日期不能晚于结束日期', icon: 'none' })
        return
      }
      
      this.executingIntelligentScheduling = true
      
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
      
      // 调用后端API
      // 这里应该使用实际的智能排班API，暂时使用模拟调用
      setTimeout(() => {
        this.executingIntelligentScheduling = false
        uni.showToast({ title: '智能排班执行成功', icon: 'success' })
        this.intelligentSchedulingVisible = false
        // 刷新排班列表
        this.loadSchedule()
      }, 2000)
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
  margin-bottom: 16px;
  color: #333;
}

.filter-bar {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 16px;
}

.filter-item {
  display: flex;
  align-items: center;
  gap: 8px;
}

.filter-label {
  font-size: 14px;
  color: #666;
  white-space: nowrap;
}

.filter-select {
  padding: 8px 12px;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  font-size: 14px;
  color: #333;
}

.filter-input {
  padding: 8px 12px;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  font-size: 14px;
  color: #333;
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

.schedule-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.schedule-item {
  padding: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  background-color: #FAFAFA;
}

.schedule-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px solid #f0f0f0;
}

.schedule-department {
  font-size: 15px;
  font-weight: 500;
  color: #333;
}

.schedule-date {
  font-size: 14px;
  color: #666;
}

.schedule-body {
  margin-bottom: 12px;
}

.shift-info {
  display: flex;
  align-items: center;
  gap: 16px;
  padding: 12px;
  background-color: white;
  border-radius: 6px;
}

.shift-type {
  font-size: 14px;
  font-weight: 500;
  color: #333;
  min-width: 60px;
}

.shift-doctors {
  flex: 1;
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.doctor-tag {
  padding: 4px 12px;
  background-color: #E3F2FD;
  color: #2196F3;
  border-radius: 12px;
  font-size: 12px;
}

.shift-status {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.shift-status.status-confirmed {
  background-color: #E8F5E9;
  color: #4CAF50;
}

.shift-status.status-pending {
  background-color: #FFF3E0;
  color: #FF9800;
}

.shift-status.status-rejected {
  background-color: #FFEBEE;
  color: #F44336;
}

.schedule-footer {
  display: flex;
  gap: 10px;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.detail-btn {
  flex: 1;
  background-color: #2196F3;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.detail-btn:hover {
  background-color: #1976D2;
}

.adjust-btn {
  flex: 1;
  background-color: #FF9800;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.adjust-btn:hover {
  background-color: #F57C00;
}

.coordination-section {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.coordination-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.coordination-title {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.coordination-list {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
}

.coordination-tag {
  padding: 6px 12px;
  background-color: #FFF3E0;
  color: #FF9800;
  border-radius: 16px;
  font-size: 13px;
}

.coordinate-btn {
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 12px;
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
  margin-top: 8px;
}

.coordinate-btn:hover {
  background-color: #45a049;
}

/* 智能排班按钮 */
.intelligent-btn {
  background-color: #9c27b0;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px 16px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.intelligent-btn:hover {
  background-color: #7b1fa2;
}

/* 智能排班对话框 */
.dialog-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000;
}

.dialog-content {
  background-color: white;
  border-radius: 10px;
  width: 90%;
  max-width: 500px;
  max-height: 80vh;
  overflow-y: auto;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.dialog-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
}

.dialog-header h3 {
  margin: 0;
  font-size: 16px;
  font-weight: 600;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
  padding: 0;
  width: 24px;
  height: 24px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.dialog-body {
  padding: 20px;
}

.form-item {
  margin-bottom: 16px;
  display: flex;
  align-items: center;
  gap: 12px;
}

.form-label {
  font-size: 14px;
  color: #666;
  min-width: 80px;
  white-space: nowrap;
}

.form-input {
  flex: 1;
  padding: 8px 12px;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  font-size: 14px;
  color: #333;
}

.dialog-footer {
  display: flex;
  gap: 12px;
  padding: 16px 20px;
  border-top: 1px solid #f0f0f0;
}

.cancel-btn {
  flex: 1;
  background-color: #f5f5f5;
  color: #333;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  padding: 10px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.cancel-btn:hover {
  background-color: #e0e0e0;
}

.confirm-btn {
  flex: 1;
  background-color: #9c27b0;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 10px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.confirm-btn:hover:not(:disabled) {
  background-color: #7b1fa2;
}

.confirm-btn:disabled {
  background-color: #bdbdbd;
  cursor: not-allowed;
}
</style>