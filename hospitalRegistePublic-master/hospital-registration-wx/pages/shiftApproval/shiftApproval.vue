<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">审核调班申请</div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="shiftRequests.length === 0" class="empty">
        <div class="empty-icon">📋</div>
        <div class="empty-text">暂无调班申请</div>
      </div>
      <div v-else class="shift-requests">
        <div 
          v-for="request in shiftRequests" 
          :key="request.id"
          class="request-item"
        >
          <div class="request-header">
            <div class="request-user">{{ request.userName }}</div>
            <div class="request-status" :class="getStatusClass(request.status)">{{ request.status }}</div>
          </div>
          <div class="request-body">
            <div class="request-info">
              <div class="info-label">当前班次：</div>
              <div class="info-value">{{ request.currentShift }}</div>
            </div>
            <div class="request-info">
              <div class="info-label">调至班次：</div>
              <div class="info-value">{{ request.targetShift }}</div>
            </div>
            <div class="request-info">
              <div class="info-label">调班原因：</div>
              <div class="info-value">{{ request.reason }}</div>
            </div>
            <div class="request-info">
              <div class="info-label">申请时间：</div>
              <div class="info-value">{{ request.applyTime }}</div>
            </div>
          </div>
          <div class="request-footer" v-if="request.status === '待审核'">
            <button class="approve-btn" @click="approveRequest(request.id)">同意</button>
            <button class="reject-btn" @click="rejectRequest(request.id)">拒绝</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ShiftApprovalPage',
  data() {
    return {
      loading: false,
      shiftRequests: []
    }
  },
  mounted() {
    this.loadShiftRequests()
  },
  methods: {
    loadShiftRequests() {
      this.loading = true
      // 模拟加载调班申请
      setTimeout(() => {
        this.shiftRequests = [
          {
            id: 1,
            userName: '张医生',
            currentShift: '2024-01-30 上午',
            targetShift: '2024-01-31 上午',
            reason: '家中有事需要调班',
            applyTime: '2024-01-29 10:00',
            status: '待审核'
          },
          {
            id: 2,
            userName: '李医生',
            currentShift: '2024-01-31 下午',
            targetShift: '2024-02-01 下午',
            reason: '个人原因需要调班',
            applyTime: '2024-01-29 14:00',
            status: '待审核'
          },
          {
            id: 3,
            userName: '王医生',
            currentShift: '2024-02-01 晚上',
            targetShift: '2024-02-02 晚上',
            reason: '身体不适需要调班',
            applyTime: '2024-01-29 16:00',
            status: '已同意'
          }
        ]
        this.loading = false
      }, 1000)
    },
    
    getStatusClass(status) {
      switch (status) {
        case '待审核':
          return 'status-pending'
        case '已同意':
          return 'status-approved'
        case '已拒绝':
          return 'status-rejected'
        default:
          return ''
      }
    },
    
    approveRequest(id) {
      // 同意调班申请
      uni.showLoading({ title: '处理中...' })
      setTimeout(() => {
        uni.hideLoading()
        this.shiftRequests = this.shiftRequests.map(request => {
          if (request.id === id) {
            return { ...request, status: '已同意' }
          }
          return request
        })
        uni.showToast({ title: '已同意调班申请', icon: 'success' })
      }, 1000)
    },
    
    rejectRequest(id) {
      // 拒绝调班申请
      uni.showLoading({ title: '处理中...' })
      setTimeout(() => {
        uni.hideLoading()
        this.shiftRequests = this.shiftRequests.map(request => {
          if (request.id === id) {
            return { ...request, status: '已拒绝' }
          }
          return request
        })
        uni.showToast({ title: '已拒绝调班申请', icon: 'success' })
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
  margin-bottom: 16px;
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

.shift-requests {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.request-item {
  padding: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  background-color: #FAFAFA;
}

.request-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.request-user {
  font-size: 15px;
  font-weight: 500;
  color: #333;
}

.request-status {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.request-status.status-pending {
  background-color: #FFF3E0;
  color: #FF9800;
}

.request-status.status-approved {
  background-color: #E8F5E9;
  color: #4CAF50;
}

.request-status.status-rejected {
  background-color: #FFEBEE;
  color: #F44336;
}

.request-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 12px;
}

.request-info {
  display: flex;
  align-items: flex-start;
  gap: 8px;
}

.info-label {
  font-size: 13px;
  color: #666;
  flex-shrink: 0;
  width: 80px;
}

.info-value {
  flex: 1;
  font-size: 13px;
  color: #333;
  line-height: 1.4;
}

.request-footer {
  display: flex;
  gap: 10px;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.approve-btn {
  flex: 1;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.approve-btn:hover {
  background-color: #45a049;
}

.reject-btn {
  flex: 1;
  background-color: #f44336;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.reject-btn:hover {
  background-color: #da190b;
}
</style>