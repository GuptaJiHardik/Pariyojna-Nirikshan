import { STATUS_CONFIG, PRIORITY_CONFIG } from '../../constants/proposalStatus.js'
export function StatusBadge({ status }) {
  const cfg = STATUS_CONFIG[status] || { label: status, color: 'bg-gray-100 text-gray-600' }
  return <span className={`badge ${cfg.color}`}>{cfg.label}</span>
}
export function PriorityBadge({ priority }) {
  const cfg = PRIORITY_CONFIG[priority] || { label: priority, color: 'bg-gray-100 text-gray-600' }
  return <span className={`badge ${cfg.color}`}>{cfg.label}</span>
}
