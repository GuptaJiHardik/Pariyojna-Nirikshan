import { useState } from 'react'
import { Bell, Menu, Search } from 'lucide-react'
import { useSelector } from 'react-redux'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../../hooks/useAuth.js'

export function Topbar({ onToggleSidebar, pageTitle }) {
  const { unread } = useSelector(s => s.notification)
  const { user } = useAuth()
  const navigate = useNavigate()

  return (
    <header className="h-16 bg-white border-b border-gray-200 flex items-center px-4 gap-4 sticky top-0 z-30">
      <button onClick={onToggleSidebar} className="p-2 rounded-lg hover:bg-gray-100 transition-colors">
        <Menu className="w-5 h-5 text-gray-600" />
      </button>
      <h1 className="font-semibold text-gray-900 text-lg hidden sm:block">{pageTitle}</h1>
      <div className="flex-1" />
      <button onClick={() => navigate('/notifications')} className="relative p-2 rounded-lg hover:bg-gray-100 transition-colors">
        <Bell className="w-5 h-5 text-gray-600" />
        {unread > 0 && <span className="absolute top-1 right-1 w-4 h-4 bg-red-500 text-white text-xs rounded-full flex items-center justify-center leading-none">{unread > 9 ? '9+' : unread}</span>}
      </button>
      <div className="w-8 h-8 bg-blue-600 rounded-full flex items-center justify-center text-white font-semibold text-sm">
        {user?.fullName?.[0] || 'U'}
      </div>
    </header>
  )
}
