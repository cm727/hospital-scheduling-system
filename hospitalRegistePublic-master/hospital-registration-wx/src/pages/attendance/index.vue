<template>
  <div class="attendance-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>考勤管理</h1>
    </div>
    <div class="content">
      <u-card v-for="record in attendanceList" :key="record.id" class="attendance-card">
        <view slot="header" class="card-header">
          <text class="attendance-date">{{ record.date }}</text>
          <text :class="['attendance-status', record.status]">{{ record.statusText }}</text>
        </view>
        <view class="card-body">
          <text class="attendance-time">上班时间：{{ record.checkInTime }}</text>
          <text class="attendance-time">下班时间：{{ record.checkOutTime }}</text>
          <text class="attendance-duration">工作时长：{{ record.duration }}</text>
        </view>
      </u-card>
      <div v-if="attendanceList.length === 0" class="empty-state">
        <text>暂无考勤记录</text>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Attendance',
  data() {
    return {
      attendanceList: []
    }
  },
  onLoad() {
    this.getAttendanceList()
  },
  methods: {
    goBack() {
      this.$uni.navigateBack()
    },
    getAttendanceList() {
      // 模拟数据，确保页面显示内容
      this.attendanceList = [
        {
          id: 1,
          date: '2024-01-19',
          checkInTime: '08:30:00',
          checkOutTime: '17:30:00',
          duration: '9小时',
          status: 'normal',
          statusText: '正常'
        },
        {
          id: 2,
          date: '2024-01-18',
          checkInTime: '09:00:00',
          checkOutTime: '17:30:00',
          duration: '8.5小时',
          status: 'late',
          statusText: '迟到'
        },
        {
          id: 3,
          date: '2024-01-17',
          checkInTime: '08:30:00',
          checkOutTime: '17:00:00',
          duration: '8.5小时',
          status: 'normal',
          statusText: '正常'
        },
        {
          id: 4,
          date: '2024-01-16',
          checkInTime: '08:30:00',
          checkOutTime: '18:00:00',
          duration: '9.5小时',
          status: 'overtime',
          statusText: '加班'
        }
      ]
    }
  }
}
</script>

<style scoped>
.attendance-container {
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

.attendance-card {
  margin-bottom: 16px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
}

.attendance-date {
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.attendance-status {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: bold;
}

.attendance-status.normal {
  background-color: #D4EDDA;
  color: #155724;
}

.attendance-status.late {
  background-color: #FFF3CD;
  color: #856404;
}

.attendance-status.overtime {
  background-color: #D1ECF1;
  color: #0C5460;
}

.card-body {
  padding: 12px 0;
}

.attendance-time,
.attendance-duration {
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