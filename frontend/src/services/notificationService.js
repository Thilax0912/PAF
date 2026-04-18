import api from './api';

export const notificationService = {
  getNotifications: async (page = 0, size = 10) => {
    const response = await api.get(`/notifications?page=${page}&size=${size}`);
    return response.data;
  },

  getUnreadNotifications: async () => {
    const response = await api.get('/notifications/unread');
    return response.data;
  },

  getUnreadCount: async () => {
    const response = await api.get('/notifications/unread/count');
    return response.data;
  },

  markAsRead: async (notificationId) => {
    const response = await api.put(`/notifications/${notificationId}/read`);
    return response.data;
  },

  markAllAsRead: async () => {
    const response = await api.put('/notifications/read-all');
    return response.data;
  },

  getNotificationsByType: async (type) => {
    const response = await api.get(`/notifications/type/${type}`);
    return response.data;
  },

  getNotificationsByReference: async (referenceType, referenceId) => {
    const response = await api.get(`/notifications/reference/${referenceType}/${referenceId}`);
    return response.data;
  },

  deleteNotification: async (notificationId) => {
    const response = await api.delete(`/notifications/${notificationId}`);
    return response.data;
  },
};

export const adminNotificationService = {
  createNotification: async (userId, type, message, referenceId = null, referenceType = null) => {
    const params = new URLSearchParams({
      userId,
      type,
      message,
    });
    
    if (referenceId) params.append('referenceId', referenceId);
    if (referenceType) params.append('referenceType', referenceType);

    const response = await api.post(`/admin/notifications/create?${params}`);
    return response.data;
  },

  deleteNotificationsByReference: async (referenceType, referenceId) => {
    const response = await api.delete(`/admin/notifications/reference/${referenceType}/${referenceId}`);
    return response.data;
  },
};

export default notificationService;
