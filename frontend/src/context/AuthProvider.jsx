import { useState, useEffect } from 'react';
import { AuthContext } from './AuthContext';
import authService from '../services/authService';

export const AuthProvider = ({ children }) => {
  // Restore user state directly from localStorage so refresh never redirects to login
  const [user, setUser] = useState(() => {
    try {
      const storedUser = localStorage.getItem('tp_user');
      return storedUser ? JSON.parse(storedUser) : null;
    } catch (e) {
      console.error('Failed to parse stored auth user:', e);
      return null;
    }
  });

  const [loading, setLoading] = useState(false);

  // Synchronize and validate stored token on app startup without kicking the user out
  useEffect(() => {
    const token = localStorage.getItem('tp_auth_token');
    const storedUser = localStorage.getItem('tp_user');

    if (token && storedUser) {
      authService
        .getCurrentUser()
        .then((userData) => {
          if (userData && userData.email) {
            const formattedUser = {
              id: userData.userId || userData.id,
              name: userData.fullName || userData.name,
              email: userData.email,
              role: userData.role,
            };
            setUser(formattedUser);
            localStorage.setItem('tp_user', JSON.stringify(formattedUser));
          }
        })
        .catch((err) => {
          // Gracefully keep stored session active on network delay/refresh
          console.warn('Session verification fallback to stored session:', err?.message || err);
        });
    }
  }, []);

  const login = async (email, password) => {
    const response = await authService.login({ email, password });

    const authUser = {
      id: response.userId,
      name: response.fullName,
      email: response.email,
      role: response.role,
    };

    localStorage.setItem('tp_auth_token', response.token);
    localStorage.setItem('tp_user', JSON.stringify(authUser));

    setUser(authUser);
    return authUser;
  };

  const register = async (fullName, email, password, role) => {
    const response = await authService.register({
      fullName,
      email,
      password,
      role,
    });

    const authUser = {
      id: response.userId,
      name: response.fullName,
      email: response.email,
      role: response.role,
    };

    if (response.token) {
      localStorage.setItem('tp_auth_token', response.token);
      localStorage.setItem('tp_user', JSON.stringify(authUser));
      setUser(authUser);
    }

    return authUser;
  };

  const updateUser = (updatedFields) => {
    setUser((prev) => {
      if (!prev) return prev;
      const updated = { ...prev, ...updatedFields };
      try {
        localStorage.setItem('tp_user', JSON.stringify(updated));
      } catch (e) {
        console.error('Failed to update tp_user in localStorage:', e);
      }
      return updated;
    });
  };

  const logout = () => {
    authService.logout();
    setUser(null);
  };

  const value = {
    user,
    isAuthenticated: !!user,
    loading,
    login,
    register,
    updateUser,
    logout,
  };

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
};

export default AuthProvider;
