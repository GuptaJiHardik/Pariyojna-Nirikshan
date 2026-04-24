import api from './axios.js'
export const ministryApi = {
  list: () => api.get('/ministries'),
  getById: (id) => api.get(`/ministries/${id}`),
  create: (data) => api.post('/ministries', data),
  update: (id, data) => api.put(`/ministries/${id}`, data)
}
