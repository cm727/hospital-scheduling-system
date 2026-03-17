<template>
  <div class="scheduling-feedback-container">
    <div class="header">
      <h1>排班问题反馈</h1>
      <button class="back-btn" @click="goBack">返回</button>
    </div>
    <div class="content">
      <div class="card">
        <div class="card-header">
          <span>反馈信息</span>
        </div>
        <div class="form-container">
          <div class="form-item">
            <label>反馈类型</label>
            <select v-model="feedbackForm.type" class="form-select">
              <option value="">请选择反馈类型</option>
              <option value="schedule_error">排班错误</option>
              <option value="schedule_conflict">排班冲突</option>
              <option value="schedule_suggestion">排班建议</option>
              <option value="other">其他问题</option>
            </select>
          </div>
          <div class="form-item">
            <label>涉及科室</label>
            <input type="text" v-model="feedbackForm.department" placeholder="请输入涉及科室">
          </div>
          <div class="form-item">
            <label>涉及日期</label>
            <input type="date" v-model="feedbackForm.relatedDate">
          </div>
          <div class="form-item">
            <label>问题描述</label>
            <textarea v-model="feedbackForm.description" placeholder="请详细描述您遇到的问题" rows="4"></textarea>
          </div>
          <div class="form-item">
            <label>联系方式</label>
            <input type="text" v-model="feedbackForm.contact" placeholder="请输入您的联系方式">
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="submitFeedback">提交反馈</button>
            <button class="btn btn-default" @click="resetForm">重置</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'SchedulingFeedback',
  data() {
    return {
      feedbackForm: {
        type: '',
        department: '',
        relatedDate: '',
        description: '',
        contact: ''
      }
    }
  },
  methods: {
    goBack() {
      this.$uni.redirectTo({ url: '/index' })
    },
    submitFeedback() {
      // 验证表单
      if (!this.feedbackForm.type) {
        this.$uni.showToast({
          title: '请选择反馈类型',
          icon: 'none'
        })
        return
      }
      if (!this.feedbackForm.description) {
        this.$uni.showToast({
          title: '请描述问题',
          icon: 'none'
        })
        return
      }
      
      // 模拟提交反馈
      console.log('提交反馈:', this.feedbackForm)
      
      this.$uni.showToast({
        title: '反馈提交成功',
        icon: 'success'
      })
      
      // 重置表单
      this.resetForm()
    },
    resetForm() {
      this.feedbackForm = {
        type: '',
        department: '',
        relatedDate: '',
        description: '',
        contact: ''
      }
    }
  }
}
</script>

<style>
.scheduling-feedback-container {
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

.form-container {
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
.form-item textarea,
.form-select {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
}

.form-item textarea {
  resize: none;
}

.form-actions {
  margin-top: 24px;
  display: flex;
  gap: 12px;
}

.btn {
  flex: 1;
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

.btn-default {
  background-color: #f8f9fa;
  color: #333;
  border: 1px solid #ddd;
}
</style>