import api from './axios.js'
export const dashboardApi = {
  stats: () => api.get('/dashboard/stats'),
  overdue: () => api.get('/dashboard/overdue')
}
