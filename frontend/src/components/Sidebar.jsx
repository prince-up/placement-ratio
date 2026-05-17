import React from 'react';
import { NavLink } from 'react-router-dom';
import { BriefcaseBusiness, LayoutDashboard, LineChart, Bell, FileText, CalendarClock, ShieldCheck } from 'lucide-react';
import { useAuth } from '../context/AuthContext';

const linkBase = 'flex items-center gap-3 rounded-2xl px-4 py-3 text-sm font-medium transition';

export default function Sidebar() {
  const { user } = useAuth();
  const links = {
    ROLE_STUDENT: [
      { to: '/student', label: 'Overview', icon: LayoutDashboard },
      { to: '/student/jobs', label: 'Jobs', icon: BriefcaseBusiness },
      { to: '/student/resume', label: 'Resume AI', icon: FileText },
      { to: '/student/interviews', label: 'Interviews', icon: CalendarClock },
      { to: '/student/notifications', label: 'Alerts', icon: Bell },
    ],
    ROLE_COMPANY: [
      { to: '/company', label: 'Overview', icon: LayoutDashboard },
      { to: '/company/jobs', label: 'Job Posts', icon: BriefcaseBusiness },
      { to: '/company/interviews', label: 'Interviews', icon: CalendarClock },
      { to: '/company/analytics', label: 'Hiring Analytics', icon: LineChart },
      { to: '/company/notifications', label: 'Alerts', icon: Bell },
    ],
    ROLE_ADMIN: [
      { to: '/admin', label: 'Overview', icon: ShieldCheck },
      { to: '/admin/interviews', label: 'Interviews', icon: CalendarClock },
      { to: '/admin/analytics', label: 'Analytics', icon: LineChart },
      { to: '/admin/notifications', label: 'Announcements', icon: Bell },
    ],
  };

  const navItems = links[user?.role] || links.ROLE_STUDENT;

  return (
    <aside className="hidden w-[290px] shrink-0 lg:flex lg:flex-col">
      <div className="glass-panel flex h-full flex-col rounded-[28px] p-5">
        <div className="mb-8 rounded-[24px] border border-white/10 bg-white/5 p-5 shadow-glow">
          <div className="mb-2 text-xs uppercase tracking-[0.35em] text-sky-300/90">Smart Placement</div>
          <h1 className="font-display text-2xl font-bold leading-tight">Management System</h1>
          <p className="mt-3 text-sm text-slate-300">Placement intelligence for students, companies, and admins.</p>
        </div>
        <nav className="space-y-2">
          {navItems.map(({ to, label, icon: Icon }) => (
            <NavLink
              key={to}
              to={to}
              end={to === '/student' || to === '/company' || to === '/admin'}
              className={({ isActive }) => `${linkBase} ${isActive ? 'bg-sky-500 text-white shadow-glow' : 'text-slate-300 hover:bg-white/6 hover:text-white'}`}
            >
              <Icon className="h-4 w-4" />
              <span>{label}</span>
            </NavLink>
          ))}
        </nav>
        <div className="mt-auto rounded-[24px] border border-white/10 bg-gradient-to-br from-sky-500/15 to-cyan-400/10 p-4 text-sm text-slate-300">
          <div className="font-medium text-white">Placement-ready stack</div>
          <p className="mt-2">JWT auth, role gates, analytics, resumes, interviews, and alerts in one portal.</p>
        </div>
      </div>
    </aside>
  );
}
