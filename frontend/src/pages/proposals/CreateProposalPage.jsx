import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useForm } from 'react-hook-form'
import toast from 'react-hot-toast'
import { ChevronLeft } from 'lucide-react'
import { proposalApi } from '../../api/proposalApi.js'
import { schemeApi } from '../../api/schemeApi.js'
import { Spinner } from '../../components/common/Spinner.jsx'

export default function CreateProposalPage() {
  const navigate = useNavigate()
  const [schemes, setSchemes] = useState([])
  const { register, handleSubmit, formState: { errors, isSubmitting } } = useForm({ defaultValues: { priority: 'NORMAL' } })
  useEffect(() => { schemeApi.list().then(r => setSchemes(r.data.data)).catch(()=>{}) }, [])

  const onSubmit = async (data) => {
    try {
      const res = await proposalApi.create({ ...data, schemeId: Number(data.schemeId), estimatedBudget: data.estimatedBudget ? Number(data.estimatedBudget) : null })
      toast.success('Proposal created as Draft')
      navigate(`/proposals/${res.data.data.id}`)
    } catch(err) { toast.error(err.response?.data?.message || 'Failed to create proposal') }
  }

  return (
    <div className="max-w-3xl mx-auto space-y-6">
      <div className="flex items-center gap-3">
        <button onClick={() => navigate(-1)} className="btn-secondary px-3"><ChevronLeft className="w-4 h-4"/></button>
        <div><h2 className="text-2xl font-bold text-gray-900">New Proposal</h2><p className="text-gray-500 text-sm">Fill in the details below</p></div>
      </div>
      <form onSubmit={handleSubmit(onSubmit)} className="card p-6 space-y-5">
        <div>
          <label className="label">Proposal Title *</label>
          <input {...register('title',{required:'Title is required',maxLength:{value:300,message:'Max 300 chars'}})} className="input" placeholder="Enter a clear, concise title"/>
          {errors.title && <p className="text-red-500 text-xs mt-1">{errors.title.message}</p>}
        </div>
        <div>
          <label className="label">Scheme *</label>
          <select {...register('schemeId',{required:'Select a scheme'})} className="input">
            <option value="">Select Scheme</option>
            {schemes.map(s => <option key={s.id} value={s.id}>{s.name} ({s.code})</option>)}
          </select>
          {errors.schemeId && <p className="text-red-500 text-xs mt-1">{errors.schemeId.message}</p>}
        </div>
        <div>
          <label className="label">Description *</label>
          <textarea {...register('description',{required:'Description is required'})} rows={4} className="input resize-none" placeholder="Detailed description of the proposal..."/>
          {errors.description && <p className="text-red-500 text-xs mt-1">{errors.description.message}</p>}
        </div>
        <div>
          <label className="label">Objectives</label>
          <textarea {...register('objectives')} rows={3} className="input resize-none" placeholder="Key objectives to be achieved..."/>
        </div>
        <div>
          <label className="label">Expected Outcome</label>
          <textarea {...register('expectedOutcome')} rows={3} className="input resize-none" placeholder="What outcomes are expected?"/>
        </div>
        <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
          <div>
            <label className="label">Estimated Budget (₹)</label>
            <input {...register('estimatedBudget')} type="number" className="input" placeholder="e.g. 5000000"/>
          </div>
          <div>
            <label className="label">Priority</label>
            <select {...register('priority')} className="input">
              <option value="LOW">Low</option><option value="NORMAL">Normal</option>
              <option value="HIGH">High</option><option value="URGENT">Urgent</option>
            </select>
          </div>
          <div>
            <label className="label">Deadline Date</label>
            <input {...register('deadlineDate')} type="date" className="input"/>
          </div>
        </div>
        <div className="flex gap-3 pt-2">
          <button type="button" onClick={() => navigate(-1)} className="btn-secondary flex-1">Cancel</button>
          <button type="submit" disabled={isSubmitting} className="btn-primary flex-1 justify-center">
            {isSubmitting ? <Spinner size="sm"/> : 'Save as Draft'}
          </button>
        </div>
      </form>
    </div>
  )
}
