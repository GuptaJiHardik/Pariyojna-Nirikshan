import { Navigate, Outlet } from 'react-router-dom'
import { useAuth } from '../hooks/useAuth.js'
import { Landmark } from 'lucide-react'
export default function AuthLayout() {
  const { isAuthenticated } = useAuth()
  if (isAuthenticated) return <Navigate to="/dashboard" replace />
  return (
    <div className="min-h-screen bg-gradient-to-br from-blue-50 via-white to-indigo-50 flex items-center justify-center p-4">
      <div className="w-full max-w-md">
        <div className="text-center mb-8">
          <div className="inline-flex items-center justify-center w-14 h-14 bg-blue-600 rounded-2xl mb-4 shadow-lg">
            <Landmark className="w-7 h-7 text-white" />
          </div>
          <h1 className="text-2xl font-bold text-gray-900">Pariyojna Nirikshan</h1>
          <p className="text-gray-500 text-sm mt-1">Proposal Monitoring & Tracking System</p>
          <p className="text-blue-600 text-xs font-medium mt-1">Ministry of Tourism, Govt. of India</p>
        </div>
        <div className="card p-8 shadow-xl">
          <Outlet />
        </div>
      </div>
    </div>
  )
}
