<template>
  <div class="config-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>系统管理</h1>
    </div>
    <div class="content">
      <div class="card">
        <div class="card-header">
          <span>系统配置管理</span>
          <button class="btn btn-primary" @click="addConfig">新增配置</button>
        </div>
        <div class="search-form">
          <div class="form-item">
            <label>配置键</label>
            <input type="text" v-model="searchForm.configKey" placeholder="请输入配置键">
          </div>
          <div class="form-item">
            <label>配置名称</label>
            <input type="text" v-model="searchForm.configName" placeholder="请输入配置名称">
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="searchConfig">查询</button>
            <button class="btn btn-default" @click="resetForm">重置</button>
          </div>
        </div>
      </div>
      
      <div class="card mt-20">
        <div class="card-header">
          <span>配置列表</span>
        </div>
        <div class="table-container">
          <table class="config-table">
            <thead>
              <tr>
                <th>配置ID</th>
                <th>配置名称</th>
                <th>配置键</th>
                <th>配置值</th>
                <th>配置类型</th>
                <th>创建时间</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in configList" :key="item.configId">
                <td>{{ item.configId }}</td>
                <td>{{ item.configName }}</td>
                <td>{{ item.configKey }}</td>
                <td>{{ item.configValue }}</td>
                <td>
                  <span class="type-tag" :class="item.configType === 'Y' ? 'type-system' : 'type-user'">
                    {{ item.configType === 'Y' ? '系统' : '用户' }}
                  </span>
                </td>
                <td>{{ item.createTime }}</td>
                <td>
                  <button class="btn btn-sm btn-primary" @click="editConfig(item)">编辑</button>
                  <button class="btn btn-sm btn-danger" @click="deleteConfig(item.configId)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <div v-if="configList.length === 0" class="empty-state">
            <p>暂无配置信息</p>
          </div>
        </div>
      </div>
      
      <!-- 新增/编辑配置对话框 -->
      <div v-if="dialogVisible" class="dialog-overlay">
        <div class="dialog-content">
          <div class="dialog-header">
            <h3>{{ dialogTitle }}</h3>
            <button class="dialog-close" @click="dialogVisible = false">×</button>
          </div>
          <div class="dialog-body">
            <div class="form-item">
              <label>配置名称</label>
              <input type="text" v-model="formData.configName" placeholder="请输入配置名称">
            </div>
            <div class="form-item">
              <label>配置键</label>
              <input type="text" v-model="formData.configKey" placeholder="请输入配置键">
            </div>
            <div class="form-item">
              <label>配置值</label>
              <textarea v-model="formData.configValue" placeholder="请输入配置值" rows="3"></textarea>
            </div>
            <div class="form-item">
              <label>配置类型</label>
              <select v-model="formData.configType">
                <option value="Y">系统</option>
                <option value="N">用户</option>
              </select>
            </div>
            <div class="form-item">
              <label>备注</label>
              <textarea v-model="formData.remark" placeholder="请输入备注" rows="2"></textarea>
            </div>
          </div>
          <div class="dialog-footer">
            <button class="btn btn-default" @click="dialogVisible = false">取消</button>
            <button class="btn btn-primary" @click="saveConfig">保存</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Config',
  data() {
    return {
      searchForm: {
        configKey: '',
        configName: ''
      },
      configList: [],
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        configId: null,
        configName: '',
        configKey: '',
        configValue: '',
        configType: 'N',
        remark: ''
      }
    }
  },
  mounted() {
    this.getConfigList()
  },
  methods: {
    goBack() {
      this.$uni.navigateBack()
    },
    getConfigList() {
      this.$uni.request({
        url: 'http://localhost:8080/system/config/list',
        method: 'GET',
        data: this.searchForm,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.rows) {
            this.configList = response.data.rows
          } else {
            // 使用模拟数据作为 fallback
            this.configList = [
              {
                configId: 1,
                configName: '系统名称',
                configKey: 'system.name',
                configValue: '医院排班管理系统',
                configType: 'Y',
                createTime: '2024-01-01 00:00:00',
                remark: '系统名称配置'
              },
              {
                configId: 2,
                configKey: 'system.version',
                configName: '系统版本',
                configValue: '1.0.0',
                configType: 'Y',
                createTime: '2024-01-01 00:00:00',
                remark: '系统版本配置'
              },
              {
                configId: 3,
                configKey: 'scheduling.maxHours',
                configName: '最大工作时长',
                configValue: '8',
                configType: 'N',
                createTime: '2024-01-02 10:00:00',
                remark: '每日最大工作时长（小时）'
              }
            ]
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '获取配置列表失败，使用模拟数据', icon: 'none' })
          console.error('获取配置列表失败:', error)
          // 使用模拟数据作为 fallback
          this.configList = [
            {
              configId: 1,
              configName: '系统名称',
              configKey: 'system.name',
              configValue: '医院排班管理系统',
              configType: 'Y',
              createTime: '2024-01-01 00:00:00',
              remark: '系统名称配置'
            },
            {
              configId: 2,
              configKey: 'system.version',
              configName: '系统版本',
              configValue: '1.0.0',
              configType: 'Y',
              createTime: '2024-01-01 00:00:00',
              remark: '系统版本配置'
            },
            {
              configId: 3,
              configKey: 'scheduling.maxHours',
              configName: '最大工作时长',
              configValue: '8',
              configType: 'N',
              createTime: '2024-01-02 10:00:00',
              remark: '每日最大工作时长（小时）'
            }
          ]
        }
      })
    },
    searchConfig() {
      this.getConfigList()
    },
    resetForm() {
      this.searchForm = {
        configKey: '',
        configName: ''
      }
      this.getConfigList()
    },
    addConfig() {
      this.dialogTitle = '新增配置'
      this.formData = {
        configId: null,
        configName: '',
        configKey: '',
        configValue: '',
        configType: 'N',
        remark: ''
      }
      this.dialogVisible = true
    },
    editConfig(row) {
      this.dialogTitle = '编辑配置'
      this.formData = {
        configId: row.configId,
        configName: row.configName,
        configKey: row.configKey,
        configValue: row.configValue,
        configType: row.configType,
        remark: row.remark || ''
      }
      this.dialogVisible = true
    },
    saveConfig() {
      if (!this.formData.configName) {
        this.$uni.showToast({ title: '请输入配置名称', icon: 'none' })
        return
      }
      if (!this.formData.configKey) {
        this.$uni.showToast({ title: '请输入配置键', icon: 'none' })
        return
      }
      if (!this.formData.configValue) {
        this.$uni.showToast({ title: '请输入配置值', icon: 'none' })
        return
      }
      if (!this.formData.configType) {
        this.$uni.showToast({ title: '请选择配置类型', icon: 'none' })
        return
      }
      
      const url = this.formData.configId ? 'http://localhost:8080/system/config' : 'http://localhost:8080/system/config'
      const method = this.formData.configId ? 'PUT' : 'POST'
      
      this.$uni.request({
        url: url,
        method: method,
        data: this.formData,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            this.$uni.showToast({ title: '保存成功', icon: 'success' })
            this.dialogVisible = false
            this.getConfigList()
          } else {
            this.$uni.showToast({ title: '保存失败', icon: 'none' })
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('保存配置失败:', error)
        }
      })
    },
    deleteConfig(configId) {
      this.$uni.showModal({
        title: '提示',
        content: '确定要删除该配置吗？',
        success: (res) => {
          if (res.confirm) {
            this.$uni.request({
              url: `http://localhost:8080/system/config/${configId}`,
              method: 'DELETE',
              header: {
                'Content-Type': 'application/json',
                'token': this.$uni.getStorageSync('token')
              },
              success: (response) => {
                if (response.data && response.data.code === 200) {
                  this.$uni.showToast({ title: '删除成功', icon: 'success' })
                  this.getConfigList()
                } else {
                  this.$uni.showToast({ title: '删除失败', icon: 'none' })
                }
              },
              fail: (error) => {
                this.$uni.showToast({ title: '操作失败', icon: 'none' })
                console.error('删除配置失败:', error)
              }
            })
          }
        }
      })
    }
  }
}
</script>

<style scoped>
.config-container {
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
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-weight: bold;
  color: #333;
}

.search-form {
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
.form-item select {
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
  gap: 12px;
}

.btn {
  padding: 10px 24px;
  border: none;
  border-radius: 4px;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-sm {
  padding: 6px 12px;
  font-size: 12px;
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

.btn-danger {
  background-color: #ff4d4f;
  color: white;
}

.table-container {
  padding: 20px;
  overflow-x: auto;
}

.config-table {
  width: 100%;
  border-collapse: collapse;
}

.config-table th,
.config-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.config-table th {
  background-color: #f8f9fa;
  font-weight: 500;
  font-size: 14px;
  color: #333;
}

.config-table td {
  font-size: 14px;
  color: #666;
}

.type-tag {
  display: inline-block;
  padding: 4px 8px;
  border-radius: 4px;
  font-size: 12px;
  font-weight: 500;
}

.type-system {
  background-color: #e6f7ee;
  color: #52c41a;
}

.type-user {
  background-color: #e6f7ff;
  color: #1890ff;
}

.empty-state {
  padding: 40px 0;
  text-align: center;
  color: #999;
  font-size: 14px;
}

.dialog-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.dialog-content {
  background: white;
  border-radius: 8px;
  width: 90%;
  max-width: 500px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}

.dialog-header {
  padding: 16px;
  border-bottom: 1px solid #e9ecef;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.dialog-header h3 {
  margin: 0;
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

.dialog-close {
  background: none;
  border: none;
  font-size: 20px;
  cursor: pointer;
  color: #999;
}

.dialog-body {
  padding: 20px;
}

.dialog-footer {
  padding: 16px;
  border-top: 1px solid #e9ecef;
  display: flex;
  justify-content: flex-end;
  gap: 12px;
}
</style>