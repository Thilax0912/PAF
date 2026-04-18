import React from 'react';
import { useAuth } from '../contexts/AuthContext';
import { useNotifications } from '../contexts/NotificationContext';
import { Bell, Calendar, Mail, User, Settings } from 'lucide-react';

const Dashboard = () => {
  const { user } = useAuth();
  const { notifications, unreadCount } = useNotifications();
  const recentNotifications = Array.isArray(notifications) ? notifications.slice(0, 5) : [];

  const stats = [
    { label: 'Unread Notifications', value: unreadCount, icon: Bell, color: 'bg-blue-500' },
    { label: 'Total Bookings', value: '12', icon: Calendar, color: 'bg-green-500' },
    { label: 'Active Tickets', value: '3', icon: Mail, color: 'bg-yellow-500' },
    { label: 'Profile Complete', value: '85%', icon: User, color: 'bg-purple-500' },
  ];

  return (
    <div className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold text-gray-900">Dashboard</h1>
        <p className="text-gray-600">Welcome back, {user?.fullName}!</p>
      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-4 gap-6">
        {stats.map((stat, index) => (
          <div key={index} className="bg-white rounded-lg shadow-md p-6">
            <div className="flex items-center justify-between">
              <div>
                <p className="text-sm font-medium text-gray-600">{stat.label}</p>
                <p className="text-2xl font-bold text-gray-900">{stat.value}</p>
              </div>
              <div className={`${stat.color} p-3 rounded-lg`}>
                <stat.icon className="w-6 h-6 text-white" />
              </div>
            </div>
          </div>
        ))}
      </div>

      <div className="grid grid-cols-1 lg:grid-cols-2 gap-6">
        <div className="bg-white rounded-lg shadow-md p-6">
          <h2 className="text-lg font-semibold text-gray-900 mb-4">Recent Notifications</h2>
          <div className="space-y-3">
            {recentNotifications.map((notification) => (
              <div key={notification.id} className="flex items-start space-x-3 p-3 bg-gray-50 rounded-lg">
                <div className={`w-2 h-2 rounded-full mt-2 ${
                  notification.type === 'BOOKING' ? 'bg-blue-500' :
                  notification.type === 'TICKET' ? 'bg-yellow-500' :
                  notification.type === 'COMMENT' ? 'bg-green-500' :
                  'bg-red-500'
                }`}></div>
                <div className="flex-1">
                  <p className={`text-sm ${!notification.isRead ? 'font-semibold' : ''} text-gray-900`}>
                    {notification.message}
                  </p>
                  <p className="text-xs text-gray-500 mt-1">
                    {new Date(notification.createdAt).toLocaleDateString()}
                  </p>
                </div>
              </div>
            ))}
            {recentNotifications.length === 0 && (
              <p className="text-gray-500 text-center py-4">No notifications</p>
            )}
          </div>
        </div>

        <div className="bg-white rounded-lg shadow-md p-6">
          <h2 className="text-lg font-semibold text-gray-900 mb-4">Quick Actions</h2>
          <div className="space-y-3">
            <button className="w-full text-left px-4 py-3 bg-gray-50 rounded-lg hover:bg-gray-100 transition-colors">
              <div className="flex items-center justify-between">
                <span className="text-sm font-medium text-gray-900">New Booking</span>
                <Calendar className="w-4 h-4 text-gray-600" />
              </div>
            </button>
            <button className="w-full text-left px-4 py-3 bg-gray-50 rounded-lg hover:bg-gray-100 transition-colors">
              <div className="flex items-center justify-between">
                <span className="text-sm font-medium text-gray-900">Create Ticket</span>
                <Mail className="w-4 h-4 text-gray-600" />
              </div>
            </button>
            <button className="w-full text-left px-4 py-3 bg-gray-50 rounded-lg hover:bg-gray-100 transition-colors">
              <div className="flex items-center justify-between">
                <span className="text-sm font-medium text-gray-900">Update Profile</span>
                <Settings className="w-4 h-4 text-gray-600" />
              </div>
            </button>
          </div>
        </div>
      </div>
    </div>
  );
};

export default Dashboard;
