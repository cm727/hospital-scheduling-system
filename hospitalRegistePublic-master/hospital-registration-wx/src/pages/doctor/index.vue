<template>
  <div class="doctor-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>医生管理</h1>
    </div>
    <div class="content">
      <div class="card">
        <div class="card-header">
          <span>医生管理</span>
          <button class="btn btn-primary" @click="addDoctor">新增医生</button>
        </div>
        <div class="search-form">
          <div class="form-item">
            <label>医生姓名</label>
            <input type="text" v-model="searchForm.name" placeholder="请输入医生姓名">
          </div>
          <div class="form-item">
            <label>科室</label>
            <select v-model="searchForm.department" placeholder="请选择科室">
              <option value="">请选择科室</option>
              <option v-for="dept in deptList" :key="dept.deptId" :value="dept.deptId">
                {{ dept.deptName }}
              </option>
            </select>
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="searchDoctor">查询</button>
            <button class="btn btn-default" @click="resetForm">重置</button>
          </div>
        </div>
      </div>
      
      <div class="card mt-20">
        <div class="card-header">
          <span>医生列表</span>
        </div>
        <div class="table-container">
          <table class="doctor-table">
            <thead>
              <tr>
                <th>医生ID</th>
                <th>医生姓名</th>
                <th>科室</th>
                <th>职称</th>
                <th>专长</th>
                <th>状态</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in doctorList" :key="item.doctorId">
                <td>{{ item.doctorId }}</td>
                <td>{{ item.doctorName }}</td>
                <td>{{ getDeptName(item.deptId) }}</td>
                <td>{{ item.title }}</td>
                <td>{{ item.specialty }}</td>
                <td>
                  <span class="status-tag" :class="item.status === '0' ? 'status-normal' : 'status-disabled'">
                    {{ item.status === '0' ? '正常' : '停用' }}
                  </span>
                </td>
                <td>
                  <button class="btn btn-sm btn-primary" @click="editDoctor(item)">编辑</button>
                  <button class="btn btn-sm btn-danger" @click="deleteDoctor(item.doctorId)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <div v-if="doctorList.length === 0" class="empty-state">
            <p>暂无医生信息</p>
          </div>
        </div>
      </div>
      
      <!-- 新增/编辑医生对话框 -->
      <div v-if="dialogVisible" class="dialog-overlay">
        <div class="dialog-content">
          <div class="dialog-header">
            <h3>{{ dialogTitle }}</h3>
            <button class="dialog-close" @click="dialogVisible = false">×</button>
          </div>
          <div class="dialog-body">
            <div class="form-item">
              <label>医生姓名</label>
              <input type="text" v-model="formData.name" placeholder="请输入医生姓名">
            </div>
            <div class="form-item">
              <label>科室</label>
              <select v-model="formData.department" placeholder="请选择科室">
                <option value="">请选择科室</option>
                <option v-for="dept in deptList" :key="dept.deptId" :value="dept.deptId">
                  {{ dept.deptName }}
                </option>
              </select>
            </div>
            <div class="form-item">
              <label>职称</label>
              <input type="text" v-model="formData.title" placeholder="请输入职称">
            </div>
            <div class="form-item">
              <label>专长</label>
              <textarea v-model="formData.specialty" placeholder="请输入专长" rows="3"></textarea>
            </div>
            <div class="form-item">
              <label>状态</label>
              <select v-model="formData.status">
                <option value="0">正常</option>
                <option value="1">停用</option>
              </select>
            </div>
            <div class="form-item">
              <label>备注</label>
              <textarea v-model="formData.remark" placeholder="请输入备注" rows="2"></textarea>
            </div>
          </div>
          <div class="dialog-footer">
            <button class="btn btn-default" @click="dialogVisible = false">取消</button>
            <button class="btn btn-primary" @click="saveDoctor">保存</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Doctor',
  data() {
    return {
      searchForm: {
        name: '',
        department: ''
      },
      doctorList: [],
      deptList: [],
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        id: null,
        name: '',
        department: null,
        title: '',
        specialty: '',
        status: '0',
        remark: ''
      }
    }
  },
  mounted() {
    this.getDeptList()
    this.getDoctorList()
  },
  methods: {
    goBack() {
      uni.navigateBack()
    },
    // 获取科室列表
    getDeptList() {
      uni.request({
        url: 'http://localhost:8080/system/dept/list',
        method: 'GET',
        header: {
          'Content-Type': 'application/json',
          'Authorization': uni.getStorageSync('token') || ''
        },
        success: (response) => {
          if (response.data && response.data.rows) {
            this.deptList = response.data.rows
          } else {
            this.deptList = []
          }
        },
        fail: (error) => {
          this.deptList = []
          console.error('获取科室列表失败:', error)
        }
      })
    },
    // 获取医生列表
    getDoctorList() {
      const params = {}
      if (this.searchForm.name) {
        params.doctorName = this.searchForm.name
      }
      if (this.searchForm.department) {
        params.deptId = this.searchForm.department
      }
      
      uni.request({
        url: 'http://localhost:8080/system/doctor/list',
        method: 'GET',
        data: params,
        header: {
          'Content-Type': 'application/json',
          'Authorization': uni.getStorageSync('token') || ''
        },
        success: (response) => {
          if (response.data && response.data.rows) {
            this.doctorList = response.data.rows
          } else {
            this.doctorList = []
          }
        },
        fail: (error) => {
          uni.showToast({ title: '获取医生列表失败', icon: 'none' })
          console.error('获取医生列表失败:', error)
        }
      })
    },
    searchDoctor() {
      this.getDoctorList()
    },
    resetForm() {
      this.searchForm = {
        name: '',
        department: ''
      }
      this.getDoctorList()
    },
    addDoctor() {
      this.dialogTitle = '新增医生'
      this.formData = {
        id: null,
        name: '',
        department: null,
        title: '',
        specialty: '',
        status: '0',
        remark: ''
      }
      this.dialogVisible = true
    },
    editDoctor(row) {
      this.dialogTitle = '编辑医生'
      this.formData = {
        id: row.doctorId,
        name: row.doctorName,
        department: row.deptId,
        title: row.title,
        specialty: row.specialty,
        status: row.status,
        remark: row.remark || ''
      }
      this.dialogVisible = true
    },
    saveDoctor() {
      if (!this.formData.name) {
        uni.showToast({ title: '请输入医生姓名', icon: 'none' })
        return
      }
      if (!this.formData.department) {
        uni.showToast({ title: '请选择科室', icon: 'none' })
        return
      }
      if (!this.formData.title) {
        uni.showToast({ title: '请输入职称', icon: 'none' })
        return
      }
      if (!this.formData.specialty) {
        uni.showToast({ title: '请输入专长', icon: 'none' })
        return
      }
      
      const doctorData = {
        doctorId: this.formData.id,
        doctorName: this.formData.name,
        deptId: Number(this.formData.department),
        title: this.formData.title,
        specialty: this.formData.specialty,
        status: this.formData.status,
        remark: this.formData.remark
      }
      
      const url = this.formData.id ? 'http://localhost:8080/system/doctor' : 'http://localhost:8080/system/doctor'
      const method = this.formData.id ? 'PUT' : 'POST'
      
      uni.request({
        url: url,
        method: method,
        data: doctorData,
        header: {
          'Content-Type': 'application/json',
          'Authorization': uni.getStorageSync('token') || ''
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            uni.showToast({ title: '保存成功', icon: 'success' })
            this.dialogVisible = false
            this.getDoctorList()
          } else {
            uni.showToast({ title: '保存失败', icon: 'none' })
          }
        },
        fail: (error) => {
          uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('保存医生失败:', error)
        }
      })
    },
    deleteDoctor(id) {
      uni.showModal({
        title: '提示',
        content: '确定要删除该医生吗？',
        success: (res) => {
          if (res.confirm) {
            uni.request({
              url: `http://localhost:8080/system/doctor/${id}`,
              method: 'DELETE',
              header: {
                'Content-Type': 'application/json',
                'Authorization': uni.getStorageSync('token') || ''
              },
              success: (response) => {
                if (response.data && response.data.code === 200) {
                  uni.showToast({ title: '删除成功', icon: 'success' })
                  this.getDoctorList()
                } else {
                  uni.showToast({ title: '删除失败', icon: 'none' })
                }
              },
              fail: (error) => {
                uni.showToast({ title: '操作失败', icon: 'none' })
                console.error('删除医生失败:', error)
              }
            })
          }
        }
      })
    },
    getDeptName(deptId) {
      const dept = this.deptList.find(item => item.deptId === deptId)
      return dept ? dept.deptName : ''
    }
  }
}
</script>

<style scoped>
.doctor-container {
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
.form-item select,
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

.doctor-table {
  width: 100%;
  border-collapse: collapse;
}

.doctor-table th,
.doctor-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.doctor-table th {
  background-color: #f8f9fa;
  font-weight: 500;
  font-size: 14px;
  color: #333;
}

.doctor-table td {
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

.status-normal {
  background-color: #e6f7ee;
  color: #52c41a;
}

.status-disabled {
  background-color: #fff1f0;
  color: #ff4d4f;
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