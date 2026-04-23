import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '../stores/auth'
import type { Role } from '../api/types'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: () => import('../views/HomeView.vue'),
      meta: { requiresAuth: true },
    },
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/LoginView.vue'),
    },
    {
      path: '/register',
      name: 'register',
      component: () => import('../views/RegisterView.vue'),
    },
    {
      path: '/counselors',
      name: 'counselors',
      component: () => import('../views/CounselorListView.vue'),
      meta: { requiresAuth: true, roles: ['USER', 'COUNSELOR'] as Role[] },
    },
    {
      path: '/counselors/:id',
      name: 'counselor-detail',
      component: () => import('../views/CounselorDetailView.vue'),
      meta: { requiresAuth: true, roles: ['USER', 'COUNSELOR'] as Role[] },
    },
    {
      path: '/counselor/profile',
      name: 'counselor-profile',
      component: () => import('../views/CounselorProfileView.vue'),
      meta: { requiresAuth: true, roles: ['COUNSELOR'] as Role[] },
    },
    {
      path: '/admin/counselors',
      name: 'admin-counselors',
      component: () => import('../views/AdminCounselorReviewView.vue'),
      meta: { requiresAuth: true, roles: ['ADMIN'] as Role[] },
    },
  ],
})

router.beforeEach((to) => {
  const auth = useAuthStore()
  if (to.name === 'login' || to.name === 'register') {
    if (auth.isLoggedIn) {
      if (auth.role === 'ADMIN') return { name: 'admin-counselors' }
      return { name: 'counselors' }
    }
    return true
  }
  if (to.meta.requiresAuth && !auth.isLoggedIn) {
    return { name: 'login', query: { redirect: to.fullPath } }
  }
  const roles = to.meta.roles as Role[] | undefined
  if (roles?.length && auth.role && !roles.includes(auth.role)) {
    if (auth.role === 'ADMIN') return { name: 'admin-counselors' }
    return { name: 'counselors' }
  }
  return true
})

export default router
