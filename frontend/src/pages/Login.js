import React from 'react';
import MockLogin from './MockLogin';
import { useAuth } from '../contexts/AuthContext';
import authService from '../services/authService';
import { Chrome } from 'lucide-react';

const Login = () => {
  const { loading } = useAuth();
  const [useMockLogin, setUseMockLogin] = React.useState(false);

  const handleGoogleLogin = () => {
    authService.loginWithGoogle();
  };

  if (loading) {
    return (
      <div className="min-h-screen flex items-center justify-center bg-gray-100">
        <div className="text-center">
          <div className="animate-spin rounded-full h-12 w-12 border-b-2 border-blue-600 mx-auto"></div>
          <p className="mt-4 text-gray-600">Authenticating...</p>
        </div>
      </div>
    );
  }

  if (useMockLogin) {
    return <MockLogin />;
  }

  return (
    <div className="min-h-screen flex items-center justify-center bg-gray-100">
      <div className="max-w-md w-full space-y-8 p-8">
        <div>
          <h2 className="text-center text-3xl font-extrabold text-gray-900">
            Smart Campus Hub
          </h2>
          <p className="mt-2 text-center text-sm text-gray-600">
            Choose your login method
          </p>
        </div>
        
        <div className="space-y-4">
          <button
            onClick={handleGoogleLogin}
            className="w-full flex items-center justify-center px-4 py-3 border border-gray-300 rounded-lg shadow-sm text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-blue-500"
          >
            <Chrome className="w-5 h-5 mr-2" />
            Sign in with Google
          </button>
          
          <div className="relative">
            <div className="absolute inset-0 flex items-center">
              <div className="w-full border-t border-gray-300" />
            </div>
            <div className="relative flex justify-center text-sm">
              <span className="px-2 bg-gray-100 text-gray-500">OR</span>
            </div>
          </div>
          
          <button
            onClick={() => setUseMockLogin(true)}
            className="w-full flex items-center justify-center px-4 py-3 border border-gray-300 rounded-lg shadow-sm text-sm font-medium text-gray-700 bg-white hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500"
          >
            Use Mock Login (Testing)
          </button>
        </div>
        
        <div className="text-center">
          <p className="text-xs text-gray-500">
            Mock login is for testing purposes only.
            <br />
            For production, configure Google OAuth2 credentials.
          </p>
        </div>
      </div>
    </div>
  );
};

export default Login;
