import { useEffect, useState } from 'react'
import api from '../../api/axios.js'
import { PageLoader } from '../../components/common/Spinner.jsx'
import { Pagination } from '../../components/common/Pagination.jsx'
import dayjs from 'dayjs'
export default function AuditLogPage() {
  const [data, setData] = useState(null); const [loading, setLoading] = useState(true); const [page, setPage] = useState(0)
  useEffect(() => { setLoading(true); api.get('/admin/audit-logs', { params:{page,size:50} }).then(r => { setData(r.data.data); setLoading(false) }) }, [page])
  if (loading) return <PageLoader/>
  return (
    <div className="space-y-4">
      <div><h2 className="text-2xl font-bold text-gray-900">Audit Logs</h2><p className="text-gray-500 text-sm">Complete record of all system actions</p></div>
      <div className="card overflow-hidden">
        <table className="w-full text-sm">
          <thead><tr className="bg-gray-50 text-left">
            <th className="px-4 py-3 font-semibold text-gray-600">Action</th>
            <th className="px-4 py-3 font-semibold text-gray-600 hidden md:table-cell">Actor</th>
            <th className="px-4 py-3 font-semibold text-gray-600 hidden lg:table-cell">Entity</th>
            <th className="px-4 py-3 font-semibold text-gray-600">Time</th>
          </tr></thead>
          <tbody className="divide-y divide-gray-50">
            {(data?.content||[]).map(a => (
              <tr key={a.id} className="hover:bg-gray-50">
                <td className="px-4 py-3"><span className="badge bg-blue-100 text-blue-700">{a.action?.replace(/_/g,' ')}</span></td>
                <td className="px-4 py-3 hidden md:table-cell text-gray-700">{a.actorUsername||'system'}</td>
                <td className="px-4 py-3 hidden lg:table-cell text-gray-500 text-xs">{a.entityType} #{a.entityId}</td>
                <td className="px-4 py-3 text-gray-500 text-xs">{dayjs(a.createdAt).format('DD MMM YYYY HH:mm')}</td>
              </tr>
            ))}
          </tbody>
        </table>
        <div className="px-4 pb-4"><Pagination page={data?.page||0} totalPages={data?.totalPages||1} onPageChange={setPage}/></div>
      </div>
    </div>
  )
}
