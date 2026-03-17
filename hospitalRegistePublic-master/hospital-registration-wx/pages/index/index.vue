<template>
  <view class="page-container">
    <!-- 搜索栏 -->
    <view class="search-bar">
      <view class="search-input">
        <u-icon name="search" size="18" color="#999" />
        <input type="text" placeholder="搜索科室、医生" class="search-text" />
      </view>
    </view>
    
    <!-- 快捷功能 -->
    <view class="quick-functions">
      <view class="function-item" @click="goToSchedulingRecord">
        <u-icon name="calendar" size="28" color="#1976D2" />
        <text class="function-text">排班记录</text>
      </view>
      <view class="function-item" @click="goToShiftRequest">
        <u-icon name="edit" size="28" color="#4CAF50" />
        <text class="function-text">调班申请</text>
      </view>
      <view class="function-item" @click="goToScheduleFeedback">
        <u-icon name="chat" size="28" color="#FF9800" />
        <text class="function-text">问题反馈</text>
      </view>
      <view class="function-item" @click="goToPersonalInfo">
        <u-icon name="user" size="28" color="#9C27B0" />
        <text class="function-text">个人信息</text>
      </view>
    </view>
    
    <!-- 科室列表 -->
    <view class="section">
      <view class="section-title">科室列表</view>
      <view class="department-list">
        <u-cell-group>
          <u-cell 
            v-for="department in hospitalList" 
            :key="department.deptId"
            :title="department.deptName"
            :value="department.description"
            @click="selectDepartment(department)"
            :arrow="true"
            :border-bottom="true"
          />
        </u-cell-group>
      </view>
    </view>
    
    <!-- 推荐医生 -->
    <view class="section">
      <view class="section-title">推荐医生</view>
      <view class="doctor-list">
        <u-cell-group>
          <u-cell 
            v-for="doctor in recommendedDoctors" 
            :key="doctor.doctorId"
            @click="selectDoctor(doctor)"
            :border-bottom="true"
          >
            <template slot="left">
              <u-avatar :src="doctor.avatar" size="50" shape="circle"></u-avatar>
            </template>
            <template slot="title">
              <view class="doctor-info">
                <text class="doctor-name">{{ doctor.doctorName }}</text>
                <text class="doctor-title">{{ doctor.title }}</text>
                <text class="doctor-department">{{ getDepartmentName(doctor.deptId) }}</text>
              </view>
            </template>
            <template slot="right">
              <u-icon name="arrow-right" size="16" color="#999" />
            </template>
          </u-cell>
        </u-cell-group>
      </view>
    </view>
    
    <!-- 医生详情弹窗 -->
    <u-popup v-model="showDoctorDetail" mode="bottom" :height="80%">
      <view class="doctor-detail">
        <view class="doctor-detail-header">
          <u-avatar :src="selectedDoctor?.avatar" size="80" shape="circle"></u-avatar>
          <view class="doctor-detail-info">
            <text class="doctor-detail-name">{{ selectedDoctor?.doctorName }}</text>
            <text class="doctor-detail-title">{{ selectedDoctor?.title }}</text>
            <text class="doctor-detail-department">{{ getDepartmentName(selectedDoctor?.deptId) }}</text>
          </view>
          <u-icon name="close" size="20" color="#999" @click="showDoctorDetail = false" class="close-icon" />
        </view>
        
        <view class="doctor-detail-content">
          <view class="detail-section">
            <view class="detail-title">医生简介</view>
            <view class="detail-text">
              {{ selectedDoctor?.doctorName }}，{{ selectedDoctor?.title }}，从事临床工作多年，经验丰富，擅长{{ getDepartmentName(selectedDoctor?.deptId) }}常见疾病的诊断与治疗。
            </view>
          </view>
          
          <view class="detail-section">
            <view class="detail-title">可预约时间</view>
            <view class="time-slots">
              <u-grid :col="2" :gap="12">
                <u-grid-item 
                  v-for="slot in timeSlots" 
                  :key="slot.id"
                  @click="selectTimeSlot(slot)"
                  :border="true"
                  :custom-style="{ padding: '12px', borderRadius: '8px' }"
                >
                  <view class="time-slot">
                    <text class="time-slot-date">{{ slot.date }}</text>
                    <text class="time-slot-period">{{ slot.period }}</text>
                    <text :class="['time-slot-status', slot.status === '已满' ? 'status-full' : 'status-available']">{{ slot.status }}</text>
                  </view>
                </u-grid-item>
              </u-grid>
            </view>
          </view>
        </view>
        
        <view class="doctor-detail-footer">
          <u-button type="primary" size="large" @click="confirmRegistration">确认挂号</u-button>
        </view>
      </view>
    </u-popup>
  </view>
</template>

<script>
import { mapState, mapActions } from 'vuex'
import { departmentApi, doctorApi, registrationApi } from '../../api/api'

export default {
  name: 'IndexPage',
  data() {
    return {
      showDoctorDetail: false,
      selectedDepartment: null,
      hospitalList: [],
      recommendedDoctors: [],
      selectedDoctor: null,
      selectedDate: '',
      selectedTimeSlot: '',
      timeSlots: [
        {
          id: 1,
          date: '2024-01-31',
          period: '上午',
          status: '可预约'
        },
        {
          id: 2,
          date: '2024-01-31',
          period: '下午',
          status: '可预约'
        },
        {
          id: 3,
          date: '2024-02-01',
          period: '上午',
          status: '可预约'
        },
        {
          id: 4,
          date: '2024-02-01',
          period: '下午',
          status: '已满'
        }
      ]
    }
  },
  mounted() {
    this.checkLoginStatus()
    this.getHospitalList()
    this.getRecommendedDoctors()
  },
  
  onShow() {
    this.checkLoginStatus()
    this.getHospitalList()
    this.getRecommendedDoctors()
  },
  methods: {
    /**
     * 检查登录状态
     */
    checkLoginStatus() {
      const token = uni.getStorageSync('token')
      if (!token) {
        // 未登录，跳转到登录页面
        uni.redirectTo({
          url: '/pages/login/login'
        })
      }
    },
    
    /**
     * 获取科室列表
     */
    getHospitalList() {
      uni.showLoading({
        title: '加载中...'
      })
      departmentApi.getDepartmentList().then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          this.hospitalList = res.rows
        } else {
          uni.showToast({
            title: '获取科室列表失败',
            icon: 'none'
          })
        }
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误',
          icon: 'none'
        })
      })
    },
    
    /**
     * 获取推荐医生
     */
    getRecommendedDoctors() {
      uni.showLoading({
        title: '加载中...'
      })
      doctorApi.getDoctorList().then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          // 取前3个医生作为推荐
          this.recommendedDoctors = res.rows.slice(0, 3)
        } else {
          uni.showToast({
            title: '获取医生列表失败',
            icon: 'none'
          })
        }
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误',
          icon: 'none'
        })
      })
    },
    
    /**
     * 选择科室
     */
    selectDepartment(department) {
      this.selectedDepartment = department
      uni.navigateTo({
        url: `/pages/registrationRecord/registrationRecord?departmentId=${department.deptId}&departmentName=${encodeURIComponent(department.deptName)}`
      })
    },
    
    /**
     * 选择医生
     */
    selectDoctor(doctor) {
      this.selectedDoctor = doctor
      this.showDoctorDetail = true
    },
    
    /**
     * 选择时间段
     */
    selectTimeSlot(slot) {
      if (slot.status === '已满') {
        uni.showToast({
          title: '该时间段已约满',
          icon: 'none'
        })
        return
      }
      this.selectedDate = slot.date
      this.selectedTimeSlot = slot.period
      uni.showToast({
        title: '已选择：' + slot.date + ' ' + slot.period
      })
    },
    
    /**
     * 确认挂号
     */
    confirmRegistration() {
      if (!this.selectedDoctor || !this.selectedDate) {
        uni.showToast({
          title: '请选择医生和时间',
          icon: 'none'
        })
        return
      }
      
      uni.showLoading({
        title: '提交中...'
      })
      
      registrationApi.submitRegistration({
        doctorId: this.selectedDoctor.doctorId,
        registrationDate: this.selectedDate,
        timeSlot: this.selectedTimeSlot,
        userId: uni.getStorageSync('userId') || 1
      }).then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          uni.showToast({
            title: '挂号成功'
          })
          this.showDoctorDetail = false
          // 跳转到挂号记录页面
          uni.navigateTo({
            url: '/pages/registrationRecord/registrationRecord'
          })
        } else {
          uni.showToast({
            title: '挂号失败：' + res.msg,
            icon: 'none'
          })
        }
      }).catch(err => {
        uni.hideLoading()
        uni.showToast({
          title: '网络错误',
          icon: 'none'
        })
      })
    },
    
    /**
     * 获取科室名称
     */
    getDepartmentName(departmentId) {
      const department = this.hospitalList.find(item => item.deptId === departmentId)
      return department ? department.deptName : '未知科室'
    },
    
    /**
     * 跳转到排班记录
     */
    goToSchedulingRecord() {
      uni.navigateTo({
        url: '/pages/schedulingRecord/schedulingRecord'
      })
    },
    
    /**
     * 跳转到调班申请
     */
    goToShiftRequest() {
      uni.navigateTo({
        url: '/pages/shiftRequest/shiftRequest'
      })
    },
    
    /**
     * 跳转到排班问题反馈
     */
    goToScheduleFeedback() {
      uni.navigateTo({
        url: '/pages/scheduleFeedback/scheduleFeedback'
      })
    },
    
    /**
     * 跳转到个人信息
     */
    goToPersonalInfo() {
      uni.navigateTo({
        url: '/pages/user/info/info'
      })
    }
  }
}
</script>

<style scoped>
.page-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.search-bar {
  padding: 12rpx 16rpx;
  background-color: #1976D2;
}

.search-input {
  display: flex;
  align-items: center;
  background-color: white;
  border-radius: 20rpx;
  padding: 8rpx 16rpx;
}

.search-text {
  flex: 1;
  border: none;
  outline: none;
  margin-left: 8rpx;
  font-size: 14px;
  color: #333;
}

.quick-functions {
  display: flex;
  justify-content: space-around;
  padding: 20rpx 0;
  background-color: white;
  margin-bottom: 10rpx;
}

.function-item {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.function-text {
  font-size: 12px;
  color: #333;
  margin-top: 8rpx;
}

.section {
  background: white;
  margin-bottom: 10rpx;
  padding: 16rpx;
}

.section-title {
  font-size: 16px;
  font-weight: bold;
  margin-bottom: 12rpx;
  color: #333;
}

.doctor-info {
  display: flex;
  flex-direction: column;
  justify-content: center;
}

.doctor-name {
  font-size: 15px;
  font-weight: 500;
  color: #333;
  margin-bottom: 4rpx;
  display: block;
}

.doctor-title {
  font-size: 13px;
  color: #666;
  margin-bottom: 2rpx;
  display: block;
}

.doctor-department {
  font-size: 12px;
  color: #999;
  display: block;
}

.doctor-detail {
  height: 100%;
  display: flex;
  flex-direction: column;
}

.doctor-detail-header {
  display: flex;
  align-items: center;
  padding: 20rpx;
  border-bottom: 1rpx solid #f0f0f0;
}

.doctor-detail-info {
  flex: 1;
  margin-left: 16rpx;
}

.doctor-detail-name {
  font-size: 18px;
  font-weight: bold;
  color: #333;
  margin-bottom: 4rpx;
  display: block;
}

.doctor-detail-title {
  font-size: 14px;
  color: #666;
  margin-bottom: 2rpx;
  display: block;
}

.doctor-detail-department {
  font-size: 13px;
  color: #999;
  display: block;
}

.close-icon {
  position: absolute;
  top: 20rpx;
  right: 20rpx;
}

.doctor-detail-content {
  flex: 1;
  padding: 20rpx;
  overflow-y: auto;
}

.detail-section {
  margin-bottom: 24rpx;
}

.detail-title {
  font-size: 16px;
  font-weight: 500;
  color: #333;
  margin-bottom: 12rpx;
}

.detail-text {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
}

.time-slot {
  text-align: center;
}

.time-slot-date {
  font-size: 14px;
  color: #333;
  margin-bottom: 4rpx;
  display: block;
}

.time-slot-period {
  font-size: 13px;
  color: #666;
  margin-bottom: 2rpx;
  display: block;
}

.time-slot-status {
  font-size: 12px;
}

.status-available {
  color: #4CAF50;
}

.status-full {
  color: #F44336;
}

.doctor-detail-footer {
  padding: 16rpx;
  border-top: 1rpx solid #f0f0f0;
}
</style>