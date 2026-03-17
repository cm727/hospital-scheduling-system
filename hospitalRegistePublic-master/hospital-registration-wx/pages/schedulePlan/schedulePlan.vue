<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">排班计划管理</div>
      <div class="plan-actions">
        <button class="create-btn" @click="createPlan">创建排班计划</button>
        <button class="import-btn" @click="importPlan">导入排班计划</button>
      </div>
    </div>
    
    <!-- 排班计划列表 -->
    <div class="section">
      <div class="section-title">排班计划</div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="plans.length === 0" class="empty">
        <div class="empty-icon">📅</div>
        <div class="empty-text">暂无排班计划</div>
      </div>
      <div v-else class="plans-list">
        <div 
          v-for="plan in plans" 
          :key="plan.id"
          class="plan-item"
        >
          <div class="plan-header">
            <div class="plan-title">{{ plan.title }}</div>
            <div class="plan-status" :class="getStatusClass(plan.status)">{{ plan.status }}</div>
          </div>
          <div class="plan-body">
            <div class="plan-info">
              <div class="info-label">适用科室：</div>
              <div class="info-value">{{ plan.departmentName }}</div>
            </div>
            <div class="plan-info">
              <div class="info-label">计划周期：</div>
              <div class="info-value">{{ plan.startDate }} 至 {{ plan.endDate }}</div>
            </div>
            <div class="plan-info">
              <div class="info-label">创建时间：</div>
              <div class="info-value">{{ plan.createTime }}</div>
            </div>
            <div class="plan-info" v-if="plan.description">
              <div class="info-label">计划描述：</div>
              <div class="info-value">{{ plan.description }}</div>
            </div>
          </div>
          <div class="plan-footer">
            <button class="view-btn" @click="viewPlan(plan)">查看</button>
            <button class="edit-btn" @click="editPlan(plan.id)">编辑</button>
            <button class="delete-btn" @click="deletePlan(plan.id)">删除</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'SchedulePlanPage',
  data() {
    return {
      loading: false,
      plans: [
        {
          id: 1,
          title: '2024年1月内科排班计划',
          departmentId: 1,
          departmentName: '内科',
          startDate: '2024-01-01',
          endDate: '2024-01-31',
          status: '已发布',
          createTime: '2023-12-25 10:00',
          description: '2024年1月份内科排班计划，包含春节期间特殊排班'
        },
        {
          id: 2,
          title: '2024年2月内科排班计划',
          departmentId: 1,
          departmentName: '内科',
          startDate: '2024-02-01',
          endDate: '2024-02-29',
          status: '草稿',
          createTime: '2024-01-20 14:00',
          description: '2024年2月份内科排班计划'
        }
      ]
    }
  },
  mounted() {
    this.loadPlans()
  },
  methods: {
    loadPlans() {
      this.loading = true
      // 模拟加载排班计划
      setTimeout(() => {
        this.loading = false
      }, 1000)
    },
    
    createPlan() {
      // 创建排班计划
      uni.navigateTo({
        url: '/pages/schedulePlan/editPlan'
      })
    },
    
    importPlan() {
      // 导入排班计划
      uni.showToast({ title: '导入功能开发中', icon: 'none' })
    },
    
    viewPlan(plan) {
      // 查看排班计划详情
      uni.navigateTo({
        url: `/pages/schedulePlan/viewPlan?id=${plan.id}`
      })
    },
    
    editPlan(id) {
      // 编辑排班计划
      uni.navigateTo({
        url: `/pages/schedulePlan/editPlan?id=${id}`
      })
    },
    
    deletePlan(id) {
      // 删除排班计划
      uni.showModal({
        title: '确认删除',
        content: '确定要删除这个排班计划吗？',
        success: (res) => {
          if (res.confirm) {
            this.plans = this.plans.filter(plan => plan.id !== id)
            uni.showToast({ title: '排班计划删除成功', icon: 'success' })
          }
        }
      })
    },
    
    getStatusClass(status) {
      switch (status) {
        case '草稿':
          return 'status-draft'
        case '已发布':
          return 'status-published'
        case '已过期':
          return 'status-expired'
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

.plan-actions {
  display: flex;
  gap: 12px;
}

.create-btn {
  flex: 1;
  background-color: #1976D2;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 12px;
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.create-btn:hover {
  background-color: #1565C0;
}

.import-btn {
  flex: 1;
  background-color: white;
  color: #1976D2;
  border: 2px solid #1976D2;
  border-radius: 8px;
  padding: 12px;
  font-size: 15px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.import-btn:hover {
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

.plans-list {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.plan-item {
  padding: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  background-color: #FAFAFA;
}

.plan-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.plan-title {
  font-size: 15px;
  font-weight: 500;
  color: #333;
  flex: 1;
}

.plan-status {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.plan-status.status-draft {
  background-color: #E3F2FD;
  color: #2196F3;
}

.plan-status.status-published {
  background-color: #E8F5E9;
  color: #4CAF50;
}

.plan-status.status-expired {
  background-color: #EEEEEE;
  color: #9E9E9E;
}

.plan-body {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 12px;
}

.plan-info {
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

.plan-footer {
  display: flex;
  gap: 10px;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.view-btn {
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

.view-btn:hover {
  background-color: #1976D2;
}

.edit-btn {
  flex: 1;
  background-color: #4CAF50;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.edit-btn:hover {
  background-color: #45a049;
}

.delete-btn {
  flex: 1;
  background-color: #f44336;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px;
  font-size: 14px;
  cursor: pointer;
  transition: background-color 0.3s;
}

.delete-btn:hover {
  background-color: #da190b;
}
</style>