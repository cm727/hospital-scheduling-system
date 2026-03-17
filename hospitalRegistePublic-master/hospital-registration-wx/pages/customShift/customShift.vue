<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">自定义班次</div>
      <form class="shift-form">
        <div class="form-item">
          <label class="form-label">班次名称</label>
          <div class="form-control">
            <input type="text" v-model="formData.name" placeholder="请输入班次名称" class="form-input" />
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">开始时间</label>
          <div class="form-control">
            <input type="time" v-model="formData.startTime" class="form-input" />
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">结束时间</label>
          <div class="form-control">
            <input type="time" v-model="formData.endTime" class="form-input" />
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">班次类型</label>
          <div class="form-control">
            <select v-model="formData.type" class="form-select">
              <option value="">请选择班次类型</option>
              <option value="morning">早班</option>
              <option value="afternoon">中班</option>
              <option value="evening">晚班</option>
              <option value="night">夜班</option>
              <option value="other">其他</option>
            </select>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">班次描述</label>
          <div class="form-control">
            <textarea v-model="formData.description" placeholder="请输入班次描述" class="form-textarea"></textarea>
          </div>
        </div>
        
        <div class="form-item">
          <label class="form-label">适用科室</label>
          <div class="form-control">
            <select v-model="formData.departmentId" class="form-select">
              <option value="">请选择适用科室</option>
              <option value="1">内科</option>
              <option value="2">外科</option>
              <option value="3">儿科</option>
              <option value="4">妇产科</option>
              <option value="5">眼科</option>
            </select>
          </div>
        </div>
        
        <button type="button" class="save-btn" @click="saveShift">保存班次</button>
      </form>
    </div>
    
    <!-- 已定义班次 -->
    <div class="section">
      <div class="section-title">已定义班次</div>
      <div v-if="shifts.length === 0" class="empty">
        <div class="empty-icon">🕒</div>
        <div class="empty-text">暂无自定义班次</div>
      </div>
      <div v-else class="shifts-list">
        <div 
          v-for="shift in shifts" 
          :key="shift.id"
          class="shift-item"
        >
          <div class="shift-header">
            <div class="shift-name">{{ shift.name }}</div>
            <div class="shift-actions">
              <button class="edit-btn" @click="editShift(shift)">编辑</button>
              <button class="delete-btn" @click="deleteShift(shift.id)">删除</button>
            </div>
          </div>
          <div class="shift-body">
            <div class="shift-info">
              <div class="info-label">时间：</div>
              <div class="info-value">{{ shift.startTime }} - {{ shift.endTime }}</div>
            </div>
            <div class="shift-info">
              <div class="info-label">类型：</div>
              <div class="info-value">{{ getShiftTypeLabel(shift.type) }}</div>
            </div>
            <div class="shift-info">
              <div class="info-label">适用科室：</div>
              <div class="info-value">{{ getDepartmentName(shift.departmentId) }}</div>
            </div>
            <div class="shift-info" v-if="shift.description">
              <div class="info-label">描述：</div>
              <div class="info-value">{{ shift.description }}</div>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'CustomShiftPage',
  data() {
    return {
      formData: {
        id: '',
        name: '',
        startTime: '',
        endTime: '',
        type: '',
        description: '',
        departmentId: ''
      },
      shifts: [
        {
          id: 1,
          name: '早班',
          startTime: '08:00',
          endTime: '12:00',
          type: 'morning',
          description: '上午工作班次',
          departmentId: '1'
        },
        {
          id: 2,
          name: '中班',
          startTime: '12:00',
          endTime: '16:00',
          type: 'afternoon',
          description: '下午工作班次',
          departmentId: '1'
        },
        {
          id: 3,
          name: '晚班',
          startTime: '16:00',
          endTime: '20:00',
          type: 'evening',
          description: '傍晚工作班次',
          departmentId: '1'
        },
        {
          id: 4,
          name: '夜班',
          startTime: '20:00',
          endTime: '08:00',
          type: 'night',
          description: '夜间工作班次',
          departmentId: '1'
        }
      ]
    }
  },
  methods: {
    saveShift() {
      // 验证表单
      if (!this.formData.name) {
        uni.showToast({ title: '请输入班次名称', icon: 'none' })
        return
      }
      if (!this.formData.startTime) {
        uni.showToast({ title: '请选择开始时间', icon: 'none' })
        return
      }
      if (!this.formData.endTime) {
        uni.showToast({ title: '请选择结束时间', icon: 'none' })
        return
      }
      if (!this.formData.type) {
        uni.showToast({ title: '请选择班次类型', icon: 'none' })
        return
      }
      if (!this.formData.departmentId) {
        uni.showToast({ title: '请选择适用科室', icon: 'none' })
        return
      }
      
      // 保存班次
      uni.showLoading({ title: '保存中...' })
      setTimeout(() => {
        uni.hideLoading()
        if (this.formData.id) {
          // 编辑现有班次
          this.shifts = this.shifts.map(shift => {
            if (shift.id === this.formData.id) {
              return { ...this.formData }
            }
            return shift
          })
          uni.showToast({ title: '班次更新成功', icon: 'success' })
        } else {
          // 添加新班次
          const newShift = {
            ...this.formData,
            id: Date.now()
          }
          this.shifts.unshift(newShift)
          uni.showToast({ title: '班次创建成功', icon: 'success' })
        }
        // 重置表单
        this.resetForm()
      }, 1000)
    },
    
    editShift(shift) {
      // 编辑班次
      this.formData = { ...shift }
    },
    
    deleteShift(id) {
      // 删除班次
      uni.showModal({
        title: '确认删除',
        content: '确定要删除这个班次吗？',
        success: (res) => {
          if (res.confirm) {
            this.shifts = this.shifts.filter(shift => shift.id !== id)
            uni.showToast({ title: '班次删除成功', icon: 'success' })
          }
        }
      })
    },
    
    resetForm() {
      // 重置表单
      this.formData = {
        id: '',
        name: '',
        startTime: '',
        endTime: '',
        type: '',
        description: '',
        departmentId: ''
      }
    },
    
    getShiftTypeLabel(type) {
      const typeMap = {
        morning: '早班',
        afternoon: '中班',
        evening: '晚班',
        night: '夜班',
        other: '其他'
      }
      return typeMap[type] || type
    },
    
    getDepartmentName(departmentId) {
      const departmentMap = {
        '1': '内科',
        '2': '外科',
        '3': '儿科',
        '4': '妇产科',
        '5': '眼科'
      }
      return departmentMap[departmentId] || '未知科室'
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

.shift-form {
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

.form-select {
  width: 100%;
  padding: 12px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  font-size: 14px;
  color: #333;
  background-color: white;
}

.form-textarea {
  width: 100%;
  padding: 12px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  font-size: 14px;
  color: #333;
  min-height: 80px;
  resize: vertical;
}

.save-btn {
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

.save-btn:hover {
  background-color: #1565C0;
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

.shifts-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.shift-item {
  padding: 16px;
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  background-color: #FAFAFA;
}

.shift-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
}

.shift-name {
  font-size: 15px;
  font-weight: 500;
  color: #333;
}

.shift-actions {
  display: flex;
  gap: 8px;
}

.edit-btn {
  background-color: #2196F3;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 4px 8px;
  font-size: 12px;
  cursor: pointer;
}

.delete-btn {
  background-color: #f44336;
  color: white;
  border: none;
  border-radius: 4px;
  padding: 4px 8px;
  font-size: 12px;
  cursor: pointer;
}

.shift-body {
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.shift-info {
  display: flex;
  align-items: flex-start;
  gap: 8px;
}

.info-label {
  font-size: 13px;
  color: #666;
  flex-shrink: 0;
  width: 60px;
}

.info-value {
  flex: 1;
  font-size: 13px;
  color: #333;
  line-height: 1.4;
}
</style>