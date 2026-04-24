import { createSlice } from '@reduxjs/toolkit'
const raw = localStorage.getItem('pn_auth')
const init = raw ? JSON.parse(raw) : { accessToken:null, refreshToken:null, user:null, isAuthenticated:false }
const authSlice = createSlice({
  name: 'auth',
  initialState: init,
  reducers: {
    setAuth(state, { payload }) {
      state.accessToken = payload.accessToken
      state.refreshToken = payload.refreshToken
      state.user = { id:payload.userId, username:payload.username, email:payload.email, fullName:payload.fullName, roles:payload.roles }
      state.isAuthenticated = true
      localStorage.setItem('pn_auth', JSON.stringify(state))
    },
    setTokens(state, { payload }) {
      state.accessToken = payload.accessToken
      if (payload.refreshToken) state.refreshToken = payload.refreshToken
      localStorage.setItem('pn_auth', JSON.stringify(state))
    },
    logout(state) {
      state.accessToken = null; state.refreshToken = null; state.user = null; state.isAuthenticated = false
      localStorage.removeItem('pn_auth')
    }
  }
})
export const { setAuth, setTokens, logout } = authSlice.actions
export default authSlice.reducer
