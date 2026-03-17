<template>
  <div class="home-container">
    <el-card shadow="never" class="home-card">
      <template slot="header">
        <div class="card-header">
          <span>系统概览</span>
          <el-button type="primary" size="small" @click="refreshData">刷新数据</el-button>
        </div>
      </template>
      <div class="home-stats">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
            <el-card class="stat-card stat-user">
              <div class="stat-content">
                <div class="stat-number">{{ overviewData.userCount }}</div>
                <div class="stat-label">用户总数</div>
              </div>
              <div class="stat-icon">
                <i class="el-icon-user"></i>
              </div>
            </el-card>
          </el-col>
          <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
            <el-card class="stat-card stat-doctor">
              <div class="stat-content">
                <div class="stat-number">{{ overviewData.doctorCount }}</div>
                <div class="stat-label">医生总数</div>
              </div>
              <div class="stat-icon">
                <i class="el-icon-s-custom"></i>
              </div>
            </el-card>
          </el-col>
          <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
            <el-card class="stat-card stat-schedule">
              <div class="stat-content">
                <div class="stat-number">{{ overviewData.scheduleCount }}</div>
                <div class="stat-label">今日排班</div>
              </div>
              <div class="stat-icon">
                <i class="el-icon-date"></i>
              </div>
            </el-card>
          </el-col>
          <el-col :xs="24" :sm="12" :md="6" :lg="6" :xl="6">
            <el-card class="stat-card stat-attendance">
              <div class="stat-content">
                <div class="stat-number">{{ overviewData.attendanceRate }}%</div>
                <div class="stat-label">出勤率</div>
              </div>
              <div class="stat-icon">
                <i class="el-icon-check"></i>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
      <div class="home-charts">
        <el-row :gutter="20">
          <el-col :xs="24" :sm="24" :md="12" :lg="12" :xl="12">
            <el-card class="chart-card">
              <template slot="header">
                <span>排班趋势</span>
              </template>
              <div class="chart-container">
                <div ref="scheduleTrendChart" class="chart"></div>
              </div>
            </el-card>
          </el-col>
          <el-col :xs="24" :sm="24" :md="12" :lg="12" :xl="12">
            <el-card class="chart-card">
              <template slot="header">
                <span>科室分布</span>
              </template>
              <div class="chart-container">
                <div ref="departmentDistributionChart" class="chart"></div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>
      <div class="home-recent">
        <el-card class="recent-card">
          <template slot="header">
            <span>最近排班</span>
          </template>
          <el-table :data="recentSchedules" stripe style="width: 100%" class="schedule-table">
            <el-table-column prop="id" label="排班ID" width="80"></el-table-column>
            <el-table-column prop="doctorName" label="医生姓名" width="120"></el-table-column>
            <el-table-column prop="department" label="科室" width="100"></el-table-column>
            <el-table-column prop="scheduleDate" label="排班日期" width="120"></el-table-column>
            <el-table-column prop="scheduleTime" label="排班时间" width="150"></el-table-column>
            <el-table-column prop="status" label="状态" width="80">
              <template slot-scope="scope">
                <el-tag :type="getStatusType(scope.row.status)">
                  {{ getStatusText(scope.row.status) }}
                </el-tag>
              </template>
            </el-table-column>
          </el-table>
        </el-card>
      </div>
    </el-card>
  </div>
</template>

<script>
import { mapGetters, mapActions } from 'vuex'
import * as echarts from 'echarts'

export default {
  name: 'Home',
  data() {
    return {
      recentSchedules: [
        {
          id: 1,
          doctorName: '王医生',
          department: '内科',
          scheduleDate: '2026-03-10',
          scheduleTime: '08:00-12:00',
          status: 'success'
        },
        {
          id: 2,
          doctorName: '李医生',
          department: '外科',
          scheduleDate: '2026-03-10',
          scheduleTime: '09:00-13:00',
          status: 'success'
        },
        {
          id: 3,
          doctorName: '张医生',
          department: '儿科',
          scheduleDate: '2026-03-10',
          scheduleTime: '14:00-18:00',
          status: 'pending'
        },
        {
          id: 4,
          doctorName: '刘医生',
          department: '眼科',
          scheduleDate: '2026-03-10',
          scheduleTime: '15:00-19:00',
          status: 'success'
        }
      ]
    }
  },
  computed: {
    ...mapGetters([
      'overviewData'
    ])
  },
  created() {
    this.getOverviewData()
  },
  mounted() {
    this.initCharts()
    window.addEventListener('resize', this.handleResize)
  },
  beforeDestroy() {
    window.removeEventListener('resize', this.handleResize)
  },
  methods: {
    ...mapActions([
      'getOverviewData'
    ]),
    refreshData() {
      this.getOverviewData()
        .then(() => {
          this.$message.success('数据刷新成功')
          this.updateCharts()
        })
        .catch(error => {
          console.error('获取系统概况数据失败:', error)
          this.$message.error('获取数据失败')
        })
    },
    getStatusType(status) {
      switch (status) {
        case 'success':
          return 'success'
        case 'pending':
          return 'warning'
        default:
          return 'danger'
      }
    },
    getStatusText(status) {
      switch (status) {
        case 'success':
          return '已确认'
        case 'pending':
          return '待确认'
        default:
          return '已取消'
      }
    },
    // 初始化图表
    initCharts() {
      this.initScheduleTrendChart()
      this.initDepartmentDistributionChart()
    },
    // 初始化排班趋势图表
    initScheduleTrendChart() {
      const chartDom = this.$refs.scheduleTrendChart
      if (!chartDom) return
      
      this.scheduleTrendChart = echarts.init(chartDom)
      
      const option = {
        tooltip: {
          trigger: 'axis'
        },
        legend: {
          data: ['排班数']
        },
        grid: {
          left: '3%',
          right: '4%',
          bottom: '3%',
          containLabel: true
        },
        xAxis: {
          type: 'category',
          boundaryGap: false,
          data: ['周一', '周二', '周三', '周四', '周五', '周六', '周日']
        },
        yAxis: {
          type: 'value'
        },
        series: [
          {
            name: '排班数',
            type: 'line',
            stack: 'Total',
            data: [12, 19, 15, 20, 18, 10, 8],
            areaStyle: {}
          }
        ]
      }
      
      this.scheduleTrendChart.setOption(option)
    },
    // 初始化科室分布图表
    initDepartmentDistributionChart() {
      const chartDom = this.$refs.departmentDistributionChart
      if (!chartDom) return
      
      this.departmentDistributionChart = echarts.init(chartDom)
      
      const option = {
        tooltip: {
          trigger: 'item'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            name: '科室分布',
            type: 'pie',
            radius: '50%',
            data: [
              { value: 5, name: '内科' },
              { value: 4, name: '外科' },
              { value: 3, name: '儿科' },
              { value: 2, name: '妇产科' },
              { value: 2, name: '眼科' }
            ],
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      
      this.departmentDistributionChart.setOption(option)
    },
    // 更新图表
    updateCharts() {
      this.updateScheduleTrendChart()
      this.updateDepartmentDistributionChart()
    },
    // 更新排班趋势图表
    updateScheduleTrendChart() {
      if (!this.scheduleTrendChart) return
      
      // 这里可以根据实际数据更新图表
      const option = this.scheduleTrendChart.getOption()
      // 模拟数据更新
      option.series[0].data = [
        Math.floor(Math.random() * 20) + 5,
        Math.floor(Math.random() * 20) + 5,
        Math.floor(Math.random() * 20) + 5,
        Math.floor(Math.random() * 20) + 5,
        Math.floor(Math.random() * 20) + 5,
        Math.floor(Math.random() * 15) + 3,
        Math.floor(Math.random() * 15) + 3
      ]
      this.scheduleTrendChart.setOption(option)
    },
    // 更新科室分布图表
    updateDepartmentDistributionChart() {
      if (!this.departmentDistributionChart) return
      
      // 这里可以根据实际数据更新图表
      const option = this.departmentDistributionChart.getOption()
      // 模拟数据更新
      option.series[0].data = [
        { value: Math.floor(Math.random() * 5) + 3, name: '内科' },
        { value: Math.floor(Math.random() * 5) + 2, name: '外科' },
        { value: Math.floor(Math.random() * 4) + 2, name: '儿科' },
        { value: Math.floor(Math.random() * 3) + 1, name: '妇产科' },
        { value: Math.floor(Math.random() * 3) + 1, name: '眼科' }
      ]
      this.departmentDistributionChart.setOption(option)
    },
    // 处理窗口大小变化
    handleResize() {
      if (this.scheduleTrendChart) {
        this.scheduleTrendChart.resize()
      }
      if (this.departmentDistributionChart) {
        this.departmentDistributionChart.resize()
      }
    }
  }
}
</script>

<style scoped>
.home-container {
  padding: 20px;
}

.home-card {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.home-stats {
  margin-bottom: 30px;
}

.stat-card {
  position: relative;
  overflow: hidden;
  height: 120px;
  border-radius: 8px;
  color: white;
}

.stat-user {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.stat-doctor {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
}

.stat-schedule {
  background: linear-gradient(135deg, #4facfe 0%, #00f2fe 100%);
}

.stat-attendance {
  background: linear-gradient(135deg, #43e97b 0%, #38f9d7 100%);
}

.stat-content {
  position: relative;
  z-index: 2;
  padding: 20px;
}

.stat-number {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 5px;
}

.stat-label {
  font-size: 14px;
  opacity: 0.9;
}

.stat-icon {
  position: absolute;
  top: 15px;
  right: 15px;
  font-size: 40px;
  color: rgba(255, 255, 255, 0.3);
  z-index: 1;
}

.home-charts {
  margin-bottom: 30px;
}

.chart-card {
  height: 300px;
}

.chart-container {
  height: 240px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.chart {
  width: 100%;
  height: 100%;
}

.home-recent {
  margin-top: 20px;
}

.recent-card {
  border-radius: 8px;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.1);
}

.schedule-table {
  margin-top: 10px;
  border-radius: 4px;
  overflow: hidden;
}

.schedule-table th {
  background-color: #f5f7fa;
  font-weight: 600;
}

.schedule-table tr:hover {
  background-color: #f5f7fa;
}
</style>