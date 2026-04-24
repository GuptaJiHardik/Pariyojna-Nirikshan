import { useNavigate } from 'react-router-dom'
export default function NotFoundPage() {
  const navigate = useNavigate()
  return <div className="min-h-screen flex flex-col items-center justify-center gap-4"><p className="text-6xl font-bold text-gray-300">404</p><p className="text-gray-600 font-medium">Page not found</p><button className="btn-primary" onClick={()=>navigate('/dashboard')}>Go Home</button></div>
}
