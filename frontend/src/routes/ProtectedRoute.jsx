import React from 'react';
import { Navigate, useLocation } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

export default function ProtectedRoute({ children, roles = [] }) {
  const { user } = useAuth();
  const location = useLocation();

  if (!user) {
    return <Navigate to="/login" replace state={{ from: location.pathname }} />;
  }

  if (roles.length > 0 && !roles.includes(user.role)) {
    const destination = user.role === 'ROLE_ADMIN' ? '/admin' : user.role === 'ROLE_COMPANY' ? '/company' : '/student';
    return <Navigate to={destination} replace />;
  }

  return children;
}
