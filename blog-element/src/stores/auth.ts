import { defineStore } from 'pinia'
import { ref } from 'vue'

import { clearToken, getToken, setToken } from '@/api/http'

/** 登录态：token 同时写入 localStorage，刷新后仍可带上 Authorization */
export const useAuthStore = defineStore('auth', () => {
  const token = ref(getToken())

  function saveToken(value: string): void {
    token.value = value
    setToken(value)
  }

  function reset(): void {
    token.value = ''
    clearToken()
  }

  return { token, saveToken, reset }
})
