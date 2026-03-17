import Vue from 'vue'
import Router from 'vue-router'

Vue.use(Router)

export default new Router({
  mode: 'history',
  base: process.env.BASE_URL,
  routes: [
    {
      path: '/',
      redirect: '/login'
    },
    {
      path: '/login',
      name: 'Login',
      component: () => import('@/views/login/index'),
      meta: {
        title: '登录',
        keepAlive: false
      }
    },
    {
      path: '/home',
      name: 'Home',
      component: () => import('@/views/home/index'),
      meta: {
        title: '首页',
        keepAlive: true
      }
    },
    {
      path: '/user',
      name: 'User',
      component: () => import('@/views/system/user/index'),
      meta: {
        title: '用户管理',
        keepAlive: true
      }
    },
    {
      path: '/profile',
      name: 'Profile',
      component: () => import('@/views/system/user/profile/index'),
      meta: {
        title: '个人信息',
        keepAlive: true
      }
    },
    {
      path: '/config',
      name: 'Config',
      component: () => import('@/views/system/config/index'),
      meta: {
        title: '系统设置',
        keepAlive: true
      }
    },
    {
      path: '/doctor',
      name: 'Doctor',
      component: () => import('@/views/doctor/index'),
      meta: {
        title: '医生管理',
        keepAlive: true
      }
    },
    {
      path: '/scheduling',
      name: 'Scheduling',
      component: () => import('@/views/scheduling/index'),
      meta: {
        title: '排班管理',
        keepAlive: true
      }
    },
    {
      path: '/schedulingType',
      name: 'SchedulingType',
      component: () => import('@/views/schedulingType/index'),
      meta: {
        title: '排班类型管理',
        keepAlive: true
      }
    },
    {
      path: '/schedulingWish',
      name: 'SchedulingWish',
      component: () => import('@/views/schedulingWish/index'),
      meta: {
        title: '排班意愿管理',
        keepAlive: true
      }
    },
    {
      path: '/schedulingChange',
      name: 'SchedulingChange',
      component: () => import('@/views/schedulingChange/index'),
      meta: {
        title: '调班申请',
        keepAlive: true
      }
    },
    {
      path: '/attendance',
      name: 'Attendance',
      component: () => import('@/views/attendance/index'),
      meta: {
        title: '考勤管理',
        keepAlive: true
      }
    },
    {
      path: '/workload',
      name: 'Workload',
      component: () => import('@/views/workload/index'),
      meta: {
        title: '工作量管理',
        keepAlive: true
      }
    },
    {
      path: '/attendanceStatistics',
      name: 'AttendanceStatistics',
      component: () => import('@/views/attendanceStatistics/index'),
      meta: {
        title: '考勤统计',
        keepAlive: true
      }
    },
    {
      path: '/department',
      name: 'Department',
      component: () => import('@/views/department/index'),
      meta: {
        title: '科室管理',
        keepAlive: true
      }
    },
    {
      path: '/collect',
      name: 'Collect',
      component: () => import('@/views/collect/index'),
      meta: {
        title: '收藏管理',
        keepAlive: true
      }
    },
    {
      path: '/work',
      name: 'Work',
      component: () => import('@/views/work/index'),
      meta: {
        title: '工作管理',
        keepAlive: true
      }
    },
    {
      path: '*',
      redirect: '/404',
      hidden: true
    },
    {
      path: '/404',
      name: '404',
      component: () => import('@/views/error/404'),
      meta: {
        title: '404',
        keepAlive: false
      }
    }
  ]
})
