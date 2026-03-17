<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">排班问题反馈</div>
      <form class="feedback-form">
        <div class="form-item">
          <label class="form-label">问题类型</label>
          <div class="form-control">
            <select v-model="formData.issueType" class="form-select">
              <option value="">请选择问题类型</option>
              <option value="scheduleConflict">排班冲突</option>
              <option value="scheduleError">排班错误</option>
              <option value="scheduleUnreasonable">排班不合理</option>
              <option value="other">其他问题</option>
            </select>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">问题描述</label>
          <div class="form-control">
            <textarea v-model="formData.description" placeholder="请详细描述排班问题" class="form-textarea"></textarea>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">相关日期</label>
          <div class="form-control">
            <input type="text" v-model="formData.relatedDate" placeholder="请选择相关日期" class="form-input" />
            <button type="button" class="select-btn" @click="selectDate">选择</button>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">联系方式</label>
          <div class="form-control">
            <input type="text" v-model="formData.contact" placeholder="请填写联系方式" class="form-input" />
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">附件</label>
          <div class="form-control">
            <div class="upload-area" @click="uploadFile">
              <div class="upload-icon">📎</div>
              <div class="upload-text">点击上传附件</div>
            </div>
            <div v-if="formData.attachment" class="attachment-item">
              <span class="attachment-name">{{ formData.attachment }}</span>
              <button type="button" class="remove-btn" @click="removeAttachment">移除</button>
            </div>
          </div>
        </div>
        
        <button type="button" class="submit-btn" @click="submitFeedback">提交反馈</button>
      </form>
    </div>
  </div>
</template>

<script>
export default {
  name: 'ScheduleFeedbackPage',
  data() {
    return {
      formData: {
        issueType: '',
        description: '',
        relatedDate: '',
        contact: '',
        attachment: ''
      }
    }
  },
  methods: {
    selectDate() {
      // 选择日期
      const now = new Date()
      const date = now.getFullYear() + '-' + 
                  String(now.getMonth() + 1).padStart(2, '0') + '-' + 
                  String(now.getDate()).padStart(2, '0')
      this.formData.relatedDate = date
    },
    
    uploadFile() {
      // 上传附件
      uni.chooseImage({
        count: 1,
        success: (res) => {
          this.formData.attachment = '附件1.png'
          uni.showToast({ title: '上传成功', icon: 'success' })
        }
      })
    },
    
    removeAttachment() {
      // 移除附件
      this.formData.attachment = ''
    },
    
    submitFeedback() {
      // 验证表单
      if (!this.formData.issueType) {
        uni.showToast({ title: '请选择问题类型', icon: 'none' })
        return
      }
      if (!this.formData.description) {
        uni.showToast({ title: '请描述问题', icon: 'none' })
        return
      }
      if (!this.formData.relatedDate) {
        uni.showToast({ title: '请选择相关日期', icon: 'none' })
        return
      }
      if (!this.formData.contact) {
        uni.showToast({ title: '请填写联系方式', icon: 'none' })
        return
      }
      
      // 提交反馈
      uni.showLoading({ title: '提交中...' })
      
      // 模拟API调用
      setTimeout(() => {
        uni.hideLoading()
        uni.showToast({ title: '提交成功', icon: 'success' })
        setTimeout(() => {
          uni.navigateBack()
        }, 1500)
      }, 1000)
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

.feedback-form {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.form-item {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-label {
  font-size: 14px;
  font-weight: 500;
  color: #333;
}

.form-control {
  position: relative;
}

.form-select {
  width: 100%;
  padding: 12px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  font-size: 14px;
  color: #333;
  background-color: white;
}

.form-input {
  width: 100%;
  padding: 12px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  font-size: 14px;
  color: #333;
}

.form-textarea {
  width: 100%;
  padding: 12px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  font-size: 14px;
  color: #333;
  min-height: 120px;
  resize: vertical;
}

.select-btn {
  position: absolute;
  right: 8px;
  top: 50%;
  transform: translateY(-50%);
  background-color: #1976D2;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 12px;
  cursor: pointer;
}

.upload-area {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 30px;
  border: 2px dashed #e0e0e0;
  border-radius: 8px;
  cursor: pointer;
  transition: all 0.3s;
}

.upload-area:hover {
  border-color: #1976D2;
  background-color: #f5f9ff;
}

.upload-icon {
  font-size: 40px;
  margin-bottom: 8px;
}

.upload-text {
  font-size: 14px;
  color: #666;
}

.attachment-item {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px;
  background-color: #f5f5f5;
  border-radius: 8px;
  margin-top: 10px;
}

.attachment-name {
  font-size: 14px;
  color: #333;
  flex: 1;
}

.remove-btn {
  background-color: #f44336;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 4px 8px;
  font-size: 12px;
  cursor: pointer;
}

.submit-btn {
  background-color: #1976D2;
  color: white;
  border: none;
  border-radius: 8px;
  padding: 14px;
  font-size: 16px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
  margin-top: 10px;
}

.submit-btn:hover {
  background-color: #1565C0;
}
</style>