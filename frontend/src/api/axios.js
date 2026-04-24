import axios from 'axios'
import { store } from '../store/index.js'
import { logout, setTokens } from '../store/slices/authSlice.js'

const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || '/api/v1',
  timeout: 30000
})

api.interceptors.request.use(config => {
  const token = store.getState().auth.accessToken
  if (token) config.headers.Authorization = `Bearer ${token}`
  return config
})

let refreshing = false
let queue = []

api.interceptors.response.use(
  r => r,
  async error => {
    const orig = error.config
    if (error.response?.status === 401 && !orig._retry) {
      if (refreshing) return new Promise((res, rej) => queue.push({ res, rej })).then(t => { orig.headers.Authorization = `Bearer ${t}`; return api(orig) })
      orig._retry = true; refreshing = true
      try {
        const rt = store.getState().auth.refreshToken
        const { data } = await axios.post(`${api.defaults.baseURL}/auth/refresh`, { refreshToken: rt })
        store.dispatch(setTokens(data.data))
        queue.forEach(p => p.res(data.data.accessToken)); queue = []
        orig.headers.Authorization = `Bearer ${data.data.accessToken}`
        return api(orig)
      } catch(e) {
        queue.forEach(p => p.rej(e)); queue = []
        store.dispatch(logout())
        window.location.href = '/login'
      } finally { refreshing = false }
    }
    return Promise.reject(error)
  }
)
export default api
