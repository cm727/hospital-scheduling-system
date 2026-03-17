<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">查询操作日志</div>
      <div class="filter-bar">
        <div class="filter-item">
          <label class="filter-label">操作类型：</label>
          <select v-model="filters.operationType" class="filter-select" @change="loadLogs">
            <option value="">全部操作</option>
            <option value="login">登录</option>
            <option value="logout">登出</option>
            <option value="schedule">排班操作</option>
            <option value="shiftRequest">调班申请</option>
            <option value="approval">审批操作</option>
            <option value="system">系统操作</option>
          </select>
        </div>
        <div class="filter-item">
          <label class="filter-label">操作人：</label>
          <input type="text" v-model="filters.operator" placeholder="请输入操作人" class="filter-input" @input="loadLogs" />
        </div>
        <div class="filter-item">
          <label class="filter-label">日期范围：</label>
          <div class="date-range">
            <input type="date" v-model="filters.startDate" class="date-input" @change="loadLogs" />
            <span class="date-separator">至</span>
            <input type="date" v-model="filters.endDate" class="date-input" @change="loadLogs" />
          </div>
        </div>
      </div>
    </div>
    
    <!-- 操作日志列表 -->
    <div class="section">
      <div class="section-title">操作日志</div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="logs.length === 0" class="empty">
        <div class="empty-icon">📋</div>
        <div class="empty-text">暂无操作日志</div>
      </div>
      <div v-else class="logs-list">
        <div 
          v-for="log in logs" 
          :key="log.id"
          class="log-item"
        >
          <div class="log-header">
            <div class="log-time">{{ log.operationTime }}</div>
            <div class="log-type" :class="getTypeClass(log.operationType)">{{ getOperationTypeLabel(log.operationType) }}</div>
          </div>
          <div class="log-body">
            <div class="log-info">
              <div class="info-label">操作人：</div>
              <div class="info-value">{{ log.operator }}</div>
            </div>
            <div class="log-info">
              <div class="info-label">操作内容：</div>
              <div class="info-value">{{ log.operationContent }}</div>
            </div>
            <div class="log-info" v-if="log.ipAddress">
              <div class="info-label">IP地址：</div>
              <div class="info-value">{{ log.ipAddress }}</div>
            </div>
            <div class="log-info" v-if="log.deviceInfo">
              <div class="info-label">设备信息：</div>
              <div class="info-value">{{ log.deviceInfo }}</div>
            </div>
          </div>
        </div>
      </div>
      
      <!-- 分页 -->
      <div class="pagination" v-if="!loading && logs.length > 0">
        <button class="page-btn" :disabled="currentPage === 1" @click="changePage(currentPage - 1)">上一页</button>
        <span class="page-info">第 {{ currentPage }} 页，共 {{ totalPages }} 页</span>
        <button class="page-btn" :disabled="currentPage === totalPages" @click="changePage(currentPage + 1)">下一页</button>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'OperationLogPage',
  data() {
    return {
      loading: false,
      currentPage: 1,
      totalPages: 1,
      filters: {
        operationType: '',
        operator: '',
        startDate: '',
        endDate: ''
      },
      logs: []
    }
  },
  mounted() {
    this.loadLogs()
  },
  methods: {
    loadLogs() {
      this.loading = true
      // 模拟加载操作日志
      setTimeout(() => {
        this.logs = [
          {
            id: 1,
            operationType: 'login',
            operator: '管理员',
            operationContent: '系统登录',
            operationTime: '2024-01-30 09:00:00',
            ipAddress: '192.168.1.1',
            deviceInfo: 'Windows 10, Chrome 90.0.4430.212'
          },
          {
            id: 2,
            operationType: 'schedule',
            operator: '科室主任',
            operationContent: '创建2024年2月内科排班计划',
            operationTime: '2024-01-30 10:30:00',
            ipAddress: '192.168.1.2',
            deviceInfo: 'MacOS, Safari 14.0'
          },
          {
            id: 3,
            operationType: 'shiftRequest',
            operator: '医院职工',
            operationContent: '提交调班申请',
            operationTime: '2024-01-30 11:15:00',
            ipAddress: '192.168.1.3',
            deviceInfo: 'iOS, Safari'
          },
          {
            id: 4,
            operationType: 'approval',
            operator: '科室主任',
            operationContent: '同意调班申请',
            operationTime: '2024-01-30 14:20:00',
            ipAddress: '192.168.1.2',
            deviceInfo: 'MacOS, Safari 14.0'
          },
          {
            id: 5,
            operationType: 'system',
            operator: '管理员',
            operationContent: '系统配置更新',
            operationTime: '2024-01-30 16:45:00',
            ipAddress: '192.168.1.1',
            deviceInfo: 'Windows 10, Chrome 90.0.4430.212'
          }
        ]
        this.totalPages = 1
        this.loading = false
      }, 1000)
    },
    
    changePage(page) {
      if (page >= 1 && page <= this.totalPages) {
        this.currentPage = page
        this.loadLogs()
      }
    },
    
    getOperationTypeLabel(type) {
      const typeMap = {
        login: '登录',
        logout: '登出',
        schedule: '排班操作',
        shiftRequest: '调班申请',
        approval: '审批操作',
        system: '系统操作'
      }
      return typeMap[type] || type
    },
    
    getTypeClass(type) {
      switch (type) {
        case 'login':
          return 'type-login'
        case 'logout':
          return 'type-logout'
        case 'schedule':
          return 'type-schedule'
        case 'shiftRequest':
          return 'type-shift'
        case 'approval':
          return 'type-approval'
        case 'system':
          return 'type-system'
        default:
          return ''
      }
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
  min-width: 120px;
}

.date-range {
  display: flex;
  align-items: center;
  gap: 8px;
}

.date-input {
  padding: 8px 12px;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  font-size: 14px;
  color: #333;
}

.date-separator {
  font-size: 14px;
  color: #666;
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

.logs-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
  margin-bottom: 20px;
}

.log-item {
  padding: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  background-color: #FAFAFA;
}

.log-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px solid #f0f0f0;
}

.log-time {
  font-size: 14px;
  color: #666;
}

.log-type {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.log-type.type-login {
  background-color: #E8F5E9;
  color: #4CAF50;
}

.log-type.type-logout {
  background-color: #E3F2FD;
  color: #2196F3;
}

.log-type.type-schedule {
  background-color: #FFF3E0;
  color: #FF9800;
}

.log-type.type-shift {
  background-color: #F3E5F5;
  color: #9C27B0;
}

.log-type.type-approval {
  background-color: #FFEBEE;
  color: #F44336;
}

.log-type.type-system {
  background-color: #EEEEEE;
  color: #9E9E9E;
}

.log-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.log-info {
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

.pagination {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 16px;
  padding: 16px 0;
  border-top: 1px solid #f0f0f0;
}

.page-btn {
  padding: 6px 12px;
  background-color: #f5f5f5;
  border: 1px solid #e0e0e0;
  border-radius: 4px;
  font-size: 14px;
  color: #333;
  cursor: pointer;
  transition: all 0.3s;
}

.page-btn:hover:not(:disabled) {
  background-color: #e0e0e0;
}

.page-btn:disabled {
  opacity: 0.5;
  cursor: not-allowed;
}

.page-info {
  font-size: 14px;
  color: #666;
}
</style>