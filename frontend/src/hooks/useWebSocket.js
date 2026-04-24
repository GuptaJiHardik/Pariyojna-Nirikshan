import { useEffect, useRef } from 'react'
import { Client } from '@stomp/stompjs'
import SockJS from 'sockjs-client'
import { useDispatch } from 'react-redux'
import { useAuth } from './useAuth.js'
import { addNotification, incrementUnread } from '../store/slices/notificationSlice.js'

export function useWebSocket() {
  const { accessToken, user } = useAuth()
  const dispatch = useDispatch()
  const client = useRef(null)

  useEffect(() => {
    if (!accessToken || !user) return
    client.current = new Client({
      webSocketFactory: () => new SockJS(import.meta.env.VITE_WS_URL || '/ws'),
      connectHeaders: { Authorization: `Bearer ${accessToken}` },
      onConnect: () => {
        client.current.subscribe(`/user/queue/notifications`, msg => {
          const n = JSON.parse(msg.body)
          dispatch(addNotification(n))
          dispatch(incrementUnread())
        })
      },
      reconnectDelay: 5000,
      onStompError: (f) => console.warn('WS error', f)
    })
    client.current.activate()
    return () => client.current?.deactivate()
  }, [accessToken])
}
