<template>
  <div class="scheduling-container">
    <div class="header">
      <h1>智能排班</h1>
      <button class="back-btn" @click="goBack">返回</button>
    </div>
    <div class="content">
      <div class="card">
        <div class="card-header">
          <span>智能排班</span>
        </div>
        <div class="form">
          <div class="form-item">
            <label>开始日期</label>
            <input type="date" v-model="intelligentSchedulingForm.startDate">
          </div>
          <div class="form-item">
            <label>结束日期</label>
            <input type="date" v-model="intelligentSchedulingForm.endDate">
          </div>
          <div class="form-item">
            <label>科室</label>
            <input type="text" v-model="intelligentSchedulingForm.department" placeholder="请输入科室名称，留空表示所有科室">
          </div>
          <div class="form-item">
            <label>医生ID</label>
            <input type="text" v-model="intelligentSchedulingForm.doctorId" placeholder="请输入医生ID，留空表示所有医生">
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="executeIntelligentScheduling">执行智能排班</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Scheduling',
  data() {
    return {
      intelligentSchedulingForm: {
        startDate: '',
        endDate: '',
        department: '',
        doctorId: ''
      }
    }
  },
  methods: {
    goBack() {
      this.$uni.redirectTo({ url: '/index' })
    },
    executeIntelligentScheduling() {
      // 表单验证
      if (!this.intelligentSchedulingForm.startDate) {
        this.$uni.showToast({ title: '请选择开始日期', icon: 'none' })
        return
      }
      if (!this.intelligentSchedulingForm.endDate) {
        this.$uni.showToast({ title: '请选择结束日期', icon: 'none' })
        return
      }
      
      const formData = this.intelligentSchedulingForm
      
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
      
      this.$uni.request({
        url: `http://localhost:8080${apiUrl}`,
        method: 'POST',
        data: params,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            this.$uni.showToast({ title: '智能排班执行成功', icon: 'success' })
          } else {
            this.$uni.showToast({ title: '智能排班执行失败', icon: 'none' })
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('执行智能排班失败:', error)
        }
      })
    }
  }
}
</script>

<style>
.scheduling-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.header {
  background-color: #1976D2;
  color: white;
  padding: 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.header h1 {
  font-size: 18px;
  font-weight: bold;
}

.back-btn {
  background-color: rgba(255, 255, 255, 0.2);
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 14px;
  cursor: pointer;
}

.content {
  padding: 20px;
}

.card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.card-header {
  background-color: #f8f9fa;
  padding: 16px;
  border-bottom: 1px solid #e9ecef;
  font-weight: bold;
  color: #333;
}

.form {
  padding: 20px;
}

.form-item {
  margin-bottom: 16px;
}

.form-item label {
  display: block;
  margin-bottom: 8px;
  font-size: 14px;
  color: #333;
  font-weight: 500;
}

.form-item input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
}

.form-actions {
  margin-top: 24px;
  display: flex;
  justify-content: center;
}

.btn {
  padding: 10px 24px;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-primary {
  background-color: #1976D2;
  color: white;
}

.btn-primary:hover {
  background-color: #1565C0;
}
</style>