import { useState } from 'react'
import { BarChart2, Download } from 'lucide-react'
import api from '../../api/axios.js'
import toast from 'react-hot-toast'
export default function ReportsPage() {
  const [loading, setLoading] = useState(false)
  const download = async (type) => {
    setLoading(true)
    try {
      const res = await api.get(`/reports/proposals/${type}`, { responseType: 'blob' })
      const url = window.URL.createObjectURL(new Blob([res.data]))
      const a = document.createElement('a'); a.href = url; a.download = `proposals-report.${type}`; a.click()
      toast.success('Report downloaded')
    } catch { toast.error('Failed to generate report') } finally { setLoading(false) }
  }
  return (
    <div className="space-y-6">
      <div><h2 className="text-2xl font-bold text-gray-900">Reports</h2><p className="text-gray-500 text-sm">Generate and export proposal reports</p></div>
      <div className="grid grid-cols-1 md:grid-cols-2 gap-4">
        <div className="card p-6">
          <div className="flex items-center gap-3 mb-4"><div className="w-10 h-10 bg-green-100 rounded-lg flex items-center justify-center"><Download className="w-5 h-5 text-green-600"/></div><div><p className="font-semibold text-gray-900">Excel Report</p><p className="text-xs text-gray-500">All proposals in spreadsheet format</p></div></div>
          <button onClick={() => download('excel')} disabled={loading} className="btn-primary w-full justify-center"><Download className="w-4 h-4"/>Export Excel</button>
        </div>
        <div className="card p-6">
          <div className="flex items-center gap-3 mb-4"><div className="w-10 h-10 bg-red-100 rounded-lg flex items-center justify-center"><Download className="w-5 h-5 text-red-600"/></div><div><p className="font-semibold text-gray-900">PDF Report</p><p className="text-xs text-gray-500">Formatted report for printing</p></div></div>
          <button onClick={() => download('pdf')} disabled={loading} className="btn-primary w-full justify-center"><Download className="w-4 h-4"/>Export PDF</button>
        </div>
      </div>
    </div>
  )
}
