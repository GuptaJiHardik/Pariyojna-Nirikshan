import { useSelector } from 'react-redux'
import { ROLES } from '../constants/roles.js'
export function useAuth() {
  const auth = useSelector(s => s.auth)
  const hasRole = (role) => auth.user?.roles?.includes(role) ?? false
  return {
    ...auth,
    isAdmin: hasRole(ROLES.ADMIN),
    isReviewer: hasRole(ROLES.REVIEWER),
    isOfficer: hasRole(ROLES.OFFICER),
    isDecisionMaker: hasRole(ROLES.DECISION_MAKER),
    hasRole
  }
}
