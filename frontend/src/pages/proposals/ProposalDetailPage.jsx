import { useEffect, useState } from 'react'
import { useParams, useNavigate } from 'react-router-dom'
import toast from 'react-hot-toast'
import { ChevronLeft, Send, CheckCircle, XCircle, Eye, UserCheck, MessageSquare, Paperclip, Clock, AlertTriangle } from 'lucide-react'
import { proposalApi } from '../../api/proposalApi.js'
import { userApi } from '../../api/userApi.js'
import { StatusBadge, PriorityBadge } from '../../components/common/StatusBadge.jsx'
import { PageLoader, Spinner } from '../../components/common/Spinner.jsx'
import { ConfirmDialog } from '../../components/common/ConfirmDialog.jsx'
import { useAuth } from '../../hooks/useAuth.js'
import { ROLES } from '../../constants/roles.js'
import dayjs from 'dayjs'

const CURRENCY = new Intl.NumberFormat('en-IN', { style:'currency', currency:'INR', maximumFractionDigits:0 })

export default function ProposalDetailPage() {
  const { id } = useParams(); const navigate = useNavigate()
  const { isAdmin, isReviewer, isOfficer, user } = useAuth()
  const [proposal, setProposal] = useState(null)
  const [loading, setLoading] = useState(true)
  const [comments, setComments] = useState([])
  const [newComment, setNewComment] = useState('')
  const [reviewers, setReviewers] = useState([])
  const [tab, setTab] = useState('details')
  const [statusModal, setStatusModal] = useState(false)
  const [selectedStatus, setSelectedStatus] = useState('')
  const [remark, setRemark] = useState('')
  const [approvedBudget, setApprovedBudget] = useState('')
  const [submitting, setSubmitting] = useState(false)
  const [assignModal, setAssignModal] = useState(false)
  const [selectedReviewer, setSelectedReviewer] = useState('')

  const load = () => {
    proposalApi.getById(id).then(r => { setProposal(r.data.data); setLoading(false) })
    proposalApi.getComments(id).then(r => setComments(r.data.data))
  }

  useEffect(() => {
    load()
    if (isAdmin) userApi.reviewers().then(r => setReviewers(r.data.data))
  }, [id])

  const doChangeStatus = async () => {
    if (!selectedStatus) return
    setSubmitting(true)
    try {
      await proposalApi.changeStatus(id, { newStatus: selectedStatus, remark, approvedBudget: approvedBudget ? Number(approvedBudget) : null })
      toast.success('Status updated')
      setStatusModal(false); setSelectedStatus(''); setRemark(''); setApprovedBudget('')
      load()
    } catch(err) { toast.error(err.response?.data?.message || 'Failed to update status') }
    finally { setSubmitting(false) }
  }

  const doAssign = async () => {
    if (!selectedReviewer) return
    try {
      await proposalApi.assign(id, { reviewerId: Number(selectedReviewer) })
      toast.success('Reviewer assigned'); setAssignModal(false); load()
    } catch(err) { toast.error(err.response?.data?.message || 'Failed to assign') }
  }

  const doComment = async () => {
    if (!newComment.trim()) return
    try {
      await proposalApi.addComment(id, { commentText: newComment })
      setNewComment(''); load()
      toast.success('Comment added')
    } catch(err) { toast.error('Failed to add comment') }
  }

  if (loading) return <PageLoader />
  if (!proposal) return <div className="text-center py-16 text-gray-500">Proposal not found</div>
  const p = proposal
  const canSubmit = isOfficer && p.currentStatus === 'DRAFT' && p.submittedById === user?.id
  const canReview = isReviewer && (p.currentStatus === 'RECEIVED' || p.currentStatus === 'UNDER_REVIEW' || p.currentStatus === 'NEEDS_CLARIFICATION')
  const canReceive = isAdmin && p.currentStatus === 'SUBMITTED'

  return (
    <div className="max-w-5xl mx-auto space-y-5">
      <div className="flex items-start gap-3">
        <button onClick={() => navigate(-1)} className="btn-secondary px-3 mt-1"><ChevronLeft className="w-4 h-4"/></button>
        <div className="flex-1">
          <div className="flex flex-wrap items-start gap-3">
            <div className="flex-1"><h2 className="text-xl font-bold text-gray-900">{p.title}</h2><p className="text-sm text-gray-500 mt-0.5">{p.proposalNumber} · {p.ministryName}</p></div>
            <div className="flex flex-wrap gap-2">
              <StatusBadge status={p.currentStatus}/>
              <PriorityBadge priority={p.priority}/>
              {p.isOverdue && <span className="badge bg-red-100 text-red-600">Overdue</span>}
            </div>
          </div>
          <div className="flex flex-wrap gap-2 mt-3">
            {canSubmit && <button className="btn-primary" onClick={() => { setSelectedStatus('SUBMITTED'); setStatusModal(true) }}><Send className="w-4 h-4"/>Submit</button>}
            {canReceive && <button className="btn-primary" onClick={() => { setSelectedStatus('RECEIVED'); setStatusModal(true) }}><CheckCircle className="w-4 h-4"/>Mark Received</button>}
            {canReview && <>
              <button className="btn-primary" onClick={() => { setSelectedStatus('APPROVED'); setStatusModal(true) }}><CheckCircle className="w-4 h-4"/>Approve</button>
              <button className="btn bg-red-600 text-white hover:bg-red-700" onClick={() => { setSelectedStatus('REJECTED'); setStatusModal(true) }}><XCircle className="w-4 h-4"/>Reject</button>
              {p.currentStatus === 'UNDER_REVIEW' && <button className="btn-secondary" onClick={() => { setSelectedStatus('NEEDS_CLARIFICATION'); setStatusModal(true) }}><AlertTriangle className="w-4 h-4"/>Needs Clarification</button>}
            </>}
            {isAdmin && <button className="btn-secondary" onClick={() => setAssignModal(true)}><UserCheck className="w-4 h-4"/>Assign Reviewer</button>}
          </div>
        </div>
      </div>

      <div className="flex border-b border-gray-200 gap-1">
        {['details','timeline','comments','documents'].map(t => (
          <button key={t} onClick={() => setTab(t)} className={`px-4 py-2 text-sm font-medium capitalize border-b-2 -mb-px transition-colors ${tab===t ? 'border-blue-600 text-blue-600' : 'border-transparent text-gray-500 hover:text-gray-700'}`}>{t}</button>
        ))}
      </div>

      {tab === 'details' && (
        <div className="grid grid-cols-1 lg:grid-cols-3 gap-5">
          <div className="lg:col-span-2 card p-6 space-y-5">
            <Section title="Description"><p className="text-gray-700 text-sm whitespace-pre-wrap">{p.description}</p></Section>
            {p.objectives && <Section title="Objectives"><p className="text-gray-700 text-sm whitespace-pre-wrap">{p.objectives}</p></Section>}
            {p.expectedOutcome && <Section title="Expected Outcome"><p className="text-gray-700 text-sm whitespace-pre-wrap">{p.expectedOutcome}</p></Section>}
            {p.rejectionReason && <div className="p-4 bg-red-50 rounded-lg border border-red-100"><p className="text-sm font-medium text-red-700 mb-1">Rejection Reason</p><p className="text-sm text-red-600">{p.rejectionReason}</p></div>}
          </div>
          <div className="space-y-4">
            <div className="card p-4 space-y-3 text-sm">
              <Info label="Scheme" value={p.schemeName}/>
              <Info label="Ministry" value={p.ministryName}/>
              <Info label="Submitted By" value={p.submittedByName}/>
              <Info label="Reviewer" value={p.assignedReviewerName || '—'}/>
              <Info label="Estimated Budget" value={p.estimatedBudget ? CURRENCY.format(p.estimatedBudget) : '—'}/>
              {p.approvedBudget && <Info label="Approved Budget" value={CURRENCY.format(p.approvedBudget)}/>}
              <Info label="Deadline" value={p.deadlineDate ? dayjs(p.deadlineDate).format('DD MMM YYYY') : '—'}/>
              <Info label="Submitted On" value={p.submissionDate ? dayjs(p.submissionDate).format('DD MMM YYYY') : '—'}/>
              <Info label="Created" value={dayjs(p.createdAt).format('DD MMM YYYY HH:mm')}/>
            </div>
          </div>
        </div>
      )}

      {tab === 'timeline' && (
        <div className="card p-6">
          <div className="space-y-4">
            {(p.statusHistory || []).map((h, i) => (
              <div key={h.id} className="flex gap-4">
                <div className="flex flex-col items-center"><div className={`w-3 h-3 rounded-full mt-1 flex-shrink-0 ${i===0?'bg-blue-600':'bg-gray-300'}`}/>{i<p.statusHistory.length-1&&<div className="w-0.5 bg-gray-200 flex-1 mt-1"/>}</div>
                <div className="pb-4">
                  <p className="text-sm font-medium text-gray-900">{h.newStatusDisplay}</p>
                  <p className="text-xs text-gray-500">by {h.changedByName} · {dayjs(h.changedAt).format('DD MMM YYYY HH:mm')}</p>
                  {h.remarks && <p className="text-xs text-gray-600 mt-1 italic">"{h.remarks}"</p>}
                </div>
              </div>
            ))}
          </div>
        </div>
      )}

      {tab === 'comments' && (
        <div className="card p-6 space-y-4">
          <div className="space-y-4">
            {comments.length === 0 && <p className="text-gray-400 text-sm text-center py-4">No comments yet</p>}
            {comments.map(c => (
              <div key={c.id} className="flex gap-3">
                <div className="w-8 h-8 bg-blue-100 rounded-full flex items-center justify-center text-blue-700 font-semibold text-sm flex-shrink-0">{c.authorName?.[0]}</div>
                <div className="flex-1">
                  <div className="flex items-center gap-2"><p className="text-sm font-medium text-gray-900">{c.authorName}</p><p className="text-xs text-gray-400">{dayjs(c.createdAt).fromNow()}</p>{c.isInternal&&<span className="badge bg-amber-100 text-amber-700 text-xs">Internal</span>}</div>
                  <p className="text-sm text-gray-700 mt-0.5">{c.commentText}</p>
                </div>
              </div>
            ))}
          </div>
          <div className="flex gap-2 pt-2 border-t border-gray-100">
            <textarea value={newComment} onChange={e => setNewComment(e.target.value)} rows={2} className="input flex-1 resize-none" placeholder="Add a comment..."/>
            <button onClick={doComment} className="btn-primary self-end"><Send className="w-4 h-4"/></button>
          </div>
        </div>
      )}

      {tab === 'documents' && (
        <div className="card p-6">
          {(p.documents||[]).length === 0 ? <p className="text-gray-400 text-sm text-center py-8">No documents attached</p> : (
            <div className="space-y-2">
              {p.documents.map(d => (
                <div key={d.id} className="flex items-center justify-between p-3 bg-gray-50 rounded-lg">
                  <div className="flex items-center gap-3"><Paperclip className="w-4 h-4 text-gray-400"/><div><p className="text-sm font-medium text-gray-900">{d.originalName}</p><p className="text-xs text-gray-400">{d.documentCategory} · {d.uploadedByName} · {dayjs(d.uploadedAt).format('DD MMM YYYY')}</p></div></div>
                  <a href={`${import.meta.env.VITE_API_BASE_URL?.replace('/api/v1','')}${d.fileUrl}`} download className="btn-secondary text-xs px-3 py-1">Download</a>
                </div>
              ))}
            </div>
          )}
        </div>
      )}

      {statusModal && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40">
          <div className="bg-white rounded-xl shadow-xl p-6 max-w-md w-full mx-4 space-y-4">
            <h3 className="font-semibold text-gray-900">Change Status to: <span className="text-blue-600">{selectedStatus?.replace(/_/g,' ')}</span></h3>
            <div><label className="label">Remark / Reason</label><textarea value={remark} onChange={e=>setRemark(e.target.value)} rows={3} className="input resize-none" placeholder="Add a remark (optional for approval, required for rejection)"/></div>
            {selectedStatus === 'APPROVED' && <div><label className="label">Approved Budget (₹)</label><input type="number" value={approvedBudget} onChange={e=>setApprovedBudget(e.target.value)} className="input" placeholder="Enter approved amount"/></div>}
            <div className="flex gap-3"><button onClick={()=>setStatusModal(false)} className="btn-secondary flex-1">Cancel</button><button onClick={doChangeStatus} disabled={submitting} className="btn-primary flex-1 justify-center">{submitting?<Spinner size="sm"/>:'Confirm'}</button></div>
          </div>
        </div>
      )}

      {assignModal && (
        <div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40">
          <div className="bg-white rounded-xl shadow-xl p-6 max-w-sm w-full mx-4 space-y-4">
            <h3 className="font-semibold text-gray-900">Assign Reviewer</h3>
            <select value={selectedReviewer} onChange={e=>setSelectedReviewer(e.target.value)} className="input">
              <option value="">Select a reviewer</option>
              {reviewers.map(r=><option key={r.id} value={r.id}>{r.fullName} ({r.email})</option>)}
            </select>
            <div className="flex gap-3"><button onClick={()=>setAssignModal(false)} className="btn-secondary flex-1">Cancel</button><button onClick={doAssign} className="btn-primary flex-1 justify-center">Assign</button></div>
          </div>
        </div>
      )}
    </div>
  )
}

function Section({ title, children }) {
  return <div><h4 className="text-sm font-semibold text-gray-900 mb-2">{title}</h4>{children}</div>
}
function Info({ label, value }) {
  return <div className="flex justify-between"><span className="text-gray-500">{label}</span><span className="font-medium text-gray-900 text-right max-w-40 truncate">{value}</span></div>
}
