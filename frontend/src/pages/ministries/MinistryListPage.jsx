import { useEffect, useState } from 'react'
import { ministryApi } from '../../api/ministryApi.js'
import { PageLoader } from '../../components/common/Spinner.jsx'
import { Building2 } from 'lucide-react'
export default function MinistryListPage() {
  const [data, setData] = useState([]); const [loading, setLoading] = useState(true)
  useEffect(() => { ministryApi.list().then(r => { setData(r.data.data); setLoading(false) }) }, [])
  if (loading) return <PageLoader/>
  return (
    <div className="space-y-4">
      <div><h2 className="text-2xl font-bold text-gray-900">Ministries</h2><p className="text-gray-500 text-sm">Government ministries in the system</p></div>
      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-4">
        {data.map(m => (
          <div key={m.id} className="card p-5 hover:shadow-md transition-shadow">
            <div className="flex items-start gap-3">
              <div className="w-10 h-10 bg-blue-100 rounded-lg flex items-center justify-center flex-shrink-0"><Building2 className="w-5 h-5 text-blue-600"/></div>
              <div><p className="font-semibold text-gray-900">{m.name}</p><p className="text-xs text-blue-600 font-medium mt-0.5">{m.code}</p>{m.headName&&<p className="text-xs text-gray-500 mt-1">{m.headName}</p>}{m.description&&<p className="text-xs text-gray-400 mt-1 line-clamp-2">{m.description}</p>}</div>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}
