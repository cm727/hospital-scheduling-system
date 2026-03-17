<template>
  <div class="scheduling-wish-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>排班意愿</h1>
    </div>
    <div class="content">
      <u-card v-for="wish in wishList" :key="wish.id" class="wish-card">
        <view slot="header" class="card-header">
          <text class="wish-date">{{ wish.date }}</text>
          <text :class="['wish-status', wish.status]">{{ wish.statusText }}</text>
        </view>
        <view class="card-body">
          <text class="wish-type">排班类型：{{ wish.type }}</text>
          <text class="wish-reason">原因：{{ wish.reason }}</text>
          <text class="wish-time">提交时间：{{ wish.submitTime }}</text>
        </view>
      </u-card>
      <div v-if="wishList.length === 0" class="empty-state">
        <text>暂无排班意愿记录</text>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'SchedulingWish',
  data() {
    return {
      wishList: []
    }
  },
  onLoad() {
    this.getWishList()
  },
  methods: {
    goBack() {
      this.$uni.navigateBack()
    },
    getWishList() {
      // 模拟数据，确保页面显示内容
      this.wishList = [
        {
          id: 1,
          date: '2024-01-20',
          type: '早班',
          reason: '个人原因需要早班',
          status: 'pending',
          statusText: '待处理',
          submitTime: '2024-01-15 10:30:00'
        },
        {
          id: 2,
          date: '2024-01-21',
          type: '晚班',
          reason: '家中有事需要晚班',
          status: 'approved',
          statusText: '已批准',
          submitTime: '2024-01-16 14:20:00'
        },
        {
          id: 3,
          date: '2024-01-22',
          type: '休息',
          reason: '身体不适需要休息',
          status: 'rejected',
          statusText: '已拒绝',
          submitTime: '2024-01-17 09:15:00'
        }
      ]
    }
  }
}
</script>

<style scoped>
.scheduling-wish-container {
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

.wish-card {
  margin-bottom: 16px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
}

.wish-date {
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.wish-status {
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: bold;
}

.wish-status.pending {
  background-color: #FFF3CD;
  color: #856404;
}

.wish-status.approved {
  background-color: #D4EDDA;
  color: #155724;
}

.wish-status.rejected {
  background-color: #F8D7DA;
  color: #721C24;
}

.card-body {
  padding: 12px 0;
}

.wish-type,
.wish-reason,
.wish-time {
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