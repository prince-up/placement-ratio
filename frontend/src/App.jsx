import React from 'react';
import { Navigate, Route, Routes } from 'react-router-dom';
import ProtectedRoute from './routes/ProtectedRoute';
import DashboardLayout from './components/DashboardLayout';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';
import StudentDashboardPage from './pages/StudentDashboardPage';
import CompanyDashboardPage from './pages/CompanyDashboardPage';
import AdminDashboardPage from './pages/AdminDashboardPage';
import JobsPage from './pages/JobsPage';
import AnalyticsPage from './pages/AnalyticsPage';
import ResumeAnalyzerPage from './pages/ResumeAnalyzerPage';
import InterviewSchedulerPage from './pages/InterviewSchedulerPage';
import NotificationsPage from './pages/NotificationsPage';
import { useAuth } from './context/AuthContext';

function HomeRedirect() {
  const { user } = useAuth();
  if (!user) return <Navigate to="/login" replace />;
  if (user.role === 'ROLE_ADMIN') return <Navigate to="/admin" replace />;
  if (user.role === 'ROLE_COMPANY') return <Navigate to="/company" replace />;
  return <Navigate to="/student" replace />;
}

export default function App() {
  return (
    <Routes>
      <Route path="/" element={<HomeRedirect />} />
      <Route path="/login" element={<LoginPage />} />
      <Route path="/register" element={<RegisterPage />} />

      <Route element={<ProtectedRoute roles={['ROLE_STUDENT']}><DashboardLayout /></ProtectedRoute>}>
        <Route path="/student" element={<StudentDashboardPage />} />
        <Route path="/student/jobs" element={<JobsPage />} />
        <Route path="/student/resume" element={<ResumeAnalyzerPage />} />
        <Route path="/student/interviews" element={<InterviewSchedulerPage />} />
        <Route path="/student/notifications" element={<NotificationsPage />} />
      </Route>

      <Route element={<ProtectedRoute roles={['ROLE_COMPANY']}><DashboardLayout /></ProtectedRoute>}>
        <Route path="/company" element={<CompanyDashboardPage />} />
        <Route path="/company/jobs" element={<JobsPage />} />
        <Route path="/company/interviews" element={<InterviewSchedulerPage />} />
        <Route path="/company/analytics" element={<AnalyticsPage />} />
        <Route path="/company/notifications" element={<NotificationsPage />} />
      </Route>

      <Route element={<ProtectedRoute roles={['ROLE_ADMIN']}><DashboardLayout /></ProtectedRoute>}>
        <Route path="/admin" element={<AdminDashboardPage />} />
        <Route path="/admin/interviews" element={<InterviewSchedulerPage />} />
        <Route path="/admin/analytics" element={<AnalyticsPage />} />
        <Route path="/admin/notifications" element={<NotificationsPage />} />
      </Route>

      <Route path="*" element={<Navigate to="/" replace />} />
    </Routes>
  );
}
