import React from 'react';
import { NavLink } from 'react-router-dom';
import { 
  Home, 
  User, 
  Settings, 
  Calendar, 
  Mail, 
  Shield,
  ChevronDown 
} from 'lucide-react';
import { useAuth } from '../../contexts/AuthContext';

const Sidebar = () => {
  const { user } = useAuth();

  const menuItems = [
    { path: '/', icon: Home, label: 'Dashboard' },
    { path: '/profile', icon: User, label: 'Profile' },
    { path: '/bookings', icon: Calendar, label: 'Bookings' },
    { path: '/tickets', icon: Mail, label: 'Tickets' },
  ];

  const adminMenuItems = [
    { path: '/admin', icon: Shield, label: 'Admin Panel' },
  ];

  return (
    <div className="w-64 bg-white shadow-lg h-screen sticky top-0 hidden md:block">
      <nav className="mt-8">
        <div className="px-4 space-y-2">
          {menuItems.map((item) => (
            <NavLink
              key={item.path}
              to={item.path}
              className={({ isActive }) =>
                `flex items-center px-4 py-3 text-sm font-medium rounded-lg transition-colors ${
                  isActive
                    ? 'bg-blue-50 text-blue-700 border-r-2 border-blue-700'
                    : 'text-gray-600 hover:bg-gray-50 hover:text-gray-900'
                }`
              }
            >
              <item.icon className="w-5 h-5 mr-3" />
              {item.label}
            </NavLink>
          ))}

          {user?.role === 'ADMIN' && (
            <>
              <div className="border-t border-gray-200 my-4"></div>
              {adminMenuItems.map((item) => (
                <NavLink
                  key={item.path}
                  to={item.path}
                  className={({ isActive }) =>
                    `flex items-center px-4 py-3 text-sm font-medium rounded-lg transition-colors ${
                      isActive
                        ? 'bg-blue-50 text-blue-700 border-r-2 border-blue-700'
                        : 'text-gray-600 hover:bg-gray-50 hover:text-gray-900'
                    }`
                  }
                >
                  <item.icon className="w-5 h-5 mr-3" />
                  {item.label}
                </NavLink>
              ))}
            </>
          )}
        </div>
      </nav>
    </div>
  );
};

export default Sidebar;
