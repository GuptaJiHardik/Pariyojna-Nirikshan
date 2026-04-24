import api from './axios.js'
export const proposalApi = {
  list: (params) => api.get('/proposals', { params }),
  my: (params) => api.get('/proposals/my', { params }),
  getById: (id) => api.get(`/proposals/${id}`),
  create: (data) => api.post('/proposals', data),
  changeStatus: (id, data) => api.patch(`/proposals/${id}/status`, data),
  assign: (id, data) => api.patch(`/proposals/${id}/assign`, data),
  getComments: (id) => api.get(`/proposals/${id}/comments`),
  addComment: (id, data) => api.post(`/proposals/${id}/comments`, data),
  getDocuments: (id) => api.get(`/proposals/${id}/documents`),
  uploadDocument: (id, formData) => api.post(`/proposals/${id}/documents`, formData, { headers: { 'Content-Type': 'multipart/form-data' } }),
}
