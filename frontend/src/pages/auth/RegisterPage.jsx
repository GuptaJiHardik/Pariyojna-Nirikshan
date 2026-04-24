import { useNavigate, Link } from 'react-router-dom'
import { useDispatch } from 'react-redux'
import { useForm } from 'react-hook-form'
import { useState, useEffect } from 'react'
import toast from 'react-hot-toast'
import { authApi } from '../../api/authApi.js'
import { ministryApi } from '../../api/ministryApi.js'
import { setAuth } from '../../store/slices/authSlice.js'
import { Spinner } from '../../components/common/Spinner.jsx'

export default function RegisterPage() {
  const dispatch = useDispatch(); const navigate = useNavigate()
  const [ministries, setMinistries] = useState([])
  const { register, handleSubmit, formState: { errors, isSubmitting } } = useForm()
  useEffect(() => { ministryApi.list().then(r => setMinistries(r.data.data)).catch(()=>{}) }, [])
  const onSubmit = async (data) => {
    try {
      const res = await authApi.register(data)
      //dispatch(setAuth(res.data.data))
      toast.success('Account created!')
      navigate('/login')
    } catch(err) { toast.error(err.response?.data?.message || 'Registration failed') }
  }
  return (
    <div>
      <h2 className="text-xl font-bold text-gray-900 mb-6">Create Account</h2>
      <form onSubmit={handleSubmit(onSubmit)} className="space-y-3">
        <div className="grid grid-cols-2 gap-3">
          <div><label className="label">First Name</label><input {...register('firstName',{required:'Required'})} className="input" placeholder="First"/>{errors.firstName&&<p className="text-red-500 text-xs mt-1">{errors.firstName.message}</p>}</div>
          <div><label className="label">Last Name</label><input {...register('lastName',{required:'Required'})} className="input" placeholder="Last"/>{errors.lastName&&<p className="text-red-500 text-xs mt-1">{errors.lastName.message}</p>}</div>
        </div>
        <div><label className="label">Username</label><input {...register('username',{required:'Required',minLength:{value:3,message:'Min 3 chars'}})} className="input" placeholder="username"/></div>
        <div><label className="label">Email</label><input {...register('email',{required:'Required'})} type="email" className="input" placeholder="you@ministry.gov.in"/></div>
        <div><label className="label">Password</label><input {...register('password',{required:'Required',minLength:{value:8,message:'Min 8 chars'}})} type="password" className="input" placeholder="Min 8 characters"/></div>
        <div><label className="label">Ministry</label><select {...register('ministryId')} className="input"><option value="">Select Ministry</option>{ministries.map(m=><option key={m.id} value={m.id}>{m.name}</option>)}</select></div>
        <div><label className="label">Designation</label><input {...register('designation')} className="input" placeholder="Your designation"/></div>
        <button type="submit" disabled={isSubmitting} className="btn-primary w-full justify-center py-2.5">{isSubmitting?<Spinner size="sm"/>:'Register'}</button>
      </form>
      <p className="text-center text-sm text-gray-500 mt-4">Have an account? <Link to="/login" className="text-blue-600 hover:underline font-medium">Sign In</Link></p>
    </div>
  )
}
