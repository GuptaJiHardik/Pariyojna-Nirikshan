import { NavLink, useNavigate } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { logout } from '../../store/slices/authSlice.js'
import { useAuth } from '../../hooks/useAuth.js'
import { ROLES } from '../../constants/roles.js'
import { LayoutDashboard, FileText, FolderOpen, Users, Building2, Tags, BarChart2, Shield, Settings, LogOut, Landmark } from 'lucide-react'

const NAV = [
  { label:'Dashboard',     to:'/dashboard',       icon:LayoutDashboard, roles:[] },
  { label:'All Proposals', to:'/proposals',        icon:FileText,        roles:[] },
  { label:'My Proposals',  to:'/my-proposals',     icon:FolderOpen,      roles:[ROLES.OFFICER] },
  { label:'Users',         to:'/users',            icon:Users,           roles:[ROLES.ADMIN] },
  { label:'Ministries',    to:'/ministries',       icon:Building2,       roles:[] },
  { label:'Schemes',       to:'/schemes',          icon:Tags,            roles:[] },
  { label:'Reports',       to:'/reports',          icon:BarChart2,       roles:[ROLES.ADMIN, ROLES.DECISION_MAKER] },
  { label:'Audit Logs',    to:'/admin/audit-logs', icon:Shield,          roles:[ROLES.ADMIN] },
  { label:'Settings',      to:'/admin/settings',   icon:Settings,        roles:[ROLES.ADMIN] },
]

export function Sidebar({ collapsed, onClose }) {
  const { user, hasRole } = useAuth()
  const dispatch = useDispatch()
  const navigate = useNavigate()
  const visible = NAV.filter(n => n.roles.length === 0 || n.roles.some(r => hasRole(r)))
  const doLogout = () => { dispatch(logout()); navigate('/login') }

  return (
    <aside className={`fixed inset-y-0 left-0 z-40 flex flex-col bg-gray-900 text-white transition-all duration-300 ${collapsed ? 'w-16' : 'w-64'}`}>
      <div className="flex items-center gap-3 px-4 py-5 border-b border-gray-700">
        <div className="w-8 h-8 bg-blue-600 rounded-lg flex items-center justify-center flex-shrink-0">
          <Landmark className="w-4 h-4 text-white" />
        </div>
        {!collapsed && <div><p className="font-bold text-sm leading-tight">Pariyojna Nirikshan</p><p className="text-xs text-gray-400">Ministry of Tourism</p></div>}
      </div>

      <nav className="flex-1 p-2 space-y-0.5 overflow-y-auto">
        {visible.map(n => (
          <NavLink key={n.to} to={n.to} onClick={onClose}
            className={({ isActive }) => `flex items-center gap-3 px-3 py-2.5 rounded-lg text-sm transition-colors ${isActive ? 'bg-blue-600 text-white' : 'text-gray-400 hover:bg-gray-800 hover:text-white'}`}>
            <n.icon className="w-4 h-4 flex-shrink-0" />
            {!collapsed && <span>{n.label}</span>}
          </NavLink>
        ))}
      </nav>

      <div className="p-2 border-t border-gray-700">
        {!collapsed && <div className="px-3 py-2 mb-1"><p className="text-xs font-medium text-white truncate">{user?.fullName}</p><p className="text-xs text-gray-400 truncate">{user?.email}</p></div>}
        <button onClick={doLogout} className="flex items-center gap-3 px-3 py-2.5 w-full rounded-lg text-sm text-gray-400 hover:bg-gray-800 hover:text-white transition-colors">
          <LogOut className="w-4 h-4 flex-shrink-0" />{!collapsed && 'Logout'}
        </button>
      </div>
    </aside>
  )
}
