import { createRouter, createWebHashHistory } from 'vue-router'

const router = createRouter({
  history: createWebHashHistory(),
  routes: [
    {
      path: '/',
      redirect: '/login'
    },
    {
      path: '/login',
      name: 'Login',
      component: () => import('../pages/login.vue')
    },
    {
      path: '/index',
      name: 'Index',
      component: () => import('../pages/index.vue')
    }
  ]
})

export default router