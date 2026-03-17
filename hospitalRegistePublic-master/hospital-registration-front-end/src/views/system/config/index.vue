<template>
  <div class="config-container">
    <el-card shadow="never" class="config-card">
      <template slot="header">
        <div class="card-header">
          <span>系统设置</span>
          <div>
            <el-button type="primary" size="small" @click="addConfig">新增配置</el-button>
            <el-button type="success" size="small" @click="initBasicShiftTypes">初始化基础班型</el-button>
            <el-button type="info" size="small" @click="showBackupConfigDialog">设置数据备份周期</el-button>
          </div>
        </div>
      </template>
      
      <div class="config-search">
        <el-form :inline="true" :model="searchForm" class="config-search-form">
          <el-form-item label="配置键" for="search-config-key">
            <el-input id="search-config-key" name="configKey" v-model="searchForm.configKey" placeholder="请输入配置键" clearable></el-input>
          </el-form-item>
          <el-form-item label="配置名称" for="search-config-name">
            <el-input id="search-config-name" name="configName" v-model="searchForm.configName" placeholder="请输入配置名称" clearable></el-input>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" @click="searchConfig">查询</el-button>
            <el-button @click="resetForm">重置</el-button>
          </el-form-item>
        </el-form>
      </div>
      
      <div class="config-table">
        <el-table :data="configList" stripe style="width: 100%">
          <el-table-column prop="configId" label="配置ID" width="80"></el-table-column>
          <el-table-column prop="configName" label="配置名称" width="180"></el-table-column>
          <el-table-column prop="configKey" label="配置键" width="180"></el-table-column>
          <el-table-column prop="configValue" label="配置值" width="200"></el-table-column>
          <el-table-column prop="configType" label="配置类型" width="100">
            <template slot-scope="scope">
              <el-tag :type="scope.row.configType === 'Y' ? 'success' : 'info'">
                {{ scope.row.configType === 'Y' ? '系统' : '用户' }}
              </el-tag>
            </template>
          </el-table-column>
          <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
          <el-table-column label="操作" width="150" fixed="right">
            <template slot-scope="scope">
              <el-button type="primary" size="small" @click="editConfig(scope.row)">编辑</el-button>
              <el-button type="danger" size="small" @click="deleteConfig(scope.row.configId)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
      
      <div class="config-pagination">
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
    
    <!-- 新增/编辑配置对话框 -->
    <el-dialog
      :title="dialogTitle"
      :visible.sync="dialogVisible"
      width="500px"
    >
      <el-form :model="formData" :rules="formRules" ref="formRef" label-width="100px">
        <el-form-item label="配置名称" prop="configName" for="form-config-name">
          <el-input id="form-config-name" name="configName" v-model="formData.configName" placeholder="请输入配置名称"></el-input>
        </el-form-item>
        <el-form-item label="配置键" prop="configKey" for="form-config-key">
          <el-input id="form-config-key" name="configKey" v-model="formData.configKey" placeholder="请输入配置键"></el-input>
        </el-form-item>
        <el-form-item label="配置值" prop="configValue" for="form-config-value">
          <el-input id="form-config-value" name="configValue" v-model="formData.configValue" placeholder="请输入配置值" type="textarea" rows="3"></el-input>
        </el-form-item>
        <el-form-item label="配置类型" prop="configType" for="form-config-type">
          <el-select id="form-config-type" name="configType" v-model="formData.configType" placeholder="请选择配置类型">
            <el-option label="系统" value="Y"></el-option>
            <el-option label="用户" value="N"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="备注" prop="remark" for="form-remark">
          <el-input id="form-remark" name="remark" v-model="formData.remark" placeholder="请输入备注" type="textarea" rows="2"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="saveConfig">保存</el-button>
      </div>
    </el-dialog>
    
    <!-- 数据备份周期设置对话框 -->
    <el-dialog
      title="设置数据备份周期"
      :visible.sync="backupConfigVisible"
      width="500px"
    >
      <el-form :model="backupConfigForm" :rules="backupConfigRules" ref="backupConfigRef" label-width="120px">
        <el-form-item label="备份周期" prop="backupCycle">
          <el-select v-model="backupConfigForm.backupCycle" placeholder="请选择备份周期">
            <el-option label="每天" value="daily"></el-option>
            <el-option label="每周" value="weekly"></el-option>
            <el-option label="每月" value="monthly"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="备份时间" prop="backupTime">
          <el-time-select
            v-model="backupConfigForm.backupTime"
            placeholder="选择备份时间"
            start="00:00"
            step="01:00"
            end="23:00"
            format="HH:mm"
            value-format="HH:mm"
          ></el-time-select>
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="backupConfigForm.remark" placeholder="请输入备注" type="textarea" rows="2"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="backupConfigVisible = false">取消</el-button>
        <el-button type="primary" @click="saveBackupConfig">保存设置</el-button>
      </div>
    </el-dialog>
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
      currentPage: 1,
      pageSize: 10,
      total: 0,
      dialogVisible: false,
      dialogTitle: '',
      formData: {
        configId: null,
        configName: '',
        configKey: '',
        configValue: '',
        configType: 'N',
        remark: ''
      },
      formRules: {
        configName: [
          { required: true, message: '请输入配置名称', trigger: 'blur' }
        ],
        configKey: [
          { required: true, message: '请输入配置键', trigger: 'blur' }
        ],
        configValue: [
          { required: true, message: '请输入配置值', trigger: 'blur' }
        ],
        configType: [
          { required: true, message: '请选择配置类型', trigger: 'change' }
        ]
      },
      // 数据备份配置
      backupConfigVisible: false,
      backupConfigForm: {
        backupCycle: 'daily',
        backupTime: '00:00',
        remark: ''
      },
      backupConfigRules: {
        backupCycle: [
          { required: true, message: '请选择备份周期', trigger: 'change' }
        ],
        backupTime: [
          { required: true, message: '请选择备份时间', trigger: 'change' }
        ]
      }
    }
  },
  created() {
    this.getConfigList()
  },
  methods: {
    getConfigList() {
      const params = {
        pageNum: this.currentPage,
        pageSize: this.pageSize
      }
      if (this.searchForm.configKey) {
        params.configKey = this.searchForm.configKey
      }
      if (this.searchForm.configName) {
        params.configName = this.searchForm.configName
      }
      this.$axios.get('/system/config/list', { params })
        .then(response => {
          if (response && response.data && response.data.code === 200) {
            this.configList = response.data.rows || []
            this.total = response.data.total || 0
          } else {
            this.configList = []
            this.total = 0
          }
        })
        .catch(error => {
          console.error('获取配置列表失败:', error)
          this.$message.error('获取配置列表失败')
        })
    },
    searchConfig() {
      this.currentPage = 1
      this.getConfigList()
    },
    resetForm() {
      this.searchForm = {
        configKey: '',
        configName: ''
      }
      this.currentPage = 1
      this.getConfigList()
    },
    handleSizeChange(size) {
      this.pageSize = size
      this.getConfigList()
    },
    handleCurrentChange(current) {
      this.currentPage = current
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
        remark: row.remark
      }
      this.dialogVisible = true
    },
    saveConfig() {
      this.$refs.formRef.validate((valid) => {
        if (valid) {
          if (this.formData.configId) {
            // 编辑配置
            this.$axios.put('/system/config', this.formData)
              .then(response => {
                if (response && response.data && response.data.code === 200) {
                  this.$message.success('编辑成功')
                  this.dialogVisible = false
                  this.getConfigList()
                } else {
                  this.$message.error('编辑失败')
                }
              })
              .catch(error => {
                console.error('编辑配置失败:', error)
                this.$message.error('编辑失败')
              })
          } else {
            // 新增配置
            this.$axios.post('/system/config', this.formData)
              .then(response => {
                if (response && response.data && response.data.code === 200) {
                  this.$message.success('新增成功')
                  this.dialogVisible = false
                  this.getConfigList()
                } else {
                  this.$message.error('新增失败')
                }
              })
              .catch(error => {
                console.error('新增配置失败:', error)
                this.$message.error('新增失败')
              })
          }
        }
      })
    },
    deleteConfig(configId) {
      this.$confirm('确定要删除该配置吗？', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        this.$axios.delete(`/system/config/${configId}`)
          .then(response => {
            if (response && response.data && response.data.code === 200) {
              this.$message.success('删除成功')
              this.getConfigList()
            } else {
              this.$message.error('删除失败')
            }
          })
          .catch(error => {
            console.error('删除配置失败:', error)
            this.$message.error('删除失败')
          })
      }).catch(() => {
        this.$message.info('已取消删除')
      })
    },
    // 初始化基础班型
    initBasicShiftTypes() {
      this.$confirm('确定要初始化基础班型吗？这将创建默认的排班类型。', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        // 基础班型数据
        const basicShiftTypes = [
          {
            typeName: '上午',
            startTime: '08:00',
            endTime: '12:00',
            description: '上午班次',
            status: '0'
          },
          {
            typeName: '下午',
            startTime: '14:00',
            endTime: '18:00',
            description: '下午班次',
            status: '0'
          },
          {
            typeName: '晚上',
            startTime: '18:00',
            endTime: '22:00',
            description: '晚上班次',
            status: '0'
          },
          {
            typeName: '夜班',
            startTime: '22:00',
            endTime: '08:00',
            description: '夜间班次',
            status: '0'
          }
        ]
        
        // 批量创建基础班型
        let successCount = 0
        let totalCount = basicShiftTypes.length
        
        basicShiftTypes.forEach(shiftType => {
          this.$axios.post('/system/schedulingType', shiftType)
            .then(response => {
              if (response && response.data && response.data.code === 200) {
                successCount++
              }
              if (successCount === totalCount) {
                this.$message.success(`成功初始化 ${successCount} 个基础班型`)
                // 跳转到排班类型页面查看结果
                this.$router.push('/schedulingType')
              }
            })
            .catch(error => {
              console.error('创建基础班型失败:', error)
              totalCount--
              if (successCount === totalCount) {
                this.$message.success(`成功初始化 ${successCount} 个基础班型`)
                // 跳转到排班类型页面查看结果
                this.$router.push('/schedulingType')
              }
            })
        })
      }).catch(() => {
        this.$message.info('已取消初始化')
      })
    },
    // 显示数据备份周期设置对话框
    showBackupConfigDialog() {
      // 尝试获取现有配置
      this.$axios.get('/system/config/list', { params: { configKey: 'backup_cycle' } })
        .then(response => {
          if (response && response.data && response.data.code === 200 && response.data.rows && response.data.rows.length > 0) {
            const config = response.data.rows[0]
            this.backupConfigForm.backupCycle = config.configValue || 'daily'
            
            // 获取备份时间配置
            this.$axios.get('/system/config/list', { params: { configKey: 'backup_time' } })
              .then(response => {
                if (response && response.data && response.data.code === 200 && response.data.rows && response.data.rows.length > 0) {
                  const timeConfig = response.data.rows[0]
                  this.backupConfigForm.backupTime = timeConfig.configValue || '00:00'
                }
                this.backupConfigVisible = true
              })
              .catch(() => {
                this.backupConfigVisible = true
              })
          } else {
            this.backupConfigVisible = true
          }
        })
        .catch(() => {
          this.backupConfigVisible = true
        })
    },
    // 保存数据备份周期设置
    saveBackupConfig() {
      this.$refs.backupConfigRef.validate((valid) => {
        if (valid) {
          // 保存备份周期配置
          const cycleConfig = {
            configName: '数据备份周期',
            configKey: 'backup_cycle',
            configValue: this.backupConfigForm.backupCycle,
            configType: 'Y',
            remark: this.backupConfigForm.remark
          }
          
          // 保存备份时间配置
          const timeConfig = {
            configName: '数据备份时间',
            configKey: 'backup_time',
            configValue: this.backupConfigForm.backupTime,
            configType: 'Y',
            remark: this.backupConfigForm.remark
          }
          
          // 先保存周期配置
          this.$axios.post('/system/config', cycleConfig)
            .then(() => {
              // 再保存时间配置
              this.$axios.post('/system/config', timeConfig)
                .then(() => {
                  this.$message.success('数据备份周期设置保存成功')
                  this.backupConfigVisible = false
                  this.getConfigList()
                })
                .catch(() => {
                  this.$message.error('保存备份时间配置失败')
                })
            })
            .catch(() => {
              this.$message.error('保存备份周期配置失败')
            })
        }
      })
    }
  }
}
</script>

<style lang="scss" scoped>
.config-container {
  padding: 20px;

  .config-card {
    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .config-search {
      margin-bottom: 20px;
    }

    .config-table {
      margin-bottom: 20px;
    }

    .config-pagination {
      display: flex;
      justify-content: flex-end;
    }
  }
}
</style>