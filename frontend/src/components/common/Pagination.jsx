import { ChevronLeft, ChevronRight } from 'lucide-react'
export function Pagination({ page, totalPages, onPageChange }) {
  if (totalPages <= 1) return null
  return (
    <div className="flex items-center justify-center gap-2 pt-4">
      <button className="btn-secondary px-3 py-1.5 text-xs" disabled={page === 0} onClick={() => onPageChange(page - 1)}><ChevronLeft className="w-4 h-4"/></button>
      <span className="text-sm text-gray-600">Page {page + 1} of {totalPages}</span>
      <button className="btn-secondary px-3 py-1.5 text-xs" disabled={page >= totalPages - 1} onClick={() => onPageChange(page + 1)}><ChevronRight className="w-4 h-4"/></button>
    </div>
  )
}
