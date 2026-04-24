import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { Plus } from 'lucide-react'
import { proposalApi } from '../../api/proposalApi.js'
import { StatusBadge, PriorityBadge } from '../../components/common/StatusBadge.jsx'
import { PageLoader } from '../../components/common/Spinner.jsx'
import { EmptyState } from '../../components/common/EmptyState.jsx'
import { Pagination } from '../../components/common/Pagination.jsx'
import dayjs from 'dayjs'

export default function MyProposalsPage() {
  const navigate = useNavigate()
  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(true)
  const [page, setPage] = useState(0)
  useEffect(() => {
    setLoading(true)
    proposalApi.my({ page, size: 20 }).then(r => { setData(r.data.data); setLoading(false) }).catch(() => setLoading(false))
  }, [page])
  return (
    <div className="space-y-4">
      <div className="flex items-center justify-between">
        <div><h2 className="text-2xl font-bold text-gray-900">My Proposals</h2><p className="text-gray-500 text-sm">Proposals submitted by you</p></div>
        <button className="btn-primary" onClick={() => navigate('/proposals/create')}><Plus className="w-4 h-4"/>New Proposal</button>
      </div>
      {loading ? <PageLoader /> : !data?.content?.length ? <EmptyState title="No proposals yet" message="You haven't submitted any proposals. Create your first one!"/> : (
        <div className="card overflow-hidden">
          <table className="w-full text-sm">
            <thead><tr className="bg-gray-50 text-left">
              <th className="px-4 py-3 font-semibold text-gray-600">Proposal</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden md:table-cell">Scheme</th>
              <th className="px-4 py-3 font-semibold text-gray-600">Status</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden sm:table-cell">Priority</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden md:table-cell">Submitted</th>
            </tr></thead>
            <tbody className="divide-y divide-gray-50">
              {data.content.map(p => (
                <tr key={p.id} className="hover:bg-gray-50 cursor-pointer" onClick={() => navigate(`/proposals/${p.id}`)}>
                  <td className="px-4 py-3"><p className="font-medium text-gray-900 line-clamp-1">{p.title}</p><p className="text-xs text-gray-400">{p.proposalNumber}</p></td>
                  <td className="px-4 py-3 hidden md:table-cell text-gray-600 text-xs">{p.schemeName}</td>
                  <td className="px-4 py-3"><StatusBadge status={p.currentStatus}/></td>
                  <td className="px-4 py-3 hidden sm:table-cell"><PriorityBadge priority={p.priority}/></td>
                  <td className="px-4 py-3 hidden md:table-cell text-gray-500 text-xs">{dayjs(p.createdAt).format('DD MMM YYYY')}</td>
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
