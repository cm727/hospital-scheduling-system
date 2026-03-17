<template>
  <div class="scheduling-change-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>调班申请</h1>
    </div>
    <div class="content">
      <div class="card">
        <div class="card-header">
          <span>调班申请</span>
        </div>
        <div class="form">
          <div class="form-item">
            <label>申请人</label>
            <input type="text" v-model="formData.applicantName" placeholder="请输入申请人姓名">
          </div>
          <div class="form-item">
            <label>原排班日期</label>
            <input type="date" v-model="formData.originalDate">
          </div>
          <div class="form-item">
            <label>原排班时间段</label>
            <input type="text" v-model="formData.originalTime" placeholder="请输入原排班时间段">
          </div>
          <div class="form-item">
            <label>新排班日期</label>
            <input type="date" v-model="formData.newDate">
          </div>
          <div class="form-item">
            <label>新排班时间段</label>
            <input type="text" v-model="formData.newTime" placeholder="请输入新排班时间段">
          </div>
          <div class="form-item">
            <label>调班原因</label>
            <textarea v-model="formData.reason" placeholder="请输入调班原因"></textarea>
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="submitApplication">提交申请</button>
          </div>
        </div>
      </div>
      
      <div class="card mt-20">
        <div class="card-header">
          <span>我的调班申请</span>
        </div>
        <div class="table-container">
          <table class="application-table">
            <thead>
              <tr>
                <th>申请ID</th>
                <th>申请人</th>
                <th>原排班</th>
                <th>新排班</th>
                <th>状态</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in applicationList" :key="item.id">
                <td>{{ item.id }}</td>
                <td>{{ item.applicantName }}</td>
                <td>{{ item.originalDate }} {{ item.originalTime }}</td>
                <td>{{ item.newDate }} {{ item.newTime }}</td>
                <td>
                  <span class="status-tag" :class="getStatusClass(item.status)">
                    {{ getStatusText(item.status) }}
                  </span>
                </td>
              </tr>
            </tbody>
          </table>
          <div v-if="applicationList.length === 0" class="empty-state">
            <p>暂无调班申请</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'SchedulingChange',
  data() {
    return {
      formData: {
        applicantName: '',
        originalDate: '',
        originalTime: '',
        newDate: '',
        newTime: '',
        reason: ''
      },
      applicationList: []
    }
  },
  mounted() {
    this.getApplicationList()
  },
  methods: {
    goBack() {
      this.$uni.navigateBack()
    },
    submitApplication() {
      // 表单验证
      if (!this.formData.applicantName) {
        this.$uni.showToast({ title: '请输入申请人姓名', icon: 'none' })
        return
      }
      if (!this.formData.originalDate) {
        this.$uni.showToast({ title: '请选择原排班日期', icon: 'none' })
        return
      }
      if (!this.formData.newDate) {
        this.$uni.showToast({ title: '请选择新排班日期', icon: 'none' })
        return
      }
      if (!this.formData.reason) {
        this.$uni.showToast({ title: '请输入调班原因', icon: 'none' })
        return
      }
      
      this.$uni.request({
        url: 'http://localhost:8080/system/schedulingChange',
        method: 'POST',
        data: this.formData,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            this.$uni.showToast({ title: '提交成功', icon: 'success' })
            this.formData = {
              applicantName: '',
              originalDate: '',
              originalTime: '',
              newDate: '',
              newTime: '',
              reason: ''
            }
            this.getApplicationList()
          } else {
            this.$uni.showToast({ title: '提交失败', icon: 'none' })
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('提交调班申请失败:', error)
        }
      })
    },
    getApplicationList() {
      // 直接使用模拟数据
      this.applicationList = [
        {
          id: 1,
          applicantName: '张医生',
          originalDate: '2024-01-30',
          originalTime: '上午',
          newDate: '2024-01-31',
          newTime: '下午',
          status: '0',
          reason: '个人原因需要调班'
        },
        {
          id: 2,
          applicantName: '李医生',
          originalDate: '2024-02-01',
          originalTime: '下午',
          newDate: '2024-02-02',
          newTime: '上午',
          status: '1',
          reason: '家中有事需要调班'
        },
        {
          id: 3,
          applicantName: '王医生',
          originalDate: '2024-02-03',
          originalTime: '晚上',
          newDate: '2024-02-04',
          newTime: '晚上',
          status: '2',
          reason: '身体不适需要调班'
        }
      ]
      console.log('使用模拟数据加载调班申请列表')
    },
    getStatusClass(status) {
      switch (status) {
        case '0': return 'status-pending'
        case '1': return 'status-approved'
        case '2': return 'status-rejected'
        default: return ''
      }
    },
    getStatusText(status) {
      switch (status) {
        case '0': return '待审批'
        case '1': return '已批准'
        case '2': return '已拒绝'
        default: return status
      }
    }
  }
}
</script>

<style scoped>
.scheduling-change-container {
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

.card {
  background: white;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
  overflow: hidden;
}

.mt-20 {
  margin-top: 20px;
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

.form-item input,
.form-item textarea {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
}

.form-item textarea {
  min-height: 80px;
  resize: vertical;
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

.table-container {
  padding: 20px;
  overflow-x: auto;
}

.application-table {
  width: 100%;
  border-collapse: collapse;
}

.application-table th,
.application-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.application-table th {
  background-color: #f8f9fa;
  font-weight: 500;
  font-size: 14px;
  color: #333;
}

.application-table td {
  font-size: 14px;
  color: #666;
}

.status-tag {
  display: inline-block;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.status-pending {
  background-color: #f0f5ff;
  color: #1890ff;
}

.status-approved {
  background-color: #e6f7ee;
  color: #52c41a;
}

.status-rejected {
  background-color: #fff1f0;
  color: #ff4d4f;
}

.empty-state {
  padding: 40px 0;
  text-align: center;
  color: #999;
  font-size: 14px;
}
</style>