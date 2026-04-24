import { useState } from 'react'
import { Outlet, useLocation } from 'react-router-dom'
import { Sidebar } from '../components/common/Sidebar.jsx'
import { Topbar } from '../components/common/Topbar.jsx'
import { useWebSocket } from '../hooks/useWebSocket.js'

const TITLES = {
  '/dashboard': 'Dashboard', '/proposals': 'Proposals', '/my-proposals': 'My Proposals',
  '/users': 'Users', '/ministries': 'Ministries', '/schemes': 'Schemes',
  '/reports': 'Reports', '/admin/audit-logs': 'Audit Logs', '/admin/settings': 'Settings',
  '/profile': 'My Profile'
}

export default function MainLayout() {
  const [collapsed, setCollapsed] = useState(false)
  const location = useLocation()
  useWebSocket()
  const title = TITLES[location.pathname] || 'Pariyojna Nirikshan'
  return (
    <div className="flex min-h-screen bg-gray-50">
      <Sidebar collapsed={collapsed} onClose={() => {}} />
      <div className={`flex-1 flex flex-col transition-all duration-300 ${collapsed ? 'ml-16' : 'ml-64'}`}>
        <Topbar onToggleSidebar={() => setCollapsed(c => !c)} pageTitle={title} />
        <main className="flex-1 p-6">
          <Outlet />
        </main>
      </div>
    </div>
  )
}
