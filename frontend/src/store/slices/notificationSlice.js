import { createSlice } from '@reduxjs/toolkit'
const slice = createSlice({
  name: 'notification',
  initialState: { unread: 0, items: [] },
  reducers: {
    setUnread(state, { payload }) { state.unread = payload },
    incrementUnread(state) { state.unread++ },
    addNotification(state, { payload }) { state.items.unshift(payload) },
    markAllRead(state) { state.unread = 0 }
  }
})
export const { setUnread, incrementUnread, addNotification, markAllRead } = slice.actions
export default slice.reducer
