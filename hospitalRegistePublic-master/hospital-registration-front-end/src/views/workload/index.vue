<template>
  <div class="app-container">
    <el-card>
      <template #header>
        <div class="card-header">
          <span>工作量管理</span>
          <el-button type="primary" size="small" @click="calculateWorkload">计算工作量</el-button>
        </div>
      </template>
      
      <el-form :inline="true" :model="queryParams" class="demo-form-inline">
        <el-form-item label="科室">
          <el-select id="query-sectionId" name="sectionId" v-model="queryParams.sectionId" placeholder="请选择科室">
            <el-option label="全部" value=""></el-option>
            <el-option v-for="item in sectionList" :key="item.id" :label="item.sectionName" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="医生">
          <el-select id="query-doctorId" name="doctorId" v-model="queryParams.doctorId" placeholder="请选择医生">
            <el-option label="全部" value=""></el-option>
            <el-option v-for="item in doctorList" :key="item.id" :label="item.doctorName" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="月份">
          <el-date-picker id="query-statisticsMonth" name="statisticsMonth" v-model="queryParams.statisticsMonth" type="month" placeholder="选择月份" value-format="YYYY-MM"></el-date-picker>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="getList">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
      
      <el-table v-loading="loading" :data="workloadList" border style="width: 100%">
        <el-table-column prop="id" label="ID" width="80"></el-table-column>
        <el-table-column prop="sectionName" label="科室" width="120"></el-table-column>
        <el-table-column prop="doctorName" label="医生" width="100"></el-table-column>
        <el-table-column prop="statisticsMonth" label="统计月份" width="120"></el-table-column>
        <el-table-column prop="totalWorkload" label="总工作量" width="100"></el-table-column>
        <el-table-column prop="nightShiftCount" label="夜班次数" width="100"></el-table-column>
        <el-table-column prop="nightShiftFee" label="夜班费" width="120" formatter="formatCurrency"></el-table-column>
        <el-table-column prop="totalFee" label="总费用" width="120" formatter="formatCurrency"></el-table-column>
        <el-table-column prop="remark" label="备注"></el-table-column>
        <el-table-column label="操作" width="150" fixed="right">
          <template slot-scope="scope">
            <el-button size="mini" type="primary" @click="editWorkload(scope.row)">编辑</el-button>
            <el-button size="mini" type="danger" @click="deleteWorkload(scope.row.id)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <div class="pagination-container">
        <el-pagination
          :current-page="queryParams.pageNum"
          :page-size="queryParams.pageSize"
          :total="total"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-card>
    
    <!-- 计算工作量对话框 -->
    <el-dialog title="计算工作量" :visible.sync="calculateDialogVisible" width="500px">
      <el-form :model="calculateForm" label-width="100px">
        <el-form-item label="计算类型">
          <el-radio-group id="calculate-type" name="type" v-model="calculateForm.type">
            <el-radio label="1">个人</el-radio>
            <el-radio label="2">科室</el-radio>
            <el-radio label="3">全院</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="医生" v-if="calculateForm.type === '1'">
          <el-select id="calculate-doctorId" name="doctorId" v-model="calculateForm.doctorId" placeholder="请选择医生" style="width: 100%">
            <el-option v-for="item in doctorList" :key="item.id" :label="item.doctorName" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="科室" v-if="calculateForm.type === '2'">
          <el-select id="calculate-sectionId" name="sectionId" v-model="calculateForm.sectionId" placeholder="请选择科室" style="width: 100%">
            <el-option v-for="item in sectionList" :key="item.id" :label="item.sectionName" :value="item.id"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="月份">
          <el-date-picker id="calculate-month" name="month" v-model="calculateForm.month" type="month" placeholder="选择月份" value-format="YYYY-MM" style="width: 100%"></el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="calculateDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="confirmCalculate">确定</el-button>
      </div>
    </el-dialog>
    
    <!-- 编辑工作量对话框 -->
    <el-dialog title="编辑工作量" :visible.sync="editDialogVisible" width="500px">
      <el-form :model="editForm" label-width="100px">
        <el-form-item label="科室">
          <el-input id="edit-sectionName" name="sectionName" v-model="editForm.sectionName" disabled></el-input>
        </el-form-item>
        <el-form-item label="医生">
          <el-input id="edit-doctorName" name="doctorName" v-model="editForm.doctorName" disabled></el-input>
        </el-form-item>
        <el-form-item label="月份">
          <el-input id="edit-statisticsMonth" name="statisticsMonth" v-model="editForm.statisticsMonth" disabled></el-input>
        </el-form-item>
        <el-form-item label="总工作量">
          <el-input id="edit-totalWorkload" name="totalWorkload" v-model.number="editForm.totalWorkload"></el-input>
        </el-form-item>
        <el-form-item label="夜班次数">
          <el-input id="edit-nightShiftCount" name="nightShiftCount" v-model.number="editForm.nightShiftCount"></el-input>
        </el-form-item>
        <el-form-item label="夜班费">
          <el-input id="edit-nightShiftFee" name="nightShiftFee" v-model="editForm.nightShiftFee"></el-input>
        </el-form-item>
        <el-form-item label="总费用">
          <el-input id="edit-totalFee" name="totalFee" v-model="editForm.totalFee"></el-input>
        </el-form-item>
        <el-form-item label="备注">
          <el-input id="edit-remark" name="remark" v-model="editForm.remark" type="textarea"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="editDialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveWorkload">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  data() {
    return {
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        sectionId: '',
        doctorId: '',
        statisticsMonth: ''
      },
      // 工作量列表
      workloadList: [],
      // 科室列表
      sectionList: [],
      // 医生列表
      doctorList: [],
      // 总数
      total: 0,
      // 加载状态
      loading: false,
      // 计算工作量对话框
      calculateDialogVisible: false,
      // 编辑工作量对话框
      editDialogVisible: false,
      // 计算表单
      calculateForm: {
        type: '1',
        doctorId: '',
        sectionId: '',
        month: ''
      },
      // 编辑表单
      editForm: {
        id: '',
        sectionId: '',
        sectionName: '',
        doctorId: '',
        doctorName: '',
        statisticsMonth: '',
        totalWorkload: 0,
        nightShiftCount: 0,
        nightShiftFee: 0,
        totalFee: 0,
        remark: ''
      }
    }
  },
  created() {
    this.getList()
    this.getSections()
    this.getDoctors()
  },
  methods: {
    // 格式化货币
    formatCurrency(row, column, cellValue) {
      return '¥' + cellValue
    },
    
    // 获取工作量列表
    getList() {
      this.loading = true
      this.$http({
        url: this.$http.adornUrl('/system/workload/list'),
        method: 'get',
        params: this.$http.adornParams(this.queryParams)
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.workloadList = data.rows
          this.total = data.total
        } else {
          this.workloadList = []
          this.total = 0
        }
        this.loading = false
      })
    },
    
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
    
    // 计算工作量
    calculateWorkload() {
      this.calculateForm = {
        type: '1',
        doctorId: '',
        sectionId: '',
        month: ''
      }
      this.calculateDialogVisible = true
    },
    
    // 确认计算
    confirmCalculate() {
      if (!this.calculateForm.month) {
        this.$message.error('请选择月份')
        return
      }
      
      if (this.calculateForm.type === '1' && !this.calculateForm.doctorId) {
        this.$message.error('请选择医生')
        return
      }
      
      if (this.calculateForm.type === '2' && !this.calculateForm.sectionId) {
        this.$message.error('请选择科室')
        return
      }
      
      let url = ''
      if (this.calculateForm.type === '1') {
        url = this.$http.adornUrl(`/system/workload/calculate/${this.calculateForm.doctorId}/${this.calculateForm.month}`)
      } else if (this.calculateForm.type === '2') {
        url = this.$http.adornUrl(`/system/workload/calculate-section/${this.calculateForm.sectionId}/${this.calculateForm.month}`)
      } else {
        url = this.$http.adornUrl(`/system/workload/calculate-hospital/${this.calculateForm.month}`)
      }
      
      this.$http({
        url: url,
        method: 'post'
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.$message.success('计算成功')
          this.calculateDialogVisible = false
          this.getList()
        } else {
          this.$message.error(data.msg || '计算失败')
        }
      })
    },
    
    // 编辑工作量
    editWorkload(row) {
      this.editForm = { ...row }
      this.editDialogVisible = true
    },
    
    // 保存工作量
    saveWorkload() {
      this.$http({
        url: this.$http.adornUrl('/system/workload'),
        method: 'put',
        data: this.$http.adornData(this.editForm)
      }).then(({ data }) => {
        if (data && data.code === 200) {
          this.$message.success('保存成功')
          this.editDialogVisible = false
          this.getList()
        } else {
          this.$message.error(data.msg || '保存失败')
        }
      })
    },
    
    // 删除工作量
    deleteWorkload(id) {
      this.$confirm('确定要删除这条工作量记录吗？', '警告', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$http({
          url: this.$http.adornUrl(`/system/workload/delete/${id}`),
          method: 'delete'
        }).then(({ data }) => {
          if (data && data.code === 200) {
            this.$message.success('删除成功')
            this.getList()
          } else {
            this.$message.error(data.msg || '删除失败')
          }
        })
      })
    },
    
    // 重置查询
    resetQuery() {
      this.queryParams = {
        pageNum: 1,
        pageSize: 10,
        sectionId: '',
        doctorId: '',
        statisticsMonth: ''
      }
      this.getList()
    },
    
    // 分页大小变化
    handleSizeChange(val) {
      this.queryParams.pageSize = val
      this.getList()
    },
    
    // 分页页码变化
    handleCurrentChange(val) {
      this.queryParams.pageNum = val
      this.getList()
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

.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>