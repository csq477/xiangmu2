import http from './http'
import type { ApiResponse, AuthPayload, Role } from './types'

export async function login(username: string, password: string) {
  const { data } = await http.post<ApiResponse<AuthPayload>>('/auth/login', { username, password })
  return data.data!
}

export async function register(username: string, password: string, role: Role) {
  const { data } = await http.post<ApiResponse<AuthPayload>>('/auth/register', { username, password, role })
  return data.data!
}
