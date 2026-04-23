import axios from 'axios'
import { useAuthStore } from '../stores/auth'
import type { ApiResponse } from './types'

const http = axios.create({
  baseURL: '/api',
  timeout: 20000,
})

http.interceptors.request.use((config) => {
  const auth = useAuthStore()
  if (auth.token) {
    config.headers.Authorization = `Bearer ${auth.token}`
  }
  return config
})

http.interceptors.response.use(
  (res) => {
    const body = res.data as ApiResponse<unknown>
    if (body && typeof body.code === 'number' && body.code !== 0) {
      return Promise.reject(new Error(body.message || '请求失败'))
    }
    return res
  },
  async (err) => {
    if (err.response?.status === 401) {
      const auth = useAuthStore()
      auth.clear()
      const { default: r } = await import('../router')
      const cur = r.currentRoute.value
      if (cur.meta.requiresAuth) {
        await r.replace({ name: 'login', query: { redirect: cur.fullPath } })
      }
    }
    const msg =
      err.response?.data?.message ||
      err.response?.data?.error ||
      err.message ||
      '网络错误'
    return Promise.reject(new Error(msg))
  },
)

export default http
