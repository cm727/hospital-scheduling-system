<template>
  <div class="schedulingType-container">
    <el-card shadow="never" class="schedulingType-card">
      <template slot="header">
        <div class="card-header">
          <span>排班类型管理</span>
          <el-button type="primary" size="small" @click="addSchedulingType">新增排班类型</el-button>
        </div>
      </template>
      <div class="schedulingType-search">
        <el-form :inline="true" :model="searchForm" class="schedulingType-search-form">
          <el-form-item label="类型名称" for="search-typeName">
            <el-input id="search-typeName" name="typeName" v-model="searchForm.typeName" placeholder="请输入类型名称" clearable></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="searchSchedulingType">查询</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      <div class="schedulingType-table">
        <el-table :data="schedulingTypeList" stripe style="width: 100%">
          <el-table-column prop="id" label="类型ID" width="80"></el-table-column>
          <el-table-column prop="typeName" label="类型名称" width="120"></el-table-column>
          <el-table-column prop="startTime" label="开始时间" width="120"></el-table-column>
          <el-table-column prop="endTime" label="结束时间" width="120"></el-table-column>
          <el-table-column prop="description" label="描述" min-width="200"></el-table-column>
          <el-table-column prop="status" label="状态" width="80">
            <template slot-scope="scope">
              <el-tag :type="scope.row.status === '0' ? 'success' : 'danger'">
                {{ scope.row.status === '0' ? '正常' : '停用' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="150" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="editSchedulingType(scope.row)">编辑</el-button>
              <el-button type="danger" size="small" @click="deleteSchedulingType(scope.row.id)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <div class="schedulingType-pagination">
        <el-pagination
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          :current-page="currentPage"
          :page-sizes="[10, 20, 50, 100]"
          :page-size="pageSize"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
        ></el-pagination>
      </div>
    </el-card>

    <!-- 新增/编辑排班类型对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="120px">
        <el-form-item label="类型名称" prop="typeName" for="form-typeName">
          <el-input id="form-typeName" name="typeName" v-model="formData.typeName" placeholder="请输入类型名称"></el-input>
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime" for="form-startTime">
          <el-time-select
            id="form-startTime"
            name="startTime"
            v-model="formData.startTime"
            placeholder="选择开始时间"
            start="00:00"
            step="00:30"
            end="23:30"
            format="HH:mm"
            value-format="HH:mm"
          ></el-time-select>
        </el-form-item>
        <el-form-item label="结束时间" prop="endTime" for="form-endTime">
          <el-time-select
            id="form-endTime"
            name="endTime"
            v-model="formData.endTime"
            placeholder="选择结束时间"
            start="00:00"
            step="00:30"
            end="23:30"
            format="HH:mm"
            value-format="HH:mm"
          ></el-time-select>
        </el-form-item>
        <el-form-item label="描述" prop="description" for="form-description">
          <el-input id="form-description" name="description" v-model="formData.description" placeholder="请输入描述" type="textarea"></el-input>
        </el-form-item>
        <el-form-item label="状态" prop="status" for="form-status">
          <el-select id="form-status" name="status" v-model="formData.status" placeholder="请选择状态">
            <el-option label="正常" value="0"></el-option>
            <el-option label="停用" value="1"></el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveSchedulingType">保存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
export default {
  name: 'SchedulingType',
  data() {
    return {
      searchForm: {
        typeName: ''
      },
      schedulingTypeList: [],
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        id: null,
        typeName: '',
        startTime: '',
        endTime: '',
        description: '',
        status: '0'
      },
      formRules: {
        typeName: [
          { required: true, message: '请输入类型名称', trigger: 'blur' }
        ],
        startTime: [
          { required: true, message: '请选择开始时间', trigger: 'change' }
        ],
        endTime: [
          { required: true, message: '请选择结束时间', trigger: 'change' }
        ],
        status: [
          { required: true, message: '请选择状态', trigger: 'change' }
        ]
      }
    }
  },
  created() {
    // 检查是否已登录
    const token = this.$cookies.get('token')
    if (!token) {
      this.$router.push('/login')
      return
    }
    this.getSchedulingTypeList()
  },
  methods: {
    // 获取排班类型列表
    getSchedulingTypeList() {
      this.$axios.get('/system/schedulingType/list', { params: this.searchForm })
        .then(response => {
          if (response && response.data) {
            this.schedulingTypeList = response.data.rows || []
            this.total = response.data.total || 0
          } else {
            this.schedulingTypeList = []
            this.total = 0
          }
        })
        .catch(error => {
          this.schedulingTypeList = []
          this.total = 0
          this.$message.error('获取排班类型列表失败')
          console.error('获取排班类型列表失败:', error)
        })
    },
    addSchedulingType() {
      this.dialogTitle = '新增排班类型'
      this.formData = {
        id: null,
        typeName: '',
        startTime: '',
        endTime: '',
        description: '',
        status: '0'
      }
      this.dialogVisible = true
    },
    editSchedulingType(row) {
      this.dialogTitle = '编辑排班类型'
      this.formData = {
        id: row.id,
        typeName: row.typeName,
        startTime: row.startTime,
        endTime: row.endTime,
        description: row.description,
        status: row.status
      }
      this.dialogVisible = true
    },
    saveSchedulingType() {
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          if (this.formData.id) {
            // 编辑排班类型
            this.$axios.put('/system/schedulingType', this.formData)
              .then(response => {
                this.$message.success('编辑成功')
                this.dialogVisible = false
                this.getSchedulingTypeList()
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('编辑排班类型失败:', error)
              })
          } else {
            // 新增排班类型
            this.$axios.post('/system/schedulingType', this.formData)
              .then(response => {
                this.$message.success('新增成功')
                this.dialogVisible = false
                this.getSchedulingTypeList()
              })
              .catch(error => {
                this.$message.error('操作失败')
                console.error('新增排班类型失败:', error)
              })
          }
        }
      })
    },
    deleteSchedulingType(id) {
      this.$confirm('确定要删除该排班类型吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete(`/system/schedulingType/${[id]}`)
          .then(response => {
            this.$message.success('删除成功')
            this.getSchedulingTypeList()
          })
          .catch(error => {
            this.$message.error('删除失败')
            console.error('删除排班类型失败:', error)
          })
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    searchSchedulingType() {
      this.getSchedulingTypeList()
    },
    resetForm() {
      this.searchForm = {
        typeName: ''
      }
      this.getSchedulingTypeList()
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.getSchedulingTypeList()
    },
    handleCurrentChange(current) {
      this.currentPage = current
      this.getSchedulingTypeList()
    }
  }
}
</script>

<style lang="scss" scoped>
.schedulingType-container {
  padding: 20px;

  .schedulingType-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .schedulingType-search {
      margin-bottom: 20px;
    }

    .schedulingType-table {
      margin-bottom: 20px;
    }

    .schedulingType-pagination {
      display: flex;
      justify-content: flex-end;
    }
  }
}
</style>