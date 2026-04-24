import { useEffect, useState } from 'react'
import { FileText, CheckCircle, XCircle, Clock, AlertCircle, Award, Eye, Send } from 'lucide-react'
import { PieChart, Pie, Cell, BarChart, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer, Legend } from 'recharts'
import { dashboardApi } from '../../api/dashboardApi.js'
import { StatsCard } from '../../components/common/StatsCard.jsx'
import { PageLoader } from '../../components/common/Spinner.jsx'
import { StatusBadge } from '../../components/common/StatusBadge.jsx'
import dayjs from 'dayjs'
import relativeTime from 'dayjs/plugin/relativeTime.js'
dayjs.extend(relativeTime)

const COLORS = ['#3b82f6','#f59e0b','#22c55e','#ef4444','#8b5cf6','#0ea5e9','#f97316','#6b7280']

export default function DashboardPage() {
  const [stats, setStats] = useState(null)
  const [loading, setLoading] = useState(true)
  useEffect(() => { dashboardApi.stats().then(r => { setStats(r.data.data); setLoading(false) }).catch(()=>setLoading(false)) }, [])
  if (loading) return <PageLoader />
  if (!stats) return <div className="text-center text-gray-500 py-16">Failed to load dashboard</div>
  const statCards = [
    { label:'Total Proposals', value:stats.total,          icon:FileText,    color:'blue'   },
    { label:'Submitted',       value:stats.submitted,      icon:Send,        color:'sky'    },
    { label:'Under Review',    value:stats.underReview,    icon:Eye,         color:'amber'  },
    { label:'Approved',        value:stats.approved,       icon:CheckCircle, color:'green'  },
    { label:'Rejected',        value:stats.rejected,       icon:XCircle,     color:'red'    },
    { label:'Overdue',         value:stats.overdue,        icon:AlertCircle, color:'orange' },
    { label:'Completed',       value:stats.completed,      icon:Award,       color:'violet' },
    { label:'Pending Review',  value:stats.received,       icon:Clock,       color:'gray'   },
  ]
  return (
    <div className="space-y-6">
      <div><h2 className="text-2xl font-bold text-gray-900">Dashboard</h2><p className="text-gray-500 text-sm">Real-time overview of proposals</p></div>
      <div className="grid grid-cols-2 md:grid-cols-4 gap-4">{statCards.map(c=><StatsCard key={c.label} {...c}/>)}</div>
      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        <div className="card p-5">
          <h3 className="font-semibold text-gray-900 mb-4">Proposals by Status</h3>
          <ResponsiveContainer width="100%" height={220}>
            <PieChart><Pie data={stats.statusChart} dataKey="count" nameKey="status" cx="50%" cy="50%" outerRadius={80} label={({status,count})=>`${status}: ${count}`}>
              {stats.statusChart.map((_,i)=><Cell key={i} fill={COLORS[i%COLORS.length]}/>)}
            </Pie><Tooltip/></PieChart>
          </ResponsiveContainer>
        </div>
        <div className="card p-5">
          <h3 className="font-semibold text-gray-900 mb-4">Proposals by Ministry</h3>
          <ResponsiveContainer width="100%" height={220}>
            <BarChart data={stats.ministryChart}>
              <XAxis dataKey="ministry" tick={{fontSize:11}} /><YAxis /><Tooltip/>
              <Bar dataKey="count" fill="#3b82f6" radius={[4,4,0,0]}/>
            </BarChart>
          </ResponsiveContainer>
        </div>
      </div>
      <div className="card">
        <div className="p-5 border-b border-gray-100"><h3 className="font-semibold text-gray-900">Recent Proposals</h3></div>
        <div className="divide-y divide-gray-50">
          {(stats.recentProposals||[]).slice(0,8).map(p=>(
            <div key={p.id} className="px-5 py-3 flex items-center justify-between hover:bg-gray-50">
              <div><p className="text-sm font-medium text-gray-900">{p.title}</p><p className="text-xs text-gray-400">{p.proposalNumber} · {p.ministryName} · {dayjs(p.createdAt).fromNow()}</p></div>
              <StatusBadge status={p.currentStatus}/>
            </div>
          ))}
        </div>
      </div>
    </div>
  )
}
