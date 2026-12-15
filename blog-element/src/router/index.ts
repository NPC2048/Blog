import { createRouter, createWebHistory, type RouteRecordRaw } from 'vue-router'

const routes: RouteRecordRaw[] = [
  {
    path: '/',
    name: 'blogList',
    component: () => import('@/views/BlogList.vue'),
  },
  {
    path: '/login',
    name: 'login',
    component: () => import('@/views/user/Login.vue'),
  },
  {
    path: '/register',
    name: 'register',
    component: () => import('@/views/user/Register.vue'),
  },
]

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes,
})

export default router
