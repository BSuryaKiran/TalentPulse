import axios from 'axios';

// Central API Gateway Entry Point (Proxied via Vite dev server or direct to Port 8080)
const API_BASE_URL =
  import.meta.env.VITE_API_BASE_URL ||
  (typeof window !== 'undefined' && (window.location.port === '5173' || window.location.port === '80' || window.location.port === '') ? '' : 'http://localhost:8080');

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
  timeout: 10000,
});

// Request interceptor to automatically attach JWT token
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('tp_auth_token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

// Response interceptor for unauthorized handling without aggressive session wipes
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && error.response.status === 401) {
      const url = error.config?.url || '';
      // Only clear credentials if the auth verification endpoint explicitly rejects the token
      if (url.includes('/auth/me')) {
        const token = localStorage.getItem('tp_auth_token');
        if (token && !token.startsWith('demo-')) {
          localStorage.removeItem('tp_auth_token');
          localStorage.removeItem('tp_user');
        }
      }
    }
    return Promise.reject(error);
  }
);

/**
 * Formats API errors into clean, user-friendly messages
 */
export const formatApiError = (error, defaultMessage = 'An unexpected error occurred.') => {
  if (!error) return defaultMessage;

  // Network / Connection Error (e.g. backend or gateway is offline)
  if (!error.response || error.code === 'ERR_NETWORK' || error.message === 'Network Error') {
    return 'Unable to connect to the server. Please ensure the API Gateway and microservices are running.';
  }

  const status = error.response.status;
  const data = error.response.data;

  if (status === 400) {
    if (data?.fieldErrors && typeof data.fieldErrors === 'object') {
      const firstFieldErr = Object.values(data.fieldErrors)[0];
      if (firstFieldErr) return firstFieldErr;
    }
    return data?.message || 'Invalid input data provided. Please check your submission.';
  }

  if (status === 401) {
    return 'Your session has expired. Please sign in again.';
  }

  if (status === 403) {
    return 'You are not authorized to perform this action.';
  }

  if (status === 404) {
    return data?.message || 'The requested resource was not found.';
  }

  if (status === 409) {
    return data?.message || 'This action conflicts with existing data (e.g. duplicate application).';
  }

  if (status === 500) {
    return 'Something went wrong on the server. Please try again later.';
  }

  return data?.message || error.message || defaultMessage;
};

export default api;

