<template>
  <div class="page-container">
    <!-- 科室选择 -->
    <div class="section">
      <div class="section-title">选择科室</div>
      <div class="department-tabs">
        <div 
          v-for="department in hospitalList" 
          :key="department.deptId"
          class="department-tab"
          :class="{ active: currentDepartmentId === department.deptId }"
          @click="selectDepartment(department)"
        >
          {{ department.deptName }}
        </div>
      </div>
    </div>
    
    <!-- 医生列表 -->
    <div class="section">
      <div class="section-title">医生列表</div>
      <div v-if="loading" class="loading">加载中...</div>
      <div v-else-if="doctorList.length === 0" class="empty">
        <div class="empty-icon">👨‍⚕️</div>
        <div class="empty-text">该科室暂无医生</div>
      </div>
      <div v-else class="doctor-list">
        <div 
          v-for="doctor in doctorList" 
          :key="doctor.doctorId"
          class="doctor-item"
          @click="viewDoctorSchedule(doctor)"
        >
          <img :src="doctor.avatar" alt="医生头像" class="doctor-avatar" />
          <div class="doctor-info">
            <div class="doctor-name">{{ doctor.doctorName }}</div>
            <div class="doctor-title">{{ doctor.title }}</div>
            <div class="doctor-department">{{ getDepartmentName(doctor.deptId) }}</div>
            <div class="doctor-schedule">
              <span class="schedule-tag">可预约</span>
              <span class="schedule-time">今日、明日</span>
            </div>
          </div>
          <u-icon name="arrow-right" size="16" color="#999" />
        </div>
      </div>
    </div>
    
    <!-- 挂号记录 -->
    <div class="section">
      <div class="section-title">我的挂号记录</div>
      <div v-if="registrationLoading" class="loading">加载中...</div>
      <div v-else-if="registrationList.length === 0" class="empty">
        <div class="empty-icon">📋</div>
        <div class="empty-text">暂无挂号记录</div>
      </div>
      <div v-else class="registration-list">
        <div 
          v-for="item in registrationList" 
          :key="item.registrationId"
          class="registration-item"
          @click="viewRegistrationDetail(item)"
        >
          <div class="registration-header">
            <div class="registration-hospital">医院</div>
            <div class="registration-status">{{ item.status === '0' ? '已确认' : '待确认' }}</div>
          </div>
          <div class="registration-body">
            <div class="registration-doctor">医生：{{ item.doctorName }}</div>
            <div class="registration-time">时间：{{ item.registrationDate }} {{ item.timeSlot }}</div>
          </div>
          <div class="registration-footer">
            <div class="registration-id">挂号单号：{{ item.registrationId }}</div>
            <u-icon name="arrow-right" size="16" color="#999" />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { departmentApi, doctorApi, registrationApi } from '../../api/api'

export default {
  name: 'RegistrationRecordPage',
  data() {
    return {
      loading: false,
      registrationLoading: false,
      currentDepartmentId: null,
      hospitalList: [],
      doctorList: [],
      registrationList: []
    }
  },
  mounted() {
    this.initData()
  },
  methods: {
    initData() {
      // 获取科室列表
      uni.showLoading({
        title: '加载中...'
      })
      
      departmentApi.getDepartmentList().then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          this.hospitalList = res.rows
          if (this.hospitalList.length > 0) {
            // 如果有科室参数，优先选择该科室
            const departmentId = this.$route.query.departmentId
            if (departmentId) {
              this.currentDepartmentId = parseInt(departmentId)
              this.loadDoctors(this.currentDepartmentId)
            } else {
              this.currentDepartmentId = this.hospitalList[0].deptId
              this.loadDoctors(this.hospitalList[0].deptId)
            }
          }
        } else {
          uni.showToast({
            title: '获取科室列表失败',
            icon: 'none'
          })
        }
        // 获取挂号记录
        this.loadRegistrationList()
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误',
          icon: 'none'
        })
      })
    },
    
    loadDoctors(departmentId) {
      this.loading = true
      uni.showLoading({
        title: '加载中...'
      })
      
      doctorApi.getDoctorList(departmentId).then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          this.doctorList = res.rows
        } else {
          uni.showToast({
            title: '获取医生列表失败',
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
    
    loadRegistrationList() {
      this.registrationLoading = true
      uni.showLoading({
        title: '加载中...'
      })
      
      registrationApi.getRegistrationList({
        userId: uni.getStorageSync('userId') || 1
      }).then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          this.registrationList = res.rows
        } else {
          uni.showToast({
            title: '获取挂号记录失败',
            icon: 'none'
          })
        }
        this.registrationLoading = false
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误',
          icon: 'none'
        })
        this.registrationLoading = false
      })
    },
    
    selectDepartment(department) {
      this.currentDepartmentId = department.deptId
      this.loadDoctors(department.deptId)
    },
    
    viewDoctorSchedule(doctor) {
      // 跳转到医生排班详情
      uni.navigateTo({
        url: `/pages/registrationDetail/registrationDetail?doctorId=${doctor.doctorId}&doctorName=${encodeURIComponent(doctor.doctorName)}`
      })
    },
    
    viewRegistrationDetail(item) {
      // 跳转到挂号详情
      uni.navigateTo({
        url: `/pages/registrationDetail/registrationDetail?registrationId=${item.registrationId}`
      })
    },
    
    getDepartmentName(departmentId) {
      const department = this.hospitalList.find(item => item.deptId === departmentId)
      return department ? department.deptName : '未知科室'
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
}

.department-tabs {
  display: flex;
  overflow-x: auto;
  gap: 12px;
  padding-bottom: 8px;
}

.department-tab {
  padding: 8px 16px;
  background-color: #f5f5f5;
  border-radius: 20px;
  font-size: 14px;
  color: #666;
  white-space: nowrap;
  cursor: pointer;
  transition: all 0.3s;
}

.department-tab.active {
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

.doctor-list {
  display: flex;
  flex-direction: column;
}

.doctor-item {
  display: flex;
  align-items: center;
  padding: 16px 0;
  border-bottom: 1px solid #f0f0f0;
}

.doctor-item:last-child {
  border-bottom: none;
}

.doctor-avatar {
  width: 70px;
  height: 70px;
  border-radius: 50%;
  margin-right: 16px;
}

.doctor-info {
  flex: 1;
}

.doctor-name {
  font-size: 16px;
  font-weight: 500;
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
  margin-bottom: 8px;
}

.doctor-schedule {
  display: flex;
  align-items: center;
  gap: 8px;
}

.schedule-tag {
  background-color: #E3F2FD;
  color: #1976D2;
  padding: 2px 8px;
  border-radius: 12px;
  font-size: 12px;
}

.schedule-time {
  font-size: 13px;
  color: #666;
}

.registration-list {
  display: flex;
  flex-direction: column;
}

.registration-item {
  padding: 16px;
  border: 1px solid #f0f0f0;
  border-radius: 8px;
  margin-bottom: 12px;
  background-color: #FAFAFA;
}

.registration-item:last-child {
  margin-bottom: 0;
}

.registration-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.registration-hospital {
  font-size: 15px;
  font-weight: 500;
  color: #333;
}

.registration-status {
  background-color: #E8F5E9;
  color: #4CAF50;
  padding: 4px 12px;
  border-radius: 12px;
  font-size: 12px;
}

.registration-body {
  margin-bottom: 12px;
}

.registration-doctor {
  font-size: 14px;
  color: #666;
  margin-bottom: 4px;
}

.registration-time {
  font-size: 14px;
  color: #666;
}

.registration-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding-top: 12px;
  border-top: 1px solid #f0f0f0;
}

.registration-id {
  font-size: 13px;
  color: #999;
}

/* 滚动条样式 */
.department-tabs::-webkit-scrollbar {
  height: 4px;
}

.department-tabs::-webkit-scrollbar-track {
  background: #f1f1f1;
  border-radius: 2px;
}

.department-tabs::-webkit-scrollbar-thumb {
  background: #c1c1c1;
  border-radius: 2px;
}

.department-tabs::-webkit-scrollbar-thumb:hover {
  background: #a8a8a8;
}
</style>