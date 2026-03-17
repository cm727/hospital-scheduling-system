// API基础配置
const baseURL = 'http://localhost:8080';

// 通用请求方法
function request(url, method, data) {
  return new Promise((resolve, reject) => {
    let requestUrl = baseURL + url;
    let requestData = data || {};
    
    // 处理GET请求参数
    if (method === 'GET' && Object.keys(requestData).length > 0) {
      const params = new URLSearchParams();
      Object.entries(requestData).forEach(([key, value]) => {
        params.append(key, value);
      });
      requestUrl += '?' + params.toString();
      requestData = {};
    }
    
    uni.request({
      url: requestUrl,
      method: method || 'GET',
      data: requestData,
      header: {
        'Content-Type': 'application/json',
        'Authorization': uni.getStorageSync('token') || ''
      },
      success: (res) => {
        if (res.statusCode === 200) {
          resolve(res.data);
        } else {
          reject(res.data);
        }
      },
      fail: (err) => {
        reject(err);
      }
    });
  });
}

// 用户相关API
export const userApi = {
  // 登录
  login: (data) => request('/system/login', 'POST', data),
  // 获取用户信息
  getUserInfo: () => request('/system/user/profile'),
  // 更新用户信息
  updateUserInfo: (data) => request('/system/user/profile/update', 'PUT', data),
  // 重置密码
  resetPassword: (data) => request('/system/user/profile/resetPwd', 'PUT', data)
};

// 科室相关API
export const departmentApi = {
  // 获取科室列表
  getDepartmentList: () => request('/system/dept/list'),
  // 获取科室详情
  getDepartmentDetail: (id) => request(`/system/dept/${id}`)
};

// 医生相关API
export const doctorApi = {
  // 获取医生列表
  getDoctorList: (departmentId) => request(`/system/doctor/list?deptId=${departmentId}`),
  // 获取医生详情
  getDoctorDetail: (id) => request(`/system/doctor/${id}`)
};

// 排班相关API
export const schedulingApi = {
  // 获取排班列表
  getSchedulingList: (params) => request('/system/scheduling/list', 'GET', params),
  // 获取排班详情
  getSchedulingDetail: (id) => request(`/system/scheduling/${id}`),
  // 新增排班
  addScheduling: (data) => request('/system/scheduling', 'POST', data),
  // 修改排班
  updateScheduling: (data) => request('/system/scheduling', 'PUT', data),
  // 删除排班
  deleteScheduling: (id) => request(`/system/scheduling/${id}`, 'DELETE'),
  // 获取排班类型
  getSchedulingTypeList: () => request('/system/schedulingType/list')
};

// 调班相关API
export const shiftApi = {
  // 获取调班申请列表
  getShiftRequestList: () => request('/system/schedulingChange/list'),
  // 提交调班申请
  submitShiftRequest: (data) => request('/system/schedulingChange', 'POST', data),
  // 审核调班申请
  approveShiftRequest: (data) => request('/system/schedulingChange/approve', 'PUT', data)
};

// 考勤相关API
export const attendanceApi = {
  // 获取考勤列表
  getAttendanceList: (params) => request('/system/attendance/list', 'GET', params),
  // 新增考勤记录
  addAttendance: (data) => request('/system/attendance', 'POST', data),
  // 获取考勤统计
  getAttendanceStatistics: (params) => request('/system/attendance/statistics', 'GET', params)
};

// 工作量相关API
export const workloadApi = {
  // 获取工作量列表
  getWorkloadList: (params) => request('/system/workload/list', 'GET', params),
  // 新增工作量记录
  addWorkload: (data) => request('/system/workload', 'POST', data),
  // 获取工作量统计
  getWorkloadStatistics: (params) => request('/system/workload/statistics', 'GET', params)
};

// 收藏相关API
export const collectApi = {
  // 获取收藏列表
  getCollectList: (params) => request('/system/collect/list', 'GET', params),
  // 新增收藏
  addCollect: (data) => request('/system/collect', 'POST', data),
  // 删除收藏
  deleteCollect: (id) => request(`/system/collect/${id}`, 'DELETE')
};

// 挂号相关API
export const registrationApi = {
  // 获取挂号记录列表
  getRegistrationList: (params) => request('/system/registration/list', 'GET', params),
  // 提交挂号
  submitRegistration: (data) => request('/system/registration', 'POST', data),
  // 获取挂号详情
  getRegistrationDetail: (id) => request(`/system/registration/${id}`)
};

export default {
  userApi,
  departmentApi,
  doctorApi,
  schedulingApi,
  shiftApi,
  attendanceApi,
  workloadApi,
  collectApi,
  registrationApi
};
