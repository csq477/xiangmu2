import { defineStore } from 'pinia'
import { computed, ref } from 'vue'
import type { Role } from '../api/types'

const LS_KEY = 'qualify_auth'

function loadFromStorage() {
  try {
    const raw = localStorage.getItem(LS_KEY)
    if (!raw) return null
    return JSON.parse(raw) as { token: string; userId: number; username: string; role: Role }
  } catch {
    return null
  }
}

export const useAuthStore = defineStore('auth', () => {
  const saved = loadFromStorage()
  const token = ref<string | null>(saved?.token ?? null)
  const userId = ref<number | null>(saved?.userId ?? null)
  const username = ref<string | null>(saved?.username ?? null)
  const role = ref<Role | null>(saved?.role ?? null)

  const isLoggedIn = computed(() => !!token.value)

  function persist() {
    if (!token.value || userId.value == null || !username.value || !role.value) {
      localStorage.removeItem(LS_KEY)
      return
    }
    localStorage.setItem(
      LS_KEY,
      JSON.stringify({
        token: token.value,
        userId: userId.value,
        username: username.value,
        role: role.value,
      }),
    )
  }

  function setSession(payload: { token: string; userId: number; username: string; role: Role }) {
    token.value = payload.token
    userId.value = payload.userId
    username.value = payload.username
    role.value = payload.role
    persist()
  }

  function clear() {
    token.value = null
    userId.value = null
    username.value = null
    role.value = null
    localStorage.removeItem(LS_KEY)
  }

  return { token, userId, username, role, isLoggedIn, setSession, clear }
})
