<template>
  <div class="workload-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>工作量管理</h1>
    </div>
    <div class="content">
      <u-card v-for="record in workloadList" :key="record.id" class="workload-card">
        <view slot="header" class="card-header">
          <text class="workload-date">{{ record.date }}</text>
          <text class="workload-doctor">{{ record.doctorName }}</text>
        </view>
        <view class="card-body">
          <text class="workload-department">科室：{{ record.department }}</text>
          <text class="workload-patients">接诊人数：{{ record.patientCount }} 人</text>
          <text class="workload-hours">工作时长：{{ record.workHours }} 小时</text>
          <text class="workload-operations">手术台数：{{ record.operationCount }} 台</text>
        </view>
      </u-card>
      <div v-if="workloadList.length === 0" class="empty-state">
        <text>暂无工作量记录</text>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Workload',
  data() {
    return {
      workloadList: []
    }
  },
  onLoad() {
    this.getWorkloadList()
  },
  methods: {
    goBack() {
      this.$uni.navigateBack()
    },
    getWorkloadList() {
      // 模拟数据，确保页面显示内容
      this.workloadList = [
        {
          id: 1,
          date: '2024-01-19',
          doctorName: '张医生',
          department: '内科',
          patientCount: 25,
          workHours: 8,
          operationCount: 0
        },
        {
          id: 2,
          date: '2024-01-19',
          doctorName: '李医生',
          department: '外科',
          patientCount: 15,
          workHours: 9,
          operationCount: 3
        },
        {
          id: 3,
          date: '2024-01-18',
          doctorName: '王医生',
          department: '儿科',
          patientCount: 30,
          workHours: 8.5,
          operationCount: 0
        },
        {
          id: 4,
          date: '2024-01-18',
          doctorName: '张医生',
          department: '内科',
          patientCount: 22,
          workHours: 8,
          operationCount: 0
        }
      ]
    }
  }
}
</script>

<style scoped>
.workload-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.header {
  background-color: #1976D2;
  color: white;
  padding: 16px;
  display: flex;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.back-btn {
  background: none;
  border: none;
  color: white;
  font-size: 24px;
  margin-right: 16px;
  cursor: pointer;
}

.header h1 {
  font-size: 18px;
  font-weight: bold;
}

.content {
  padding: 20px;
}

.workload-card {
  margin-bottom: 16px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
}

.workload-date {
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.workload-doctor {
  font-size: 14px;
  color: #666;
  font-weight: 500;
}

.card-body {
  padding: 12px 0;
}

.workload-department,
.workload-patients,
.workload-hours,
.workload-operations {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  color: #666;
}

.empty-state {
  text-align: center;
  padding: 40px 0;
  color: #999;
  font-size: 14px;
}
</style>