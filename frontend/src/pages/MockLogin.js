import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useAuth } from '../contexts/AuthContext';
import api from '../services/api';
import { User, Mail, Shield } from 'lucide-react';

const MockLogin = () => {
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();
  const { login } = useAuth();

  const mockUsers = [
    {
      id: 'admin',
      email: 'admin@campus.edu',
      name: 'Admin User',
      role: 'ADMIN',
      icon: Shield,
      color: 'bg-purple-500',
      description: 'Full system access'
    },
    {
      id: 'user',
      email: 'user@campus.edu',
      name: 'Regular User',
      role: 'USER',
      icon: User,
      color: 'bg-blue-500',
      description: 'Basic user access'
    },
    {
      id: 'technician',
      email: 'tech@campus.edu',
      name: 'Technician User',
      role: 'TECHNICIAN',
      icon: Mail,
      color: 'bg-green-500',
      description: 'Ticket management access'
    }
  ];

  const handleMockLogin = async (user) => {
    setLoading(true);
    try {
      const response = await api.post('/mock/login', {
          email: user.email,
          name: user.name,
          role: user.role
      });
      const data = response.data;
      
      login(data.token, {
        id: data.id,
        name: data.name,
        email: data.email,
        role: data.role
      });
      navigate('/');
    } catch (error) {
      console.error('Mock login error:', error);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-100">
      <div className="max-w-md w-full space-y-8 p-8">
        <div>
          <h2 className="text-center text-3xl font-extrabold text-gray-900">
            Smart Campus Hub
          </h2>
          <p className="mt-2 text-center text-sm text-gray-600">
            Mock Login for Testing
          </p>
        </div>
        
        <div className="space-y-4">
          {mockUsers.map((user) => {
            const Icon = user.icon;
            return (
              <button
                key={user.id}
                onClick={() => handleMockLogin(user)}
                disabled={loading}
                className="w-full flex items-center justify-between p-4 bg-white rounded-lg shadow-md hover:shadow-lg transition-shadow disabled:opacity-50 disabled:cursor-not-allowed"
              >
                <div className="flex items-center space-x-3">
                  <div className={`${user.color} p-2 rounded-lg`}>
                    <Icon className="w-5 h-5 text-white" />
                  </div>
                  <div className="text-left">
                    <p className="font-medium text-gray-900">{user.name}</p>
                    <p className="text-sm text-gray-500">{user.email}</p>
                    <p className="text-xs text-gray-400">{user.description}</p>
                  </div>
                </div>
                <div className="text-sm font-medium text-gray-500 bg-gray-100 px-2 py-1 rounded">
                  {user.role}
                </div>
              </button>
            );
          })}
        </div>

        <div className="text-center">
          <p className="text-xs text-gray-500">
            This is a mock login for testing purposes.
            <br />
            For production, configure Google OAuth2 credentials.
          </p>
        </div>
      </div>
    </div>
  );
};

export default MockLogin;
