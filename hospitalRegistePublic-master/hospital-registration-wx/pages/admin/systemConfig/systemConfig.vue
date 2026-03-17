<template>
  <div class="page-container">
    <div class="section">
      <div class="section-title">系统配置</div>
      <div class="config-tabs">
        <div 
          v-for="tab in configTabs" 
          :key="tab.value"
          class="config-tab"
          :class="{ active: currentTab === tab.value }"
          @click="switchTab(tab.value)"
        >
          {{ tab.label }}
        </div>
      </div>
    </div>
    
    <!-- 基础配置 -->
    <div v-if="currentTab === 'basic'" class="section">
      <div class="section-title">基础配置</div>
      <div class="config-form">
        <div class="form-item">
          <label class="form-label">系统名称：</label>
          <input type="text" v-model="configData.systemName" class="form-input" />
        </div>
        <div class="form-item">
          <label class="form-label">系统版本：</label>
          <input type="text" v-model="configData.systemVersion" class="form-input" disabled />
        </div>
        <div class="form-item">
          <label class="form-label">联系电话：</label>
          <input type="text" v-model="configData.contactPhone" class="form-input" />
        </div>
        <div class="form-item">
          <label class="form-label">系统通知：</label>
          <textarea v-model="configData.systemNotice" placeholder="请输入系统通知" class="form-textarea"></textarea>
        </div>
        <button class="save-btn" @click="saveConfig">保存配置</button>
      </div>
    </div>
    
    <!-- 排班配置 -->
    <div v-if="currentTab === 'schedule'" class="section">
      <div class="section-title">排班配置</div>
      <div class="config-form">
        <div class="form-item">
          <label class="form-label">默认班次数量：</label>
          <input type="number" v-model="configData.defaultShiftCount" class="form-input" min="1" max="10" />
        </div>
        <div class="form-item">
          <label class="form-label">排班周期：</label>
          <select v-model="configData.scheduleCycle" class="form-select">
            <option value="week">每周</option>
            <option value="month">每月</option>
            <option value="custom">自定义</option>
          </select>
        </div>
        <div class="form-item">
          <label class="form-label">调班申请截止时间：</label>
          <input type="time" v-model="configData.shiftRequestDeadline" class="form-input" />
        </div>
        <div class="form-item">
          <label class="form-label">自动排班规则：</label>
          <textarea v-model="configData.autoScheduleRules" placeholder="请输入自动排班规则" class="form-textarea"></textarea>
        </div>
        <button class="save-btn" @click="saveConfig">保存配置</button>
      </div>
    </div>
    
    <!-- 权限配置 -->
    <div v-if="currentTab === 'permission'" class="section">
      <div class="section-title">权限配置</div>
      <div class="permission-list">
        <div class="permission-item">
          <div class="permission-header">
            <div class="permission-role">医院职工</div>
            <div class="permission-desc">基础操作权限</div>
          </div>
          <div class="permission-body">
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.staff.viewPersonalSchedule" id="staff-view-personal" />
              <label for="staff-view-personal">查看个人排班</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.staff.viewDepartmentSchedule" id="staff-view-department" />
              <label for="staff-view-department">查看科室排班</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.staff.submitShiftRequest" id="staff-submit-shift" />
              <label for="staff-submit-shift">提交调班申请</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.staff.feedbackScheduleIssue" id="staff-feedback" />
              <label for="staff-feedback">反馈排班问题</label>
            </div>
          </div>
        </div>
        
        <div class="permission-item">
          <div class="permission-header">
            <div class="permission-role">科室主任</div>
            <div class="permission-desc">科室管理权限</div>
          </div>
          <div class="permission-body">
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.viewPersonalSchedule" id="director-view-personal" />
              <label for="director-view-personal">查看个人排班</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.viewDepartmentSchedule" id="director-view-department" />
              <label for="director-view-department">查看科室排班</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.scheduleStatistics" id="director-statistics" />
              <label for="director-statistics">排班统计分析</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.exportSchedule" id="director-export" />
              <label for="director-export">导出排班表</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.approveShiftRequest" id="director-approve" />
              <label for="director-approve">审核调班申请</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.customShift" id="director-custom-shift" />
              <label for="director-custom-shift">自定义班次</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.createSchedulePlan" id="director-create-plan" />
              <label for="director-create-plan">创建排班计划</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.director.editSchedulePlan" id="director-edit-plan" />
              <label for="director-edit-plan">编辑排班计划</label>
            </div>
          </div>
        </div>
        
        <div class="permission-item">
          <div class="permission-header">
            <div class="permission-role">管理员</div>
            <div class="permission-desc">系统管理权限</div>
          </div>
          <div class="permission-body">
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.admin.viewHospitalSchedule" id="admin-view-hospital" />
              <label for="admin-view-hospital">查看全院排班</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.admin.handleDepartmentCoordination" id="admin-coordination" />
              <label for="admin-coordination">处理科室协调</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.admin.queryOperationLog" id="admin-query-log" />
              <label for="admin-query-log">查询操作日志</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.admin.systemUserManagement" id="admin-user-management" />
              <label for="admin-user-management">系统用户管理</label>
            </div>
            <div class="permission-checkbox">
              <input type="checkbox" v-model="permissionData.admin.systemConfiguration" id="admin-system-config" />
              <label for="admin-system-config">系统配置</label>
            </div>
          </div>
        </div>
        
        <button class="save-btn" @click="savePermission">保存权限配置</button>
      </div>
    </div>
    
    <!-- 数据管理 -->
    <div v-if="currentTab === 'data'" class="section">
      <div class="section-title">数据管理</div>
      <div class="data-actions">
        <div class="action-item">
          <div class="action-title">数据备份</div>
          <div class="action-desc">定期备份系统数据，防止数据丢失</div>
          <button class="action-btn" @click="backupData">立即备份</button>
        </div>
        <div class="action-item">
          <div class="action-title">数据恢复</div>
          <div class="action-desc">从备份中恢复系统数据</div>
          <button class="action-btn" @click="restoreData">恢复数据</button>
        </div>
        <div class="action-item">
          <div class="action-title">数据清理</div>
          <div class="action-desc">清理系统垃圾数据，优化系统性能</div>
          <button class="action-btn danger" @click="cleanData">清理数据</button>
        </div>
        <div class="action-item">
          <div class="action-title">日志清理</div>
          <div class="action-desc">清理系统操作日志，节省存储空间</div>
          <button class="action-btn" @click="cleanLogs">清理日志</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'SystemConfigPage',
  data() {
    return {
      currentTab: 'basic',
      configTabs: [
        { label: '基础配置', value: 'basic' },
        { label: '排班配置', value: 'schedule' },
        { label: '权限配置', value: 'permission' },
        { label: '数据管理', value: 'data' }
      ],
      configData: {
        systemName: '医院排班系统',
        systemVersion: '1.0.0',
        contactPhone: '13800138000',
        systemNotice: '欢迎使用医院排班系统',
        defaultShiftCount: 4,
        scheduleCycle: 'week',
        shiftRequestDeadline: '18:00',
        autoScheduleRules: '1. 确保每个班次至少有一名医生\n2. 避免连续安排夜班\n3. 考虑医生特长和偏好'
      },
      permissionData: {
        staff: {
          viewPersonalSchedule: true,
          viewDepartmentSchedule: true,
          submitShiftRequest: true,
          feedbackScheduleIssue: true
        },
        director: {
          viewPersonalSchedule: true,
          viewDepartmentSchedule: true,
          scheduleStatistics: true,
          exportSchedule: true,
          approveShiftRequest: true,
          customShift: true,
          createSchedulePlan: true,
          editSchedulePlan: true
        },
        admin: {
          viewHospitalSchedule: true,
          handleDepartmentCoordination: true,
          queryOperationLog: true,
          systemUserManagement: true,
          systemConfiguration: true
        }
      }
    }
  },
  methods: {
    switchTab(tab) {
      this.currentTab = tab
    },
    
    saveConfig() {
      // 保存系统配置
      uni.showLoading({ title: '保存中...' })
      setTimeout(() => {
        uni.hideLoading()
        uni.showToast({ title: '配置保存成功', icon: 'success' })
      }, 1000)
    },
    
    savePermission() {
      // 保存权限配置
      uni.showLoading({ title: '保存中...' })
      setTimeout(() => {
        uni.hideLoading()
        uni.showToast({ title: '权限配置保存成功', icon: 'success' })
      }, 1000)
    },
    
    backupData() {
      // 备份数据
      uni.showLoading({ title: '备份中...' })
      setTimeout(() => {
        uni.hideLoading()
        uni.showToast({ title: '数据备份成功', icon: 'success' })
      }, 1000)
    },
    
    restoreData() {
      // 恢复数据
      uni.showModal({
        title: '确认恢复',
        content: '确定要恢复数据吗？这将覆盖当前数据！',
        success: (res) => {
          if (res.confirm) {
            uni.showLoading({ title: '恢复中...' })
            setTimeout(() => {
              uni.hideLoading()
              uni.showToast({ title: '数据恢复成功', icon: 'success' })
            }, 1000)
          }
        }
      })
    },
    
    cleanData() {
      // 清理数据
      uni.showModal({
        title: '确认清理',
        content: '确定要清理系统数据吗？这将删除部分临时数据！',
        success: (res) => {
          if (res.confirm) {
            uni.showLoading({ title: '清理中...' })
            setTimeout(() => {
              uni.hideLoading()
              uni.showToast({ title: '数据清理成功', icon: 'success' })
            }, 1000)
          }
        }
      })
    },
    
    cleanLogs() {
      // 清理日志
      uni.showModal({
        title: '确认清理',
        content: '确定要清理系统日志吗？',
        success: (res) => {
          if (res.confirm) {
            uni.showLoading({ title: '清理中...' })
            setTimeout(() => {
              uni.hideLoading()
              uni.showToast({ title: '日志清理成功', icon: 'success' })
            }, 1000)
          }
        }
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

.config-tabs {
  display: flex;
  gap: 12px;
  overflow-x: auto;
  padding-bottom: 8px;
}

.config-tab {
  padding: 8px 16px;
  background-color: #f5f5f5;
  border-radius: 20px;
  font-size: 14px;
  color: #666;
  white-space: nowrap;
  cursor: pointer;
  transition: all 0.3s;
}

.config-tab.active {
  background-color: #1976D2;
  color: white;
}

.config-form {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.form-item {
  display: flex;
  align-items: center;
  gap: 16px;
}

.form-label {
  font-size: 14px;
  color: #333;
  flex-shrink: 0;
  width: 100px;
}

.form-input {
  flex: 1;
  padding: 10px 16px;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  font-size: 14px;
  color: #333;
}

.form-textarea {
  flex: 1;
  padding: 12px 16px;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  font-size: 14px;
  color: #333;
  min-height: 100px;
  resize: vertical;
}

.form-select {
  flex: 1;
  padding: 10px 16px;
  border: 1px solid #e0e0e0;
  border-radius: 6px;
  font-size: 14px;
  color: #333;
  background-color: white;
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
  margin-top: 16px;
}

.save-btn:hover {
  background-color: #1565C0;
}

.permission-list {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.permission-item {
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  overflow: hidden;
}

.permission-header {
  background-color: #f5f5f5;
  padding: 12px 16px;
  border-bottom: 1px solid #e0e0e0;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.permission-role {
  font-size: 15px;
  font-weight: 500;
  color: #333;
}

.permission-desc {
  font-size: 13px;
  color: #666;
}

.permission-body {
  padding: 16px;
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.permission-checkbox {
  display: flex;
  align-items: center;
  gap: 8px;
}

.permission-checkbox input[type="checkbox"] {
  width: 16px;
  height: 16px;
}

.permission-checkbox label {
  font-size: 14px;
  color: #333;
  cursor: pointer;
}

.data-actions {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.action-item {
  border: 1px solid #e0e0e0;
  border-radius: 8px;
  padding: 16px;
  background-color: #FAFAFA;
}

.action-title {
  font-size: 15px;
  font-weight: 500;
  color: #333;
  margin-bottom: 4px;
}

.action-desc {
  font-size: 13px;
  color: #666;
  margin-bottom: 12px;
}

.action-btn {
  background-color: #2196F3;
  color: white;
  border: none;
  border-radius: 6px;
  padding: 8px 16px;
  font-size: 14px;
  font-weight: 500;
  cursor: pointer;
  transition: background-color 0.3s;
}

.action-btn:hover {
  background-color: #1976D2;
}

.action-btn.danger {
  background-color: #F44336;
}

.action-btn.danger:hover {
  background-color: #D32F2F;
}
</style>