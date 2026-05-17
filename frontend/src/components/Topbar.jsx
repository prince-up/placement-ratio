import React, { useEffect, useState } from 'react';
import { Bell, LogOut, MoonStar, Search } from 'lucide-react';
import { useAuth } from '../context/AuthContext';
import api from '../services/api';
import useLiveNotifications from '../hooks/useLiveNotifications';
import toast from 'react-hot-toast';

export default function Topbar() {
  const { user, logout } = useAuth();
  const [unreadCount, setUnreadCount] = useState(0);

  useEffect(() => {
    const load = async () => {
      try {
        const { data } = await api.get('/notifications/me/unread-count');
        setUnreadCount(data);
      } catch {
        setUnreadCount(0);
      }
    };

    load();
    const sync = (event) => setUnreadCount(event.detail);
    window.addEventListener('spms-unread-count', sync);
    return () => window.removeEventListener('spms-unread-count', sync);
  }, []);

  useLiveNotifications((notification) => {
    if (!notification.readStatus) {
      toast.success(notification.title, { id: notification.id });
    }
  });

  return (
    <header className="sticky top-0 z-20 border-b border-white/10 bg-slate-950/75 backdrop-blur-xl">
      <div className="flex items-center justify-between gap-4 px-4 py-4 md:px-6 lg:px-8">
        <div>
          <p className="text-xs uppercase tracking-[0.28em] text-sky-300/80">Placement portal</p>
          <h2 className="mt-1 text-xl font-semibold text-white md:text-2xl">Welcome back, {user?.fullName || 'User'}</h2>
        </div>
        <div className="flex items-center gap-3">
          <div className="hidden items-center gap-2 rounded-2xl border border-white/10 bg-white/5 px-4 py-3 text-sm text-slate-300 md:flex">
            <Search className="h-4 w-4 text-slate-400" />
            <span>Search students, jobs, companies...</span>
          </div>
          <button className="rounded-2xl border border-white/10 bg-white/5 p-3 text-slate-300 transition hover:bg-white/10 hover:text-white" type="button">
            <Bell className="h-4 w-4" />
          </button>
          <div className="rounded-2xl border border-white/10 bg-white/5 px-4 py-3 text-sm text-slate-200">
            Unread: <span className="font-semibold text-white">{unreadCount}</span>
          </div>
          <button className="rounded-2xl border border-white/10 bg-white/5 p-3 text-slate-300 transition hover:bg-white/10 hover:text-white" type="button">
            <MoonStar className="h-4 w-4" />
          </button>
          <button className="inline-flex items-center gap-2 rounded-2xl bg-sky-500 px-4 py-3 text-sm font-semibold text-white transition hover:bg-sky-400" type="button" onClick={logout}>
            <LogOut className="h-4 w-4" />
            Logout
          </button>
        </div>
      </div>
    </header>
  );
}
