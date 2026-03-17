<template>
  <div class="page-container">
    <!-- 挂号详情 -->
    <div v-if="registrationDetail" class="section">
      <div class="section-title">挂号详情</div>
      <div class="detail-item">
        <div class="detail-label">挂号单号</div>
        <div class="detail-value">{{ registrationDetail.id }}</div>
      </div>
      <div class="detail-item">
        <div class="detail-label">科室</div>
        <div class="detail-value">{{ registrationDetail.hospitalName }}</div>
      </div>
      <div class="detail-item">
        <div class="detail-label">医生</div>
        <div class="detail-value">{{ registrationDetail.doctorName }}</div>
      </div>
      <div class="detail-item">
        <div class="detail-label">挂号时间</div>
        <div class="detail-value">{{ registrationDetail.date }} {{ registrationDetail.timeSlot }}</div>
      </div>
      <div class="detail-item">
        <div class="detail-label">患者姓名</div>
        <div class="detail-value">{{ registrationDetail.patientName }}</div>
      </div>
      <div class="detail-item">
        <div class="detail-label">联系电话</div>
        <div class="detail-value">{{ registrationDetail.phone }}</div>
      </div>
      <div class="detail-item">
        <div class="detail-label">挂号费用</div>
        <div class="detail-value fee">{{ registrationDetail.fee }} 元</div>
      </div>
      <div class="detail-item">
        <div class="detail-label">挂号状态</div>
        <div class="detail-value status" :class="getStatusClass(registrationDetail.status)">{{ registrationDetail.status }}</div>
      </div>
    </div>
    
    <!-- 医生排班详情 -->
    <div v-else-if="doctorSchedule" class="section">
      <div class="section-title">医生排班详情</div>
      <div class="doctor-info">
        <img :src="doctorSchedule.avatar" alt="医生头像" class="doctor-avatar" />
        <div class="doctor-details">
          <div class="doctor-name">{{ doctorSchedule.name }}</div>
          <div class="doctor-title">{{ doctorSchedule.title }}</div>
          <div class="doctor-department">{{ doctorSchedule.departmentName }}</div>
        </div>
      </div>
      
      <div class="schedule-section">
        <div class="schedule-title">可预约时间</div>
        <div class="time-slots">
          <div 
            v-for="slot in timeSlots" 
            :key="slot.id"
            class="time-slot"
            :class="{ disabled: slot.status === '已满' }"
            @click="selectTimeSlot(slot)"
          >
            <div class="time-slot-date">{{ slot.date }}</div>
            <div class="time-slot-period">{{ slot.period }}</div>
            <div class="time-slot-status">{{ slot.status }}</div>
            <div class="time-slot-fee">{{ slot.fee }}元</div>
          </div>
        </div>
      </div>
    </div>
    
    <!-- 操作按钮 -->
    <div class="action-buttons">
      <button 
        v-if="registrationDetail && registrationDetail.status === '已挂号'" 
        class="btn-primary"
        @click="cancelRegistration"
      >
        取消挂号
      </button>
      <button 
        v-else-if="doctorSchedule"
        class="btn-primary"
        @click="confirmAppointment"
      >
        确认预约
      </button>
      <button class="btn-secondary" @click="goBack">返回</button>
    </div>
  </div>
</template>

<script>
export default {
  name: 'RegistrationDetailPage',
  data() {
    return {
      registrationDetail: null,
      doctorSchedule: null,
      timeSlots: [
        {
          id: 1,
          date: '2024-01-31',
          period: '上午',
          status: '可预约',
          fee: 50
        },
        {
          id: 2,
          date: '2024-01-31',
          period: '下午',
          status: '可预约',
          fee: 50
        },
        {
          id: 3,
          date: '2024-02-01',
          period: '上午',
          status: '已满',
          fee: 50
        },
        {
          id: 4,
          date: '2024-02-01',
          period: '下午',
          status: '可预约',
          fee: 50
        },
        {
          id: 5,
          date: '2024-02-02',
          period: '上午',
          status: '可预约',
          fee: 50
        },
        {
          id: 6,
          date: '2024-02-02',
          period: '下午',
          status: '可预约',
          fee: 50
        }
      ],
      selectedTimeSlot: null
    }
  },
  mounted() {
    this.initData()
  },
  methods: {
    initData() {
      const registrationId = this.$route.query.registrationId
      const doctorId = this.$route.query.doctorId
      
      if (registrationId) {
        // 获取挂号详情
        this.getRegistrationDetail(registrationId)
      } else if (doctorId) {
        // 获取医生排班详情
        this.getDoctorSchedule(doctorId)
      }
    },
    
    getRegistrationDetail(id) {
      // 模拟获取挂号详情
      this.registrationDetail = {
        id: id,
        hospitalName: '内科',
        doctorName: '张医生',
        date: '2024-01-30',
        timeSlot: '上午',
        patientName: '测试用户',
        phone: '13800138000',
        fee: 50,
        status: '已挂号'
      }
    },
    
    getDoctorSchedule(doctorId) {
      // 模拟获取医生排班详情
      this.doctorSchedule = {
        id: doctorId,
        name: this.$route.query.doctorName || '张医生',
        title: '主任医师',
        departmentName: '内科',
        avatar: 'https://trae-api-cn.mchost.guru/api/ide/v1/text_to_image?prompt=professional%20doctor%20avatar%20male%20chinese&image_size=square'
      }
    },
    
    getStatusClass(status) {
      switch (status) {
        case '已挂号':
          return 'status-confirmed'
        case '已取消':
          return 'status-canceled'
        case '已完成':
          return 'status-completed'
        default:
          return ''
      }
    },
    
    selectTimeSlot(slot) {
      if (slot.status === '已满') {
        this.$utils.showToast('该时间段已约满')
        return
      }
      this.selectedTimeSlot = slot
      this.$utils.showToast('已选择：' + slot.date + ' ' + slot.period)
    },
    
    cancelRegistration() {
      uni.showModal({
        title: '取消挂号',
        content: '确定要取消挂号吗？',
        success: (res) => {
          if (res.confirm) {
            this.registrationDetail.status = '已取消'
            this.$utils.showToast('挂号已取消')
          }
        }
      })
    },
    
    confirmAppointment() {
      if (!this.selectedTimeSlot) {
        this.$utils.showToast('请选择预约时间')
        return
      }
      
      uni.showModal({
        title: '确认预约',
        content: `确定预约 ${this.doctorSchedule.name} ${this.selectedTimeSlot.date} ${this.selectedTimeSlot.period} 的号源吗？`,
        success: (res) => {
          if (res.confirm) {
            // 模拟预约
            this.$utils.showToast('预约成功')
            // 跳转到挂号记录页面
            setTimeout(() => {
              uni.navigateTo({
                url: '/pages/registrationRecord/registrationRecord'
              })
            }, 1000)
          }
        }
      })
    },
    
    goBack() {
      uni.navigateBack()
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
  margin-bottom: 16px;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.section-title {
  font-size: 16px;
  font-weight: bold;
  color: #333;
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
}

.detail-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  border-bottom: 1px solid #f0f0f0;
}

.detail-item:last-child {
  border-bottom: none;
}

.detail-label {
  font-size: 15px;
  color: #666;
  width: 80px;
}

.detail-value {
  flex: 1;
  font-size: 15px;
  color: #333;
  text-align: right;
}

.detail-value.fee {
  color: #F44336;
  font-weight: 500;
}

.detail-value.status {
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
  font-weight: 500;
}

.detail-value.status.status-confirmed {
  background-color: #E8F5E9;
  color: #4CAF50;
}

.detail-value.status.status-canceled {
  background-color: #FFEBEE;
  color: #F44336;
}

.detail-value.status.status-completed {
  background-color: #E3F2FD;
  color: #1976D2;
}

.doctor-info {
  display: flex;
  align-items: center;
  padding: 20px;
  border-bottom: 1px solid #f0f0f0;
}

.doctor-avatar {
  width: 80px;
  height: 80px;
  border-radius: 50%;
  margin-right: 16px;
}

.doctor-details {
  flex: 1;
}

.doctor-name {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  margin-bottom: 4px;
}

.doctor-title {
  font-size: 14px;
  color: #666;
  margin-bottom: 2px;
}

.doctor-department {
  font-size: 13px;
  color: #999;
}

.schedule-section {
  padding: 20px;
}

.schedule-title {
  font-size: 15px;
  font-weight: 500;
  color: #333;
  margin-bottom: 16px;
}

.time-slots {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
}

.time-slot {
  width: calc(50% - 6px);
  padding: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  text-align: center;
  cursor: pointer;
  transition: all 0.3s;
  background-color: #FAFAFA;
}

.time-slot:hover {
  border-color: #1976D2;
  background-color: #F5FAFF;
}

.time-slot.disabled {
  border-color: #f0f0f0;
  background-color: #f9f9f9;
  cursor: not-allowed;
}

.time-slot.disabled:hover {
  border-color: #f0f0f0;
  background-color: #f9f9f9;
}

.time-slot-date {
  font-size: 14px;
  color: #333;
  margin-bottom: 4px;
}

.time-slot-period {
  font-size: 13px;
  color: #666;
  margin-bottom: 4px;
}

.time-slot-status {
  font-size: 12px;
  color: #4CAF50;
  margin-bottom: 4px;
}

.time-slot.disabled .time-slot-status {
  color: #F44336;
}

.time-slot-fee {
  font-size: 13px;
  color: #F44336;
  font-weight: 500;
}

.action-buttons {
  display: flex;
  gap: 16px;
  padding: 20px;
}

.action-buttons button {
  flex: 1;
  padding: 14px;
  border-radius: 8px;
  font-size: 16px;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.3s;
}

.action-buttons .btn-primary {
  background-color: #1976D2;
  color: white;
  border: none;
}

.action-buttons .btn-primary:hover {
  background-color: #1565C0;
}

.action-buttons .btn-secondary {
  background-color: #f5f5f5;
  color: #333;
  border: 1px solid #e0e0e0;
}

.action-buttons .btn-secondary:hover {
  background-color: #e0e0e0;
}
</style>