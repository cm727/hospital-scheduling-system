<template>
  <div class="scheduling-record-container">
    <div class="header">
      <h1>排班记录</h1>
      <button class="back-btn" @click="goBack">返回</button>
    </div>
    <div class="content">
      <!-- 时间范围筛选 -->
      <div class="time-filter">
        <button 
          v-for="item in timeFilterOptions" 
          :key="item.value"
          class="filter-btn"
          :class="{ active: selectedTimeFilter === item.value }"
          @click="selectTimeFilter(item.value)"
        >
          {{ item.label }}
        </button>
      </div>
      
      <div class="card">
        <div class="card-header">
          <span>排班记录查询</span>
        </div>
        <div class="search-form">
          <div class="form-item">
            <label>科室</label>
            <input type="text" v-model="searchForm.sectionName" placeholder="请输入科室名称">
          </div>
          <div class="form-item">
            <label>医生</label>
            <input type="text" v-model="searchForm.doctorName" placeholder="请输入医生姓名">
          </div>
          <div class="form-item" v-if="selectedTimeFilter === 'day'">
            <label>排班日期</label>
            <input type="date" v-model="searchForm.schedulingDate">
          </div>
          <div class="form-actions">
            <button class="btn btn-primary" @click="searchScheduling">查询</button>
            <button class="btn btn-default" @click="resetForm">重置</button>
          </div>
        </div>
      </div>
      
      <div class="card mt-20">
        <div class="card-header">
          <span>排班记录列表</span>
        </div>
        <div class="table-container">
          <table class="scheduling-table">
            <thead>
              <tr>
                <th>排班ID</th>
                <th>科室</th>
                <th>医生</th>
                <th>排班日期</th>
                <th>时间段</th>
                <th>状态</th>
              </tr>
            </thead>
            <tbody>
              <tr v-for="item in schedulingList" :key="item.id">
                <td>{{ item.id }}</td>
                <td>{{ item.sectionName }}</td>
                <td>{{ item.doctorName }}</td>
                <td>{{ item.schedulingDate }}</td>
                <td>{{ item.schedulingTime }}</td>
                <td>
                  <span class="status-tag" :class="item.status === '0' ? 'status-normal' : 'status-disabled'">
                    {{ item.status === '0' ? '正常' : '停用' }}
                  </span>
                </td>
              </tr>
            </tbody>
          </table>
          <div v-if="schedulingList.length === 0" class="empty-state">
            <p>暂无排班记录</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'SchedulingRecord',
  data() {
    return {
      searchForm: {
        sectionName: '',
        doctorName: '',
        schedulingDate: ''
      },
      schedulingList: [],
      selectedTimeFilter: 'day', // 默认按日筛选
      timeFilterOptions: [
        { label: '按日', value: 'day' },
        { label: '按周', value: 'week' },
        { label: '按月', value: 'month' }
      ]
    }
  },
  mounted() {
    this.getSchedulingList()
  },
  methods: {
    goBack() {
      this.$uni.redirectTo({ url: '/index' })
    },
    selectTimeFilter(value) {
      this.selectedTimeFilter = value
      this.searchScheduling()
    },
    getSchedulingList() {
      // 直接使用模拟数据
      let mockData = [
        {
          id: 1,
          sectionName: '内科',
          doctorName: '张医生',
          schedulingDate: '2024-01-30',
          schedulingTime: '上午',
          status: '0'
        },
        {
          id: 2,
          sectionName: '内科',
          doctorName: '李医生',
          schedulingDate: '2024-01-30',
          schedulingTime: '下午',
          status: '0'
        },
        {
          id: 3,
          sectionName: '外科',
          doctorName: '王医生',
          schedulingDate: '2024-01-31',
          schedulingTime: '上午',
          status: '0'
        },
        {
          id: 4,
          sectionName: '外科',
          doctorName: '赵医生',
          schedulingDate: '2024-01-31',
          schedulingTime: '下午',
          status: '0'
        },
        {
          id: 5,
          sectionName: '儿科',
          doctorName: '钱医生',
          schedulingDate: '2024-02-01',
          schedulingTime: '上午',
          status: '0'
        },
        {
          id: 6,
          sectionName: '儿科',
          doctorName: '孙医生',
          schedulingDate: '2024-02-02',
          schedulingTime: '上午',
          status: '0'
        },
        {
          id: 7,
          sectionName: '内科',
          doctorName: '张医生',
          schedulingDate: '2024-02-03',
          schedulingTime: '上午',
          status: '0'
        }
      ]
      
      // 根据选择的时间筛选条件过滤数据
      if (this.selectedTimeFilter === 'week') {
        // 模拟按周筛选，显示最近7天的数据
        const today = new Date()
        const oneWeekAgo = new Date()
        oneWeekAgo.setDate(today.getDate() - 7)
        
        this.schedulingList = mockData.filter(item => {
          const itemDate = new Date(item.schedulingDate)
          return itemDate >= oneWeekAgo && itemDate <= today
        })
      } else if (this.selectedTimeFilter === 'month') {
        // 模拟按月筛选，显示最近30天的数据
        const today = new Date()
        const oneMonthAgo = new Date()
        oneMonthAgo.setDate(today.getDate() - 30)
        
        this.schedulingList = mockData.filter(item => {
          const itemDate = new Date(item.schedulingDate)
          return itemDate >= oneMonthAgo && itemDate <= today
        })
      } else {
        // 按日筛选
        if (this.searchForm.schedulingDate) {
          this.schedulingList = mockData.filter(item => item.schedulingDate === this.searchForm.schedulingDate)
        } else {
          this.schedulingList = mockData
        }
      }
      
      console.log('使用模拟数据加载排班记录，筛选条件：', this.selectedTimeFilter)
    },
    searchScheduling() {
      this.getSchedulingList()
    },
    resetForm() {
      this.searchForm = {
        sectionName: '',
        doctorName: '',
        schedulingDate: ''
      }
      this.selectedTimeFilter = 'day'
      this.getSchedulingList()
    }
  }
}
</script>

<style>
.scheduling-record-container {
  min-height: 100vh;
  background-color: #f5f5f5;
}

.header {
  background-color: #1976D2;
  color: white;
  padding: 16px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.header h1 {
  font-size: 18px;
  font-weight: bold;
}

.back-btn {
  background-color: rgba(255, 255, 255, 0.2);
  color: white;
  border: none;
  border-radius: 4px;
  padding: 6px 12px;
  font-size: 14px;
  cursor: pointer;
}

.content {
  padding: 20px;
}

.time-filter {
  display: flex;
  gap: 10px;
  margin-bottom: 20px;
  background: white;
  padding: 15px;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.08);
}

.filter-btn {
  flex: 1;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  background: white;
  font-size: 14px;
  cursor: pointer;
  transition: all 0.3s;
}

.filter-btn.active {
  background-color: #1976D2;
  color: white;
  border-color: #1976D2;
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

.form-item input {
  width: 100%;
  padding: 10px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 14px;
  box-sizing: border-box;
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

.btn-primary {
  background-color: #1976D2;
  color: white;
}

.btn-default {
  background-color: #f8f9fa;
  color: #333;
  border: 1px solid #ddd;
}

.table-container {
  padding: 20px;
  overflow-x: auto;
}

.scheduling-table {
  width: 100%;
  border-collapse: collapse;
}

.scheduling-table th,
.scheduling-table td {
  padding: 12px;
  text-align: left;
  border-bottom: 1px solid #e9ecef;
}

.scheduling-table th {
  background-color: #f8f9fa;
  font-weight: 500;
  font-size: 14px;
  color: #333;
}

.scheduling-table td {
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
</style>