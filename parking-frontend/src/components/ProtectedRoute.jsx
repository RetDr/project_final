import { Navigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function ProtectedRoute({ children, adminOnly = false }) {
  const { portero } = useAuth();
  if (!portero) return <Navigate to="/login" replace />;
  if (adminOnly && portero.rol !== 'ADMIN') return <Navigate to="/dashboard" replace />;
  return children;
}
