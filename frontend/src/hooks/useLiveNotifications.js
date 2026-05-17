import { useEffect, useRef } from 'react';
import { Client } from '@stomp/stompjs';
import api from '../services/api';

function getWebSocketUrl() {
  const apiBase = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8081/api';
  return apiBase.replace('/api', '/ws');
}

export default function useLiveNotifications(onNotification) {
  const clientRef = useRef(null);
  const onNotificationRef = useRef(onNotification);

  useEffect(() => {
    onNotificationRef.current = onNotification;
  }, [onNotification]);

  useEffect(() => {
    const token = localStorage.getItem('spms_token');
    const user = JSON.parse(localStorage.getItem('spms_user') || 'null');
    if (!token || !user?.userId) {
      return undefined;
    }

    if (typeof globalThis.global === 'undefined') {
      globalThis.global = globalThis;
    }

    let active = true;

    const connect = async () => {
      const { default: SockJS } = await import('sockjs-client');
      if (!active) {
        return;
      }

      const client = new Client({
        webSocketFactory: () => new SockJS(getWebSocketUrl(), null, { withCredentials: false }),
        reconnectDelay: 5000,
        debug: () => {},
        connectHeaders: {
          Authorization: `Bearer ${token}`,
        },
      });

      client.onConnect = () => {
        client.subscribe(`/topic/notifications/${user.userId}`, async (frame) => {
          const notification = JSON.parse(frame.body);
          onNotificationRef.current?.(notification);
          try {
            const { data } = await api.get('/notifications/me/unread-count');
            window.dispatchEvent(new CustomEvent('spms-unread-count', { detail: data }));
          } catch {
            // ignore badge refresh failures
          }
        });
      };

      client.activate();
      clientRef.current = client;
    };

    connect();

    return () => {
      active = false;
      clientRef.current?.deactivate();
      clientRef.current = null;
    };
  }, [onNotification]);
}
