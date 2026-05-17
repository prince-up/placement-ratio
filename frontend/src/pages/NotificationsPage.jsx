import React, { useEffect, useState } from 'react';
import api from '../services/api';
import toast from 'react-hot-toast';
import useLiveNotifications from '../hooks/useLiveNotifications';

export default function NotificationsPage() {
  const [notifications, setNotifications] = useState([]);

  const load = async () => {
    try {
      const { data } = await api.get('/notifications/me');
      setNotifications(data);
    } catch {
      setNotifications([]);
    }
  };

  useEffect(() => { load(); }, []);

  useLiveNotifications((notification) => {
    setNotifications((current) => [notification, ...current.filter((item) => item.id !== notification.id)]);
  });

  const markRead = async (id) => {
    try {
      await api.patch(`/notifications/${id}/read`);
      toast.success('Marked as read');
      load();
    } catch {
      toast.error('Action failed');
    }
  };

  return (
    <div className="glass-panel rounded-[28px] p-6">
      <h3 className="font-display text-2xl font-bold">Notification center</h3>
      <div className="mt-5 space-y-4">
        {notifications.map((notification) => (
          <div key={notification.id} className="rounded-3xl border border-white/8 bg-white/5 p-5">
            <div className="flex items-start justify-between gap-4">
              <div>
                <div className="text-lg font-semibold">{notification.title}</div>
                <div className="mt-1 text-sm text-slate-400">{notification.message}</div>
                <div className="mt-2 text-xs text-slate-500">{notification.category}</div>
              </div>
              {!notification.readStatus && <button onClick={() => markRead(notification.id)} className="rounded-full bg-sky-500/15 px-3 py-1 text-xs text-sky-200">Mark read</button>}
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}
