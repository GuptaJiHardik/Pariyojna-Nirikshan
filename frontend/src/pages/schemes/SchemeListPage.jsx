import { useEffect, useState } from 'react'
import { schemeApi } from '../../api/schemeApi.js'
import { PageLoader } from '../../components/common/Spinner.jsx'
import { Tags } from 'lucide-react'
export default function SchemeListPage() {
  const [data, setData] = useState([]); const [loading, setLoading] = useState(true)
  useEffect(() => { schemeApi.list().then(r => { setData(r.data.data); setLoading(false) }) }, [])
  if (loading) return <PageLoader/>
  return (
    <div className="space-y-4">
      <div><h2 className="text-2xl font-bold text-gray-900">Schemes</h2><p className="text-gray-500 text-sm">Active government schemes</p></div>
      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        {data.map(s => (
          <div key={s.id} className="card p-5 hover:shadow-md transition-shadow">
            <div className="flex items-start gap-3">
              <div className="w-10 h-10 bg-indigo-100 rounded-lg flex items-center justify-center flex-shrink-0"><Tags className="w-5 h-5 text-indigo-600"/></div>
              <div className="flex-1"><p className="font-semibold text-gray-900">{s.name}</p><p className="text-xs text-indigo-600 font-medium mt-0.5">{s.code}</p><p className="text-xs text-gray-500 mt-1">{s.ministryName}</p>{s.description&&<p className="text-xs text-gray-400 mt-1 line-clamp-2">{s.description}</p>}
              {s.budgetAllocated&&<p className="text-xs font-medium text-green-700 mt-2">Budget: ₹{Number(s.budgetAllocated).toLocaleString('en-IN')}</p>}</div>
            </div>
          </div>
        ))}
      </div>
    </div>
  )
}
