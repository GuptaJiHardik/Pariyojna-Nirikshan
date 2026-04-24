import { FileText } from 'lucide-react'
export function EmptyState({ title = 'No data', message = 'Nothing to show here yet.', icon: Icon = FileText }) {
  return (
    <div className="flex flex-col items-center justify-center py-16 text-center">
      <div className="w-16 h-16 bg-gray-100 rounded-full flex items-center justify-center mb-4">
        <Icon className="w-8 h-8 text-gray-400" />
      </div>
      <h3 className="text-gray-900 font-semibold mb-1">{title}</h3>
      <p className="text-gray-500 text-sm max-w-sm">{message}</p>
    </div>
  )
}
