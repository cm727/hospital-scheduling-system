<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>考勤统计</span>
        </div>
      </template>
      
      <el-tabs v-model="activeTab">
        <el-tab-pane label="全院考勤统计" name="hospital">
          <el-form :inline="true" :model="hospitalForm" class="demo-form-inline">
            <el-form-item label="开始日期">
              <el-date-picker v-model="hospitalForm.startDate" type="date" placeholder="选择开始日期" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
            <el-form-item label="结束日期">
              <el-date-picker v-model="hospitalForm.endDate" type="date" placeholder="选择结束日期" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" @click="generateHospitalReport">生成报表</el-button>
              <el-button type="success" icon="el-icon-download" @click="exportReport">导出Excel</el-button>
            </el-form-item>
          </el-form>
          
          <el-table v-loading="loading" :data="hospitalReportData" border style="width: 100%">
            <el-table-column prop="sectionName" label="科室" width="120"></el-table-column>
            <el-table-column prop="doctorName" label="医生" width="100"></el-table-column>
            <el-table-column prop="totalDays" label="总天数" width="80"></el-table-column>
            <el-table-column prop="normalDays" label="正常" width="80"></el-table-column>
            <el-table-column prop="lateDays" label="迟到" width="80"></el-table-column>
            <el-table-column prop="earlyLeaveDays" label="早退" width="80"></el-table-column>
            <el-table-column prop="absentDays" label="缺勤" width="80"></el-table-column>
            <el-table-column prop="restDays" label="调休" width="80"></el-table-column>
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="科室考勤统计" name="section">
          <el-form :inline="true" :model="sectionForm" class="demo-form-inline">
            <el-form-item label="科室">
              <el-select v-model="sectionForm.sectionId" placeholder="请选择科室">
                <el-option v-for="item in sectionList" :key="item.id" :label="item.sectionName" :value="item.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="开始日期">
              <el-date-picker v-model="sectionForm.startDate" type="date" placeholder="选择开始日期" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
            <el-form-item label="结束日期">
              <el-date-picker v-model="sectionForm.endDate" type="date" placeholder="选择结束日期" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" @click="generateSectionReport">生成报表</el-button>
            </el-form-item>
          </el-form>
          
          <el-table v-loading="loading" :data="sectionReportData" border style="width: 100%">
            <el-table-column prop="doctorName" label="医生" width="100"></el-table-column>
            <el-table-column prop="totalDays" label="总天数" width="80"></el-table-column>
            <el-table-column prop="normalDays" label="正常" width="80"></el-table-column>
            <el-table-column prop="lateDays" label="迟到" width="80"></el-table-column>
            <el-table-column prop="earlyLeaveDays" label="早退" width="80"></el-table-column>
            <el-table-column prop="absentDays" label="缺勤" width="80"></el-table-column>
            <el-table-column prop="restDays" label="调休" width="80"></el-table-column>
          </el-table>
        </el-tab-pane>
        
        <el-tab-pane label="个人考勤统计" name="personal">
          <el-form :inline="true" :model="personalForm" class="demo-form-inline">
            <el-form-item label="医生">
              <el-select v-model="personalForm.doctorId" placeholder="请选择医生">
                <el-option v-for="item in doctorList" :key="item.id" :label="item.doctorName" :value="item.id"></el-option>
              </el-select>
            </el-form-item>
            <el-form-item label="开始日期">
              <el-date-picker v-model="personalForm.startDate" type="date" placeholder="选择开始日期" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
            <el-form-item label="结束日期">
              <el-date-picker v-model="personalForm.endDate" type="date" placeholder="选择结束日期" value-format="YYYY-MM-DD"></el-date-picker>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" icon="el-icon-search" @click="generatePersonalReport">生成报表</el-button>
            </el-form-item>
          </el-form>
          
          <div v-if="personalReportData" class="personal-report">
            <el-card class="personal-summary">
              <el-descriptions :column="4">
                <el-descriptions-item label="科室">{{ personalReportData.sectionName }}</el-descriptions-item>
                <el-descriptions-item label="医生">{{ personalReportData.doctorName }}</el-descriptions-item>
                <el-descriptions-item label="总天数">{{ personalReportData.totalDays }}</el-descriptions-item>
                <el-descriptions-item label="正常天数">{{ personalReportData.normalDays }}</el-descriptions-item>
                <el-descriptions-item label="迟到天数">{{ personalReportData.lateDays }}</el-descriptions-item>
                <el-descriptions-item label="早退天数">{{ personalReportData.earlyLeaveDays }}</el-descriptions-item>
                <el-descriptions-item label="缺勤天数">{{ personalReportData.absentDays }}</el-descriptions-item>
                <el-descriptions-item label="调休天数">{{ personalReportData.restDays }}</el-descriptions-item>
              </el-descriptions>
            </el-card>
            
            <el-card class="personal-details">
              <template #header>
                <span>详细记录</span>
              </template>
              <el-table :data="personalReportData.attendanceDetails" border style="width: 100%">
                <el-table-column prop="date" label="日期" width="120"></el-table-column>
                <el-table-column prop="status" label="状态" width="100">
                  <template slot-scope="scope">
                    <el-tag v-if="scope.row.status === '0'" type="success">正常</el-tag>
                    <el-tag v-else-if="scope.row.status === '1'" type="warning">迟到</el-tag>
                    <el-tag v-else-if="scope.row.status === '2'" type="info">早退</el-tag>
                    <el-tag v-else-if="scope.row.status === '3'" type="danger">缺勤</el-tag>
                    <el-tag v-else-if="scope.row.status === '4'" type="primary">调休</el-tag>
                  </template>
                </el-table-column>
                <el-table-column prop="actualStartTime" label="实际到岗" width="120"></el-table-column>
                <el-table-column prop="actualEndTime" label="实际离岗" width="120"></el-table-column>
                <el-table-column prop="remark" label="备注"></el-table-column>
              </el-table>
            </el-card>
          </div>
        </el-tab-pane>
      </el-tabs>
    </el-card>
  </div>
</template>

<script>
export default {
  data() {
    return {
      // 当前激活的标签
      activeTab: 'hospital',
      // 加载状态
      loading: false,
      // 科室列表
      sectionList: [],
      // 医生列表
      doctorList: [],
      // 全院考勤统计表单
      hospitalForm: {
        startDate: '',
        endDate: ''
      },
      // 科室考勤统计表单
      sectionForm: {
        sectionId: '',
        startDate: '',
        endDate: ''
      },
      // 个人考勤统计表单
      personalForm: {
        doctorId: '',
        startDate: '',
        endDate: ''
      },
      // 全院考勤统计数据
      hospitalReportData: [],
      // 科室考勤统计数据
      sectionReportData: [],
      // 个人考勤统计数据
      personalReportData: null
    }
  },
  created() {
    this.getSections()
    this.getDoctors()
  },
  methods: {
    // 获取科室列表
    getSections() {
      this.$http({
        url: this.$http.adornUrl('/system/section/list'),
        method: 'get'
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.sectionList = data.rows
        }
      })
    },
    
    // 获取医生列表
    getDoctors() {
      this.$http({
        url: this.$http.adornUrl('/system/doctor/list'),
        method: 'get'
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.doctorList = data.rows
        }
      })
    },
    
    // 生成全院考勤报表
    generateHospitalReport() {
      if (!this.hospitalForm.startDate || !this.hospitalForm.endDate) {
        this.$message.error('请选择日期范围')
        return
      }
      
      this.loading = true
      this.$http({
        url: this.$http.adornUrl(`/system/attendanceStatistics/hospital/${this.hospitalForm.startDate}/${this.hospitalForm.endDate}`),
        method: 'get'
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.hospitalReportData = data.data
        } else {
          this.hospitalReportData = []
        }
        this.loading = false
      })
    },
    
    // 生成科室考勤报表
    generateSectionReport() {
      if (!this.sectionForm.sectionId || !this.sectionForm.startDate || !this.sectionForm.endDate) {
        this.$message.error('请选择科室和日期范围')
        return
      }
      
      this.loading = true
      this.$http({
        url: this.$http.adornUrl(`/system/attendanceStatistics/section/${this.sectionForm.sectionId}/${this.sectionForm.startDate}/${this.sectionForm.endDate}`),
        method: 'get'
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.sectionReportData = data.data
        } else {
          this.sectionReportData = []
        }
        this.loading = false
      })
    },
    
    // 生成个人考勤报表
    generatePersonalReport() {
      if (!this.personalForm.doctorId || !this.personalForm.startDate || !this.personalForm.endDate) {
        this.$message.error('请选择医生和日期范围')
        return
      }
      
      this.loading = true
      this.$http({
        url: this.$http.adornUrl(`/system/attendanceStatistics/personal/${this.personalForm.doctorId}/${this.personalForm.startDate}/${this.personalForm.endDate}`),
        method: 'get'
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.personalReportData = data.data
        } else {
          this.personalReportData = null
        }
        this.loading = false
      })
    },
    
    // 导出报表
    exportReport() {
      if (!this.hospitalForm.startDate || !this.hospitalForm.endDate) {
        this.$message.error('请选择日期范围')
        return
      }
      
      this.$http({
        url: this.$http.adornUrl(`/system/attendanceStatistics/export/${this.hospitalForm.startDate}/${this.hospitalForm.endDate}`),
        method: 'get'
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.$message.success('导出成功')
          // 这里可以添加文件下载逻辑
        } else {
          this.$message.error('导出失败')
        }
      })
    }
  }
}
</script>

<style scoped>
.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.personal-report {
  margin-top: 20px;
}

.personal-summary {
  margin-bottom: 20px;
}

.personal-details {
  margin-top: 20px;
}
</style>