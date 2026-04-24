import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { Plus, Search, Filter } from 'lucide-react'
import { proposalApi } from '../../api/proposalApi.js'
import { ministryApi } from '../../api/ministryApi.js'
import { schemeApi } from '../../api/schemeApi.js'
import { StatusBadge, PriorityBadge } from '../../components/common/StatusBadge.jsx'
import { PageLoader } from '../../components/common/Spinner.jsx'
import { EmptyState } from '../../components/common/EmptyState.jsx'
import { Pagination } from '../../components/common/Pagination.jsx'
import { useAuth } from '../../hooks/useAuth.js'
import { useDebounce } from '../../hooks/useDebounce.js'
import { ROLES } from '../../constants/roles.js'
import dayjs from 'dayjs'

const STATUSES = ['DRAFT','SUBMITTED','RECEIVED','UNDER_REVIEW','NEEDS_CLARIFICATION','APPROVED','REJECTED','COMPLETED','WITHDRAWN']

export default function ProposalListPage() {
  const navigate = useNavigate()
  const { hasRole } = useAuth()
  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(true)
  const [page, setPage] = useState(0)
  const [search, setSearch] = useState('')
  const [status, setStatus] = useState('')
  const [ministryId, setMinistryId] = useState('')
  const [ministries, setMinistries] = useState([])
  const debouncedSearch = useDebounce(search, 400)

  useEffect(() => { ministryApi.list().then(r => setMinistries(r.data.data)).catch(()=>{}) }, [])

  useEffect(() => {
    setLoading(true)
    const params = { page, size: 20, ...(debouncedSearch && { search: debouncedSearch }), ...(status && { status }), ...(ministryId && { ministryId }) }
    proposalApi.list(params).then(r => { setData(r.data.data); setLoading(false) }).catch(() => setLoading(false))
  }, [page, debouncedSearch, status, ministryId])

  return (
    <div className="space-y-4">
      <div className="flex items-center justify-between">
        <div><h2 className="text-2xl font-bold text-gray-900">Proposals</h2><p className="text-gray-500 text-sm">All proposal submissions</p></div>
        {hasRole(ROLES.OFFICER) && <button className="btn-primary" onClick={() => navigate('/proposals/create')}><Plus className="w-4 h-4"/>New Proposal</button>}
      </div>

      <div className="card p-4">
        <div className="flex flex-wrap gap-3">
          <div className="relative flex-1 min-w-48">
            <Search className="absolute left-3 top-2.5 w-4 h-4 text-gray-400"/>
            <input value={search} onChange={e => { setSearch(e.target.value); setPage(0) }} className="input pl-9" placeholder="Search proposals..."/>
          </div>
          <select value={status} onChange={e => { setStatus(e.target.value); setPage(0) }} className="input w-44">
            <option value="">All Statuses</option>
            {STATUSES.map(s => <option key={s} value={s}>{s.replace(/_/g,' ')}</option>)}
          </select>
          <select value={ministryId} onChange={e => { setMinistryId(e.target.value); setPage(0) }} className="input w-48">
            <option value="">All Ministries</option>
            {ministries.map(m => <option key={m.id} value={m.id}>{m.name}</option>)}
          </select>
        </div>
      </div>

      {loading ? <PageLoader /> : !data?.content?.length ? <EmptyState title="No proposals found" message="Try changing your filters or create a new proposal."/> : (
        <div className="card overflow-hidden">
          <table className="w-full text-sm">
            <thead><tr className="bg-gray-50 text-left">
              <th className="px-4 py-3 font-semibold text-gray-600">Proposal</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden md:table-cell">Ministry</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden lg:table-cell">Scheme</th>
              <th className="px-4 py-3 font-semibold text-gray-600">Status</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden sm:table-cell">Priority</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden lg:table-cell">Deadline</th>
            </tr></thead>
            <tbody className="divide-y divide-gray-50">
              {data.content.map(p => (
                <tr key={p.id} className="hover:bg-gray-50 cursor-pointer transition-colors" onClick={() => navigate(`/proposals/${p.id}`)}>
                  <td className="px-4 py-3">
                    <p className="font-medium text-gray-900 hover:text-blue-600 line-clamp-1">{p.title}</p>
                    <p className="text-xs text-gray-400 mt-0.5">{p.proposalNumber} · {p.submittedByName}</p>
                  </td>
                  <td className="px-4 py-3 hidden md:table-cell text-gray-600 text-xs">{p.ministryName}</td>
                  <td className="px-4 py-3 hidden lg:table-cell text-gray-600 text-xs">{p.schemeName}</td>
                  <td className="px-4 py-3"><StatusBadge status={p.currentStatus}/>{p.isOverdue&&<span className="badge bg-red-100 text-red-600 ml-1">Overdue</span>}</td>
                  <td className="px-4 py-3 hidden sm:table-cell"><PriorityBadge priority={p.priority}/></td>
                  <td className="px-4 py-3 hidden lg:table-cell text-gray-500 text-xs">{p.deadlineDate ? dayjs(p.deadlineDate).format('DD MMM YYYY') : '—'}</td>
                </tr>
              ))}
            </tbody>
          </table>
          <div className="px-4 pb-4"><Pagination page={data.page} totalPages={data.totalPages} onPageChange={setPage}/></div>
        </div>
      )}
    </div>
  )
}
