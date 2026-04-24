import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { ProtectedRoute } from './routes/ProtectedRoute.jsx'
import { ROLES } from './constants/roles.js'
import AuthLayout from './layouts/AuthLayout.jsx'
import MainLayout from './layouts/MainLayout.jsx'
import LoginPage from './pages/auth/LoginPage.jsx'
import RegisterPage from './pages/auth/RegisterPage.jsx'
import DashboardPage from './pages/dashboard/DashboardPage.jsx'
import ProposalListPage from './pages/proposals/ProposalListPage.jsx'
import MyProposalsPage from './pages/proposals/MyProposalsPage.jsx'
import CreateProposalPage from './pages/proposals/CreateProposalPage.jsx'
import ProposalDetailPage from './pages/proposals/ProposalDetailPage.jsx'
import UserListPage from './pages/users/UserListPage.jsx'
import MinistryListPage from './pages/ministries/MinistryListPage.jsx'
import SchemeListPage from './pages/schemes/SchemeListPage.jsx'
import ReportsPage from './pages/reports/ReportsPage.jsx'
import AuditLogPage from './pages/admin/AuditLogPage.jsx'
import SystemSettingsPage from './pages/admin/SystemSettingsPage.jsx'
import NotFoundPage from './pages/errors/NotFoundPage.jsx'
import UnauthorizedPage from './pages/errors/UnauthorizedPage.jsx'

export default function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route element={<AuthLayout />}>
          <Route path="/login" element={<LoginPage />} />
          <Route path="/register" element={<RegisterPage />} />
        </Route>

        <Route element={<ProtectedRoute><MainLayout /></ProtectedRoute>}>
          <Route path="/" element={<Navigate to="/dashboard" replace />} />
          <Route path="/dashboard" element={<DashboardPage />} />
          <Route path="/proposals" element={<ProposalListPage />} />
          <Route path="/proposals/:id" element={<ProposalDetailPage />} />
          <Route path="/proposals/create" element={
            <ProtectedRoute allowedRoles={[ROLES.OFFICER]}>
              <CreateProposalPage />
            </ProtectedRoute>
          } />
          <Route path="/my-proposals" element={
            <ProtectedRoute allowedRoles={[ROLES.OFFICER]}>
              <MyProposalsPage />
            </ProtectedRoute>
          } />
          <Route path="/users" element={
            <ProtectedRoute allowedRoles={[ROLES.ADMIN]}>
              <UserListPage />
            </ProtectedRoute>
          } />
          <Route path="/ministries" element={<MinistryListPage />} />
          <Route path="/schemes" element={<SchemeListPage />} />
          <Route path="/reports" element={
            <ProtectedRoute allowedRoles={[ROLES.ADMIN, ROLES.DECISION_MAKER]}>
              <ReportsPage />
            </ProtectedRoute>
          } />
          <Route path="/admin/audit-logs" element={
            <ProtectedRoute allowedRoles={[ROLES.ADMIN]}>
              <AuditLogPage />
            </ProtectedRoute>
          } />
          <Route path="/admin/settings" element={
            <ProtectedRoute allowedRoles={[ROLES.ADMIN]}>
              <SystemSettingsPage />
            </ProtectedRoute>
          } />
        </Route>

        <Route path="/unauthorized" element={<UnauthorizedPage />} />
        <Route path="*" element={<NotFoundPage />} />
      </Routes>
    </BrowserRouter>
  )
}
