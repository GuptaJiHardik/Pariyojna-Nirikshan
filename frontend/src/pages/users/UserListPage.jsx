import { useEffect, useState } from 'react'
import { userApi } from '../../api/userApi.js'
import { PageLoader } from '../../components/common/Spinner.jsx'
import { EmptyState } from '../../components/common/EmptyState.jsx'
import toast from 'react-hot-toast'
import dayjs from 'dayjs'
export default function UserListPage() {
  const [data, setData] = useState(null); const [loading, setLoading] = useState(true)
  const load = () => { setLoading(true); userApi.list({ page:0,size:50 }).then(r => { setData(r.data.data); setLoading(false) }) }
  useEffect(load, [])
  const toggle = async (id) => { try { await userApi.toggleActive(id); toast.success('Updated'); load() } catch(e) { toast.error('Failed') } }
  if (loading) return <PageLoader/>
  return (
    <div className="space-y-4">
      <div><h2 className="text-2xl font-bold text-gray-900">Users</h2><p className="text-gray-500 text-sm">Manage system users</p></div>
      {!data?.content?.length ? <EmptyState title="No users"/> : (
        <div className="card overflow-hidden">
          <table className="w-full text-sm">
            <thead><tr className="bg-gray-50 text-left">
              <th className="px-4 py-3 font-semibold text-gray-600">User</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden md:table-cell">Roles</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden lg:table-cell">Ministry</th>
              <th className="px-4 py-3 font-semibold text-gray-600">Status</th>
              <th className="px-4 py-3 font-semibold text-gray-600 hidden md:table-cell">Joined</th>
              <th className="px-4 py-3 font-semibold text-gray-600">Action</th>
            </tr></thead>
            <tbody className="divide-y divide-gray-50">
              {data.content.map(u => (
                <tr key={u.id} className="hover:bg-gray-50">
                  <td className="px-4 py-3"><p className="font-medium text-gray-900">{u.fullName}</p><p className="text-xs text-gray-400">{u.email}</p></td>
                  <td className="px-4 py-3 hidden md:table-cell"><div className="flex flex-wrap gap-1">{[...(u.roles||[])].map(r=><span key={r} className="badge bg-blue-100 text-blue-700 text-xs">{r.replace('ROLE_','')}</span>)}</div></td>
                  <td className="px-4 py-3 hidden lg:table-cell text-gray-600 text-xs">{u.ministryName||'—'}</td>
                  <td className="px-4 py-3"><span className={`badge ${u.isActive?'bg-green-100 text-green-700':'bg-gray-100 text-gray-500'}`}>{u.isActive?'Active':'Inactive'}</span></td>
                  <td className="px-4 py-3 hidden md:table-cell text-gray-500 text-xs">{dayjs(u.createdAt).format('DD MMM YYYY')}</td>
                  <td className="px-4 py-3"><button onClick={()=>toggle(u.id)} className={`text-xs px-3 py-1 rounded-lg border font-medium transition-colors ${u.isActive?'border-red-200 text-red-600 hover:bg-red-50':'border-green-200 text-green-600 hover:bg-green-50'}`}>{u.isActive?'Deactivate':'Activate'}</button></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  )
}
