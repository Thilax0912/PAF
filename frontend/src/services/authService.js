import api from './api';

export const authService = {
  getCurrentUser: async () => {
    const response = await api.get('/auth/me');
    return response.data;
  },

  validateToken: async () => {
    const response = await api.post('/auth/validate');
    return response.data;
  },

  refreshToken: async () => {
    const response = await api.post('/auth/refresh');
    return response.data;
  },

  updateNotificationPreferences: async (preferences) => {
    const response = await api.put('/user/notification-preferences', preferences);
    return response.data;
  },

  getProfile: async () => {
    const response = await api.get('/user/profile');
    return response.data;
  },

  loginWithGoogle: () => {
    window.location.href = `${api.defaults.baseURL}/oauth2/authorization/google`;
  },

  logout: () => {
    localStorage.removeItem('token');
    localStorage.removeItem('user');
    window.location.href = '/login';
  },
};

export default authService;
