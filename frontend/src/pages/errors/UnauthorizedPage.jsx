import { useNavigate } from 'react-router-dom'
export default function UnauthorizedPage() {
  const navigate = useNavigate()
  return <div className="min-h-screen flex flex-col items-center justify-center gap-4"><p className="text-6xl font-bold text-gray-300">403</p><p className="text-gray-600 font-medium">You don't have permission to access this page</p><button className="btn-primary" onClick={()=>navigate('/dashboard')}>Go Home</button></div>
}
