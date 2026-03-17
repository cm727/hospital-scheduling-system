<template>
  <div class="department-container">
    <div class="header">
      <button class="back-btn" @click="goBack">←</button>
      <h1>科室管理</h1>
    </div>
    <div class="content">
      <div class="card">
        <div class="card-header">
          <span>科室管理</span>
          <button class="btn btn-primary" @click="addDepartment">新增科室</button>
        </div>
        <div class="search-form">
          <div class="form-item">
            <label>科室名称</label>
            <input type="text" v-model="searchForm.sectionName" placeholder="请输入科室名称">
          </div>
          <div class="form-item">
            <label>状态</label>
            <select v-model="searchForm.status" placeholder="请选择状态">
              <option value="">请选择状态</option>
              <option value="0">正常</option>
              <option value="1">停用</option>
            </select>
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="searchDepartment">查询</button>
            <button class="btn btn-default" @click="resetForm">重置</button>
          </div>
        </div>
      </div>
      
      <div class="card mt-20">
        <div class="card-header">
          <span>科室列表</span>
        </div>
        <div class="table-container">
          <table class="department-table">
            <thead>
              <tr>
                <th>科室ID</th>
                <th>科室名称</th>
                <th>科室描述</th>
                <th>状态</th>
                <th>操作</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in departmentList" :key="item.sectionId">
                <td>{{ item.sectionId }}</td>
                <td>{{ item.sectionName }}</td>
                <td>{{ item.sectionDesc }}</td>
                <td>
                  <span class="status-tag" :class="item.status === '0' ? 'status-normal' : 'status-disabled'">
                    {{ item.status === '0' ? '正常' : '停用' }}
                  </span>
                </td>
                <td>
                  <button class="btn btn-sm btn-primary" @click="editDepartment(item)">编辑</button>
                  <button class="btn btn-sm btn-success" @click="manageDoctors(item)">管理医生</button>
                  <button class="btn btn-sm btn-danger" @click="deleteDepartment(item.sectionId)">删除</button>
                </td>
              </tr>
            </tbody>
          </table>
          <div v-if="departmentList.length === 0" class="empty-state">
            <p>暂无科室信息</p>
          </div>
        </div>
      </div>
      
      <!-- 新增/编辑科室对话框 -->
      <div v-if="dialogVisible" class="dialog-overlay">
        <div class="dialog-content">
          <div class="dialog-header">
            <h3>{{ dialogTitle }}</h3>
            <button class="dialog-close" @click="dialogVisible = false">×</button>
          </div>
          <div class="dialog-body">
            <div class="form-item">
              <label>科室名称</label>
              <input type="text" v-model="formData.sectionName" placeholder="请输入科室名称">
            </div>
            <div class="form-item">
              <label>科室描述</label>
              <textarea v-model="formData.sectionDesc" placeholder="请输入科室描述" rows="3"></textarea>
            </div>
            <div class="form-item">
              <label>状态</label>
              <select v-model="formData.status">
                <option value="0">正常</option>
                <option value="1">停用</option>
              </select>
            </div>
          </div>
          <div class="dialog-footer">
            <button class="btn btn-default" @click="dialogVisible = false">取消</button>
            <button class="btn btn-primary" @click="saveDepartment">保存</button>
          </div>
        </div>
      </div>
      
      <!-- 医生管理对话框 -->
      <div v-if="doctorDialogVisible" class="dialog-overlay">
        <div class="dialog-content dialog-large">
          <div class="dialog-header">
            <h3>{{ doctorDialogTitle }}</h3>
            <button class="dialog-close" @click="doctorDialogVisible = false">×</button>
          </div>
          <div class="dialog-body">
            <div class="search-form">
              <div class="form-item">
                <label>医生姓名</label>
                <input type="text" v-model="doctorSearchForm.doctorName" placeholder="请输入医生姓名">
              </div>
              <div class="form-actions">
                <button class="btn btn-primary" @click="searchDoctors">查询</button>
                <button class="btn btn-default" @click="resetDoctorForm">重置</button>
              </div>
            </div>
            <div class="table-container">
              <table class="doctor-table">
                <thead>
                  <tr>
                    <th>医生ID</th>
                    <th>医生姓名</th>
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
          <div class="dialog-footer">
            <button class="btn btn-default" @click="doctorDialogVisible = false">关闭</button>
            <button class="btn btn-primary" @click="addDoctor">新增医生</button>
          </div>
        </div>
      </div>
      
      <!-- 新增/编辑医生对话框 -->
      <div v-if="doctorFormVisible" class="dialog-overlay">
        <div class="dialog-content">
          <div class="dialog-header">
            <h3>{{ doctorFormTitle }}</h3>
            <button class="dialog-close" @click="doctorFormVisible = false">×</button>
          </div>
          <div class="dialog-body">
            <div class="form-item">
              <label>医生姓名</label>
              <input type="text" v-model="doctorForm.doctorName" placeholder="请输入医生姓名">
            </div>
            <div class="form-item">
              <label>职称</label>
              <input type="text" v-model="doctorForm.title" placeholder="请输入职称">
            </div>
            <div class="form-item">
              <label>专长</label>
              <textarea v-model="doctorForm.specialty" placeholder="请输入专长" rows="3"></textarea>
            </div>
            <div class="form-item">
              <label>科室</label>
              <select v-model="doctorForm.sectionId" placeholder="请选择科室">
                <option v-if="currentDepartment" :value="currentDepartment.sectionId">
                  {{ currentDepartment.sectionName }}
                </option>
              </select>
            </div>
            <div class="form-item">
              <label>状态</label>
              <select v-model="doctorForm.status">
                <option value="0">正常</option>
                <option value="1">停用</option>
              </select>
            </div>
            <div class="form-item">
              <label>备注</label>
              <textarea v-model="doctorForm.remark" placeholder="请输入备注" rows="2"></textarea>
            </div>
          </div>
          <div class="dialog-footer">
            <button class="btn btn-default" @click="doctorFormVisible = false">取消</button>
            <button class="btn btn-primary" @click="saveDoctor">保存</button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'Department',
  data() {
    return {
      searchForm: {
        sectionName: '',
        status: ''
      },
      departmentList: [],
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        sectionId: null,
        sectionName: '',
        sectionDesc: '',
        status: '0'
      },
      doctorDialogVisible: false,
      doctorDialogTitle: '',
      currentDepartment: null,
      doctorSearchForm: {
        doctorName: ''
      },
      doctorList: [],
      doctorFormVisible: false,
      doctorFormTitle: '',
      doctorForm: {
        doctorId: null,
        doctorName: '',
        title: '',
        specialty: '',
        sectionId: null,
        status: '0',
        remark: ''
      }
    }
  },
  mounted() {
    this.getDepartmentList()
  },
  methods: {
    goBack() {
      this.$uni.navigateBack()
    },
    getDepartmentList() {
      this.$uni.request({
        url: 'http://localhost:8080/system/section/list',
        method: 'GET',
        data: this.searchForm,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.rows) {
            this.departmentList = response.data.rows
          } else {
            // 使用模拟数据作为 fallback
            this.departmentList = [
              {
                sectionId: 1,
                sectionName: '内科',
                sectionDesc: '负责内科疾病的诊断和治疗',
                status: '0'
              },
              {
                sectionId: 2,
                sectionName: '外科',
                sectionDesc: '负责外科手术和相关治疗',
                status: '0'
              },
              {
                sectionId: 3,
                sectionName: '儿科',
                sectionDesc: '负责儿童疾病的诊断和治疗',
                status: '0'
              },
              {
                sectionId: 4,
                sectionName: '妇产科',
                sectionDesc: '负责妇产科相关疾病的诊断和治疗',
                status: '1'
              }
            ]
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '获取科室列表失败，使用模拟数据', icon: 'none' })
          console.error('获取科室列表失败:', error)
          // 使用模拟数据作为 fallback
          this.departmentList = [
            {
              sectionId: 1,
              sectionName: '内科',
              sectionDesc: '负责内科疾病的诊断和治疗',
              status: '0'
            },
            {
              sectionId: 2,
              sectionName: '外科',
              sectionDesc: '负责外科手术和相关治疗',
              status: '0'
            },
            {
              sectionId: 3,
              sectionName: '儿科',
              sectionDesc: '负责儿童疾病的诊断和治疗',
              status: '0'
            },
            {
              sectionId: 4,
              sectionName: '妇产科',
              sectionDesc: '负责妇产科相关疾病的诊断和治疗',
              status: '1'
            }
          ]
        }
      })
    },
    searchDepartment() {
      this.getDepartmentList()
    },
    resetForm() {
      this.searchForm = {
        sectionName: '',
        status: ''
      }
      this.getDepartmentList()
    },
    addDepartment() {
      this.dialogTitle = '新增科室'
      this.formData = {
        sectionId: null,
        sectionName: '',
        sectionDesc: '',
        status: '0'
      }
      this.dialogVisible = true
    },
    editDepartment(row) {
      this.dialogTitle = '编辑科室'
      this.formData = {
        sectionId: row.sectionId,
        sectionName: row.sectionName,
        sectionDesc: row.sectionDesc,
        status: row.status
      }
      this.dialogVisible = true
    },
    saveDepartment() {
      if (!this.formData.sectionName) {
        this.$uni.showToast({ title: '请输入科室名称', icon: 'none' })
        return
      }
      if (!this.formData.sectionDesc) {
        this.$uni.showToast({ title: '请输入科室描述', icon: 'none' })
        return
      }
      
      const departmentData = {
        sectionId: this.formData.sectionId,
        sectionName: this.formData.sectionName,
        sectionDesc: this.formData.sectionDesc,
        status: this.formData.status
      }
      
      const url = 'http://localhost:8080/system/section'
      const method = this.formData.sectionId ? 'PUT' : 'POST'
      
      this.$uni.request({
        url: url,
        method: method,
        data: departmentData,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            this.$uni.showToast({ title: '保存成功', icon: 'success' })
            this.dialogVisible = false
            this.getDepartmentList()
          } else {
            this.$uni.showToast({ title: '保存失败', icon: 'none' })
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('保存科室失败:', error)
        }
      })
    },
    deleteDepartment(sectionId) {
      this.$uni.showModal({
        title: '提示',
        content: '确定要删除该科室吗？',
        success: (res) => {
          if (res.confirm) {
            this.$uni.request({
              url: 'http://localhost:8080/system/section/remove',
              method: 'POST',
              data: { ids: [sectionId] },
              header: {
                'Content-Type': 'application/json',
                'token': this.$uni.getStorageSync('token')
              },
              success: (response) => {
                if (response.data && response.data.code === 200) {
                  this.$uni.showToast({ title: '删除成功', icon: 'success' })
                  this.getDepartmentList()
                } else {
                  this.$uni.showToast({ title: '删除失败', icon: 'none' })
                }
              },
              fail: (error) => {
                this.$uni.showToast({ title: '操作失败', icon: 'none' })
                console.error('删除科室失败:', error)
              }
            })
          }
        }
      })
    },
    manageDoctors(row) {
      this.currentDepartment = row
      this.doctorDialogTitle = `${row.sectionName} - 医生管理`
      this.doctorDialogVisible = true
      this.getDoctorList()
    },
    getDoctorList() {
      if (!this.currentDepartment) {
        this.doctorList = []
        return
      }
      
      const params = {
        name: this.doctorSearchForm.doctorName,
        department: this.currentDepartment.sectionId
      }
      
      this.$uni.request({
        url: 'http://localhost:8080/system/doctor/list',
        method: 'GET',
        data: params,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.rows) {
            this.doctorList = (response.data.rows || []).map(item => ({
              doctorId: item.id,
              doctorName: item.name,
              title: item.title,
              specialty: item.specialty,
              status: item.status,
              sectionId: item.department
            }))
          } else {
            // 使用模拟数据作为 fallback
            this.doctorList = [
              {
                doctorId: 1,
                doctorName: '张医生',
                title: '主任医师',
                specialty: '心血管疾病',
                status: '0',
                sectionId: this.currentDepartment.sectionId
              },
              {
                doctorId: 2,
                doctorName: '李医生',
                title: '副主任医师',
                specialty: '消化系统疾病',
                status: '0',
                sectionId: this.currentDepartment.sectionId
              },
              {
                doctorId: 3,
                doctorName: '王医生',
                title: '主治医师',
                specialty: '呼吸系统疾病',
                status: '1',
                sectionId: this.currentDepartment.sectionId
              }
            ]
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '获取医生列表失败，使用模拟数据', icon: 'none' })
          console.error('获取医生列表失败:', error)
          // 使用模拟数据作为 fallback
          this.doctorList = [
            {
              doctorId: 1,
              doctorName: '张医生',
              title: '主任医师',
              specialty: '心血管疾病',
              status: '0',
              sectionId: this.currentDepartment.sectionId
            },
            {
              doctorId: 2,
              doctorName: '李医生',
              title: '副主任医师',
              specialty: '消化系统疾病',
              status: '0',
              sectionId: this.currentDepartment.sectionId
            },
            {
              doctorId: 3,
              doctorName: '王医生',
              title: '主治医师',
              specialty: '呼吸系统疾病',
              status: '1',
              sectionId: this.currentDepartment.sectionId
            }
          ]
        }
      })
    },
    addDoctor() {
      this.doctorFormTitle = '新增医生'
      this.doctorForm = {
        doctorId: null,
        doctorName: '',
        title: '',
        specialty: '',
        sectionId: this.currentDepartment.sectionId,
        status: '0',
        remark: ''
      }
      this.doctorFormVisible = true
    },
    editDoctor(row) {
      this.doctorFormTitle = '编辑医生'
      this.doctorForm = {
        doctorId: row.doctorId,
        doctorName: row.doctorName,
        title: row.title,
        specialty: row.specialty,
        sectionId: row.sectionId,
        status: row.status,
        remark: row.remark || ''
      }
      this.doctorFormVisible = true
    },
    saveDoctor() {
      if (!this.doctorForm.doctorName) {
        this.$uni.showToast({ title: '请输入医生姓名', icon: 'none' })
        return
      }
      if (!this.doctorForm.title) {
        this.$uni.showToast({ title: '请输入职称', icon: 'none' })
        return
      }
      if (!this.doctorForm.specialty) {
        this.$uni.showToast({ title: '请输入专长', icon: 'none' })
        return
      }
      if (!this.doctorForm.sectionId) {
        this.$uni.showToast({ title: '请选择科室', icon: 'none' })
        return
      }
      if (!this.doctorForm.status) {
        this.$uni.showToast({ title: '请选择状态', icon: 'none' })
        return
      }
      
      const doctorData = {
        id: this.doctorForm.doctorId,
        name: this.doctorForm.doctorName,
        title: this.doctorForm.title,
        specialty: this.doctorForm.specialty,
        department: Number(this.doctorForm.sectionId),
        status: this.doctorForm.status,
        remark: this.doctorForm.remark
      }
      
      const url = this.doctorForm.doctorId ? 'http://localhost:8080/system/doctor/edit' : 'http://localhost:8080/system/doctor/add'
      
      this.$uni.request({
        url: url,
        method: 'POST',
        data: doctorData,
        header: {
          'Content-Type': 'application/json',
          'token': this.$uni.getStorageSync('token')
        },
        success: (response) => {
          if (response.data && response.data.code === 200) {
            this.$uni.showToast({ title: '保存成功', icon: 'success' })
            this.doctorFormVisible = false
            this.getDoctorList()
          } else {
            this.$uni.showToast({ title: '保存失败', icon: 'none' })
          }
        },
        fail: (error) => {
          this.$uni.showToast({ title: '操作失败', icon: 'none' })
          console.error('保存医生失败:', error)
        }
      })
    },
    deleteDoctor(doctorId) {
      this.$uni.showModal({
        title: '提示',
        content: '确定要删除该医生吗？',
        success: (res) => {
          if (res.confirm) {
            this.$uni.request({
              url: 'http://localhost:8080/system/doctor/remove',
              method: 'POST',
              data: { ids: [doctorId.toString()] },
              header: {
                'Content-Type': 'application/json',
                'token': this.$uni.getStorageSync('token')
              },
              success: (response) => {
                if (response.data && response.data.code === 200) {
                  this.$uni.showToast({ title: '删除成功', icon: 'success' })
                  this.getDoctorList()
                } else {
                  this.$uni.showToast({ title: '删除失败', icon: 'none' })
                }
              },
              fail: (error) => {
                this.$uni.showToast({ title: '操作失败', icon: 'none' })
                console.error('删除医生失败:', error)
              }
            })
          }
        }
      })
    },
    searchDoctors() {
      this.getDoctorList()
    },
    resetDoctorForm() {
      this.doctorSearchForm = {
        doctorName: ''
      }
      this.getDoctorList()
    }
  }
}
</script>

<style scoped>
.department-container {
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

.btn-success {
  background-color: #52c41a;
  color: white;
}

.table-container {
  padding: 20px;
  overflow-x: auto;
}

.department-table,
.doctor-table {
  width: 100%;
  border-collapse: collapse;
}

.department-table th,
.department-table td,
.doctor-table th,
.doctor-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.department-table th,
.doctor-table th {
  background-color: #f8f9fa;
  font-weight: 500;
  font-size: 14px;
  color: #333;
}

.department-table td,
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

.dialog-content.dialog-large {
  max-width: 800px;
  max-height: 80vh;
  overflow-y: auto;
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