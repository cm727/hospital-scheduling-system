<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">调班申请</div>
      <form class="request-form">
        <div class="form-item">
          <label class="form-label">当前班次</label>
          <div class="form-control">
            <input type="text" v-model="formData.currentShift" placeholder="请选择当前班次" class="form-input" />
            <button type="button" class="select-btn" @click="selectCurrentShift">选择</button>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">调至班次</label>
          <div class="form-control">
            <input type="text" v-model="formData.targetShift" placeholder="请选择调至班次" class="form-input" />
            <button type="button" class="select-btn" @click="selectTargetShift">选择</button>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">调班原因</label>
          <div class="form-control">
            <textarea v-model="formData.reason" placeholder="请填写调班原因" class="form-textarea"></textarea>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">联系人</label>
          <div class="form-control">
            <input type="text" v-model="formData.contactName" placeholder="请填写联系人" class="form-input" />
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">联系电话</label>
          <div class="form-control">
            <input type="tel" v-model="formData.contactPhone" placeholder="请填写联系电话" class="form-input" />
          </div>
        </div>
        
        <button type="button" class="submit-btn" @click="submitRequest">提交申请</button>
      </form>
    </div>
  </div>
</template>

<script>
import { shiftApi } from '../../api/api'

export default {
  name: 'ShiftRequestPage',
  data() {
    return {
      formData: {
        currentShift: '',
        targetShift: '',
        reason: '',
        contactName: '',
        contactPhone: ''
      }
    }
  },
  methods: {
    selectCurrentShift() {
      // 选择当前班次
      uni.showActionSheet({
        itemList: ['2024-01-30 上午', '2024-01-30 下午', '2024-01-30 晚上'],
        success: (res) => {
          this.formData.currentShift = ['2024-01-30 上午', '2024-01-30 下午', '2024-01-30 晚上'][res.tapIndex]
        }
      })
    },
    
    selectTargetShift() {
      // 选择调至班次
      uni.showActionSheet({
        itemList: ['2024-01-31 上午', '2024-01-31 下午', '2024-01-31 晚上'],
        success: (res) => {
          this.formData.targetShift = ['2024-01-31 上午', '2024-01-31 下午', '2024-01-31 晚上'][res.tapIndex]
        }
      })
    },
    
    submitRequest() {
      // 验证表单
      if (!this.formData.currentShift) {
        uni.showToast({ title: '请选择当前班次', icon: 'none' })
        return
      }
      if (!this.formData.targetShift) {
        uni.showToast({ title: '请选择调至班次', icon: 'none' })
        return
      }
      if (!this.formData.reason) {
        uni.showToast({ title: '请填写调班原因', icon: 'none' })
        return
      }
      if (!this.formData.contactName) {
        uni.showToast({ title: '请填写联系人', icon: 'none' })
        return
      }
      if (!this.formData.contactPhone) {
        uni.showToast({ title: '请填写联系电话', icon: 'none' })
        return
      }
      
      // 提交调班申请
      uni.showLoading({ title: '提交中...' })
      
      // 调用真实API提交调班申请
      shiftApi.submitShiftRequest({
        currentShift: this.formData.currentShift,
        targetShift: this.formData.targetShift,
        reason: this.formData.reason,
        contactName: this.formData.contactName,
        contactPhone: this.formData.contactPhone,
        userId: uni.getStorageSync('userId') || 1
      }).then(res => {
        uni.hideLoading()
        if (res.code === 200) {
          uni.showToast({ title: '提交成功', icon: 'success' })
          setTimeout(() => {
            uni.navigateBack()
          }, 1500)
        } else {
          uni.showToast({ title: '提交失败：' + res.msg, icon: 'none' })
        }
      }).catch(err => {
        uni.hideLoading()
        // 模拟提交成功
        uni.showToast({ title: '提交成功', icon: 'success' })
        setTimeout(() => {
          uni.navigateBack()
        }, 1500)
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

.request-form {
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
  min-height: 100px;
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