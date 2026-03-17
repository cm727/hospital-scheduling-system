// pages/schedulingRecord/schedulingRecord.js
Page({
  data: {
    statusList: [
      {
        id: 0,
        name: '全部'
      },
      {
        id: 1,
        name: '已确认'
      },
      {
        id: 2,
        name: '待确认'
      },
      {
        id: 3,
        name: '已取消'
      }
    ],
    selectedStatus: 0,
    schedulingList: [
      {
        id: 1,
        date: '2024-01-30',
        shiftType: '上午',
        status: '已确认'
      },
      {
        id: 2,
        date: '2024-01-31',
        shiftType: '下午',
        status: '已确认'
      },
      {
        id: 3,
        date: '2024-02-01',
        shiftType: '晚上',
        status: '待确认'
      },
      {
        id: 4,
        date: '2024-02-02',
        shiftType: '上午',
        status: '待确认'
      }
    ],
    monthlyStats: {
      total: 12,
      confirmed: 8,
      pending: 2,
      canceled: 2
    }
  },
  
  onLoad() {
    // 页面加载时获取排班记录
    this.getSchedulingList();
    this.getMonthlyStats();
  },
  
  selectStatus(e) {
    // 选择状态
    const statusId = parseInt(e.currentTarget.dataset.statusId);
    this.setData({
      selectedStatus: statusId
    });
    this.getSchedulingList();
  },
  
  getSchedulingList() {
    // 模拟获取排班记录
    let schedulingList = this.data.schedulingList;
    if (this.data.selectedStatus > 0) {
      const statusMap = {
        1: '已确认',
        2: '待确认',
        3: '已取消'
      };
      const status = statusMap[this.data.selectedStatus];
      schedulingList = schedulingList.filter(item => item.status === status);
    }
    this.setData({
      schedulingList: schedulingList
    });
  },
  
  getMonthlyStats() {
    // 模拟获取本月统计
    this.setData({
      monthlyStats: this.data.monthlyStats
    });
  },
  
  confirmScheduling(e) {
    // 确认排班
    const schedulingId = parseInt(e.currentTarget.dataset.schedulingId);
    const schedulingList = this.data.schedulingList.map(item => {
      if (item.id === schedulingId) {
        return {
          ...item,
          status: '已确认'
        };
      }
      return item;
    });
    this.setData({
      schedulingList: schedulingList
    });
    wx.showToast({
      title: '排班已确认',
      icon: 'success'
    });
  },
  
  cancelScheduling(e) {
    // 取消排班
    const schedulingId = parseInt(e.currentTarget.dataset.schedulingId);
    const schedulingList = this.data.schedulingList.map(item => {
      if (item.id === schedulingId) {
        return {
          ...item,
          status: '已取消'
        };
      }
      return item;
    });
    this.setData({
      schedulingList: schedulingList
    });
    wx.showToast({
      title: '排班已取消',
      icon: 'success'
    });
  }
});