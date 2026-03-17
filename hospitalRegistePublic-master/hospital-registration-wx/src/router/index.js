import Vue from 'vue'
import Router from 'vue-router'

Vue.use(Router)

export default new Router({
  mode: 'hash',
  routes: [
    {
      path: '/',
      redirect: '/login'
    },
    {
      path: '/login',
      name: 'Login',
      component: () => import('../pages/login/login.vue'),
      meta: {
        title: '登录'
      }
    },
    {
      path: '/index',
      name: 'Index',
      component: () => import('../pages/index/index.vue'),
      meta: {
        title: '首页'
      }
    },
    {
      path: '/scheduling',
      name: 'Scheduling',
      component: () => import('../pages/scheduling/index.vue'),
      meta: {
        title: '智能排班'
      }
    },
    {
      path: '/schedulingRecord',
      name: 'SchedulingRecord',
      component: () => import('../pages/schedulingRecord/index.vue'),
      meta: {
        title: '排班记录'
      }
    },
    {
      path: '/schedulingChange',
      name: 'SchedulingChange',
      component: () => import('../pages/schedulingChange/index.vue'),
      meta: {
        title: '调班申请'
      }
    },
    {
      path: '/schedulingWish',
      name: 'SchedulingWish',
      component: () => import('../pages/schedulingWish/index.vue'),
      meta: {
        title: '排班意愿'
      }
    },
    {
      path: '/attendance',
      name: 'Attendance',
      component: () => import('../pages/attendance/index.vue'),
      meta: {
        title: '考勤管理'
      }
    },
    {
      path: '/workload',
      name: 'Workload',
      component: () => import('../pages/workload/index.vue'),
      meta: {
        title: '工作量管理'
      }
    },
    {
      path: '/department',
      name: 'Department',
      component: () => import('../pages/department/index.vue'),
      meta: {
        title: '科室管理'
      }
    },
    {
      path: '/doctor',
      name: 'Doctor',
      component: () => import('../pages/doctor/index.vue'),
      meta: {
        title: '医生管理'
      }
    },
    {
      path: '/user',
      name: 'User',
      component: () => import('../pages/user/index.vue'),
      meta: {
        title: '用户管理'
      }
    },
    {
      path: '/config',
      name: 'Config',
      component: () => import('../pages/config/index.vue'),
      meta: {
        title: '系统管理'
      }
    },
    {
      path: '/schedulingFeedback',
      name: 'SchedulingFeedback',
      component: () => import('../pages/schedulingFeedback/index.vue'),
      meta: {
        title: '排班问题反馈'
      }
    },
    {
      path: '/test',
      name: 'Test',
      component: () => import('../pages/test/test.vue'),
      meta: {
        title: '测试'
      }
    }
  ]
})