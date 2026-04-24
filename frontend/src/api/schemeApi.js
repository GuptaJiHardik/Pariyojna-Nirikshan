import api from './axios.js'
export const schemeApi = {
  list: () => api.get('/schemes'),
  getByMinistry: (id) => api.get(`/schemes/ministry/${id}`)
}
