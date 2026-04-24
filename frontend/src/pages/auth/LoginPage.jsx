import { useState } from 'react'
import { useNavigate, Link } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { useForm } from 'react-hook-form'
import toast from 'react-hot-toast'
import { Eye, EyeOff, Lock, User } from 'lucide-react'
import { authApi } from '../../api/authApi.js'
import { setAuth } from '../../store/slices/authSlice.js'
import { Spinner } from '../../components/common/Spinner.jsx'

export default function LoginPage() {
  const [show, setShow] = useState(false)
  const dispatch = useDispatch()
  const navigate = useNavigate()
  const { register, handleSubmit, formState: { errors, isSubmitting } } = useForm()

  const onSubmit = async (data) => {
    try {
      const res = await authApi.login({ usernameOrEmail: data.usernameOrEmail, password: data.password })
      dispatch(setAuth(res.data.data))
      toast.success('Welcome back!')
      navigate('/dashboard')
    } catch(err) {
      toast.error(err.response?.data?.message || 'Login failed. Check your credentials.')
    }
  }

  return (
    <div>
      <h2 className="text-xl font-bold text-gray-900 mb-6">Sign In</h2>
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-4">
        <div>
          <label className="label">Username or Email</label>
          <div className="relative">
            <User className="absolute left-3 top-2.5 w-4 h-4 text-gray-400" />
            <input {...register('usernameOrEmail', { required: 'Required' })} className="input pl-10" placeholder="admin or admin@pariyojna.gov.in"/>
          </div>
          {errors.usernameOrEmail && <p className="text-red-500 text-xs mt-1">{errors.usernameOrEmail.message}</p>}
        </div>
        <div>
          <label className="label">Password</label>
          <div className="relative">
            <Lock className="absolute left-3 top-2.5 w-4 h-4 text-gray-400" />
            <input {...register('password', { required: 'Required' })} type={show ? 'text' : 'password'} className="input pl-10 pr-10" placeholder="••••••••"/>
            <button type="button" onClick={() => setShow(s=>!s)} className="absolute right-3 top-2.5 text-gray-400 hover:text-gray-600">
              {show ? <EyeOff className="w-4 h-4"/> : <Eye className="w-4 h-4"/>}
            </button>
          </div>
          {errors.password && <p className="text-red-500 text-xs mt-1">{errors.password.message}</p>}
        </div>
        <button type="submit" disabled={isSubmitting} className="btn-primary w-full justify-center py-2.5">
          {isSubmitting ? <Spinner size="sm" /> : 'Sign In'}
        </button>
      </form>
      <p className="text-center text-sm text-gray-500 mt-4">
        No account? <Link to="/register" className="text-blue-600 hover:underline font-medium">Register</Link>
      </p>
      <div className="mt-4 p-3 bg-blue-50 rounded-lg text-xs text-blue-700">
        <strong>Demo:</strong> admin / Admin@123
      </div>
    </div>
  )
}
