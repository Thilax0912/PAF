import api from './api';

export const adminService = {
  getAllUsers: async (page = 0, size = 10, sortBy = 'id', sortDir = 'desc') => {
    const response = await api.get(`/admin/users?page=${page}&size=${size}&sortBy=${sortBy}&sortDir=${sortDir}`);
    return response.data;
  },

  getUserById: async (userId) => {
    const response = await api.get(`/admin/users/${userId}`);
    return response.data;
  },

  updateUserRole: async (userId, role) => {
    const response = await api.put(`/admin/users/${userId}/role?role=${role}`);
    return response.data;
  },

  disableUser: async (userId) => {
    const response = await api.post(`/admin/users/${userId}/disable`);
    return response.data;
  },

  enableUser: async (userId) => {
    const response = await api.post(`/admin/users/${userId}/enable`);
    return response.data;
  },

  getUsersByRole: async (role) => {
    const response = await api.get(`/admin/users/role/${role}`);
    return response.data;
  },
};

export default adminService;
