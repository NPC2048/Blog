import axios, { type AxiosError, type InternalAxiosRequestConfig } from 'axios'
import { ElMessage } from 'element-plus'
import qs from 'qs'

/** 后端统一响应结构 */
export interface ApiResult<T = unknown> {
  state: boolean
  msg: string
  data: T
}

const TOKEN_KEY = 'blog-admin-token'

export function getToken(): string {
  return localStorage.getItem(TOKEN_KEY) ?? ''
}

export function setToken(token: string): void {
  localStorage.setItem(TOKEN_KEY, token)
}

export function clearToken(): void {
  localStorage.removeItem(TOKEN_KEY)
}

export const http = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || 'http://localhost:8091',
  timeout: 7000,
  withCredentials: true,
})

/** 与后端自定义状态码对应的提示文案 */
const ERROR_MESSAGES: Record<number, string> = {
  400: '错误请求',
  401: '未授权，请重新登录',
  403: '拒绝访问',
  404: '未找到该资源',
  405: '请求方法错误',
  408: '请求超时',
  500: '服务器错误',
  501: '网络未实现',
  502: '网络错误',
  503: '服务不可用',
  504: '网络超时',
  505: 'http版本不支持',
  1000: '用户名不能为空',
  1001: '密码不能为空',
  1002: '用户名或密码错误',
}

http.interceptors.request.use((config: InternalAxiosRequestConfig) => {
  config.headers.set('Content-Type', 'application/x-www-form-urlencoded')

  const token = getToken()
  if (token) {
    config.headers.set('Authorization', token)
  }

  return config
})

http.interceptors.response.use(
  (response) => {
    const result = response.data as ApiResult<unknown>
    if (!result.state) {
      ElMessage.error(result.msg)
      return Promise.reject(new Error(result.msg))
    }
    return response
  },
  (error: AxiosError) => {
    const status = error.response?.status
    if (status === undefined) {
      ElMessage.error(`连接错误: ${error.message}`)
    } else {
      ElMessage.error(ERROR_MESSAGES[status] ?? '连接错误')
    }
    if (status === 401) {
      clearToken()
      if (window.location.pathname !== '/login') {
        const redirect = encodeURIComponent(window.location.pathname + window.location.search)
        window.location.assign(`/login?redirect=${redirect}`)
      }
    }
    return Promise.reject(error.response ?? error)
  },
)

/** GET 请求，直接返回后端 data 字段 */
export async function get<T>(url: string, params: Record<string, unknown> = {}): Promise<T> {
  const response = await http.get<ApiResult<T>>(url, { params })
  return response.data.data
}

/** POST 请求（application/x-www-form-urlencoded），直接返回后端 data 字段 */
export async function post<T>(url: string, data: Record<string, unknown> = {}): Promise<T> {
  const response = await http.post<ApiResult<T>>(url, qs.stringify(data))
  return response.data.data
}
