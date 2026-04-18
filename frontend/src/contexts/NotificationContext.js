import React, { createContext, useContext, useReducer, useEffect } from 'react';
import { notificationService } from '../services/notificationService';
import websocketService from '../services/websocketService';

const NotificationContext = createContext();

const normalizeNotifications = (payload) => {
  if (Array.isArray(payload)) {
    return payload;
  }

  if (Array.isArray(payload?.content)) {
    return payload.content;
  }

  return [];
};

const normalizeUnreadCount = (payload) => {
  if (typeof payload === 'number') {
    return payload;
  }

  if (typeof payload?.count === 'number') {
    return payload.count;
  }

  return 0;
};

const notificationReducer = (state, action) => {
  switch (action.type) {
    case 'SET_NOTIFICATIONS':
      return {
        ...state,
        notifications: action.payload,
        loading: false,
      };
    case 'ADD_NOTIFICATION':
      return {
        ...state,
        notifications: [action.payload, ...state.notifications],
        unreadCount: state.unreadCount + 1,
      };
    case 'MARK_AS_READ':
      return {
        ...state,
        notifications: state.notifications.map(notif =>
          notif.id === action.payload ? { ...notif, isRead: true } : notif
        ),
        unreadCount: Math.max(0, state.unreadCount - 1),
      };
    case 'MARK_ALL_AS_READ':
      return {
        ...state,
        notifications: state.notifications.map(notif => ({ ...notif, isRead: true })),
        unreadCount: 0,
      };
    case 'SET_UNREAD_COUNT':
      return {
        ...state,
        unreadCount: action.payload,
      };
    case 'SET_LOADING':
      return {
        ...state,
        loading: action.payload,
      };
    case 'SET_ERROR':
      return {
        ...state,
        error: action.payload,
        loading: false,
      };
    default:
      return state;
  }
};

const initialState = {
  notifications: [],
  unreadCount: 0,
  loading: true,
  error: null,
};

export const NotificationProvider = ({ children }) => {
  const [state, dispatch] = useReducer(notificationReducer, initialState);

  useEffect(() => {
    const fetchNotifications = async () => {
      try {
        dispatch({ type: 'SET_LOADING', payload: true });
        const notifications = await notificationService.getNotifications();
        dispatch({ type: 'SET_NOTIFICATIONS', payload: normalizeNotifications(notifications) });
        
        const unreadCount = await notificationService.getUnreadCount();
        dispatch({ type: 'SET_UNREAD_COUNT', payload: normalizeUnreadCount(unreadCount) });
      } catch (error) {
        dispatch({ type: 'SET_ERROR', payload: error.message });
      }
    };

    fetchNotifications();
  }, []);

  useEffect(() => {
    const setupWebSocket = async () => {
      const token = localStorage.getItem('token');
      const userStr = localStorage.getItem('user');
      
      if (token && userStr) {
        try {
          const user = JSON.parse(userStr);
          await websocketService.connect(token, user.id);
          
          websocketService.on('notification', (notification) => {
            dispatch({ type: 'ADD_NOTIFICATION', payload: notification });
          });
          
          websocketService.on('unreadCount', (count) => {
            dispatch({ type: 'SET_UNREAD_COUNT', payload: count });
          });
        } catch (error) {
          console.error('WebSocket connection failed:', error);
        }
      }
    };

    setupWebSocket();

    return () => {
      websocketService.disconnect();
    };
  }, []);

  const addNotification = (notification) => {
    dispatch({ type: 'ADD_NOTIFICATION', payload: notification });
  };

  const markAsRead = async (notificationId) => {
    try {
      await notificationService.markAsRead(notificationId);
      dispatch({ type: 'MARK_AS_READ', payload: notificationId });
    } catch (error) {
      console.error('Failed to mark notification as read:', error);
    }
  };

  const markAllAsRead = async () => {
    try {
      await notificationService.markAllAsRead();
      dispatch({ type: 'MARK_ALL_AS_READ' });
    } catch (error) {
      console.error('Failed to mark all notifications as read:', error);
    }
  };

  const refreshNotifications = async () => {
    try {
      dispatch({ type: 'SET_LOADING', payload: true });
      const notifications = await notificationService.getNotifications();
      dispatch({ type: 'SET_NOTIFICATIONS', payload: normalizeNotifications(notifications) });
      
      const unreadCount = await notificationService.getUnreadCount();
      dispatch({ type: 'SET_UNREAD_COUNT', payload: normalizeUnreadCount(unreadCount) });
    } catch (error) {
      dispatch({ type: 'SET_ERROR', payload: error.message });
    }
  };

  const value = {
    ...state,
    addNotification,
    markAsRead,
    markAllAsRead,
    refreshNotifications,
  };

  return (
    <NotificationContext.Provider value={value}>
      {children}
    </NotificationContext.Provider>
  );
};

export const useNotifications = () => {
  const context = useContext(NotificationContext);
  if (!context) {
    throw new Error('useNotifications must be used within a NotificationProvider');
  }
  return context;
};

export default NotificationContext;
