import { useState, useEffect, useRef } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../../context/useAuth';
import ThemeToggle from '../common/ThemeToggle';
import {
  getStoredNotifications,
  markNotificationAsRead,
  markAllNotificationsAsRead,
} from '../../services/notificationService';
import {
  Briefcase,
  LogOut,
  Menu,
  UserCheck,
  Search,
  Bell,
  CheckCircle2,
  Sparkles,
  ExternalLink,
} from 'lucide-react';

const JobSeekerNavbar = ({ onToggleSidebar }) => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const [notifications, setNotifications] = useState([]);
  const [showDropdown, setShowDropdown] = useState(false);
  const dropdownRef = useRef(null);

  // Sync notifications
  const loadNotifications = () => {
    const list = getStoredNotifications(user?.email);
    setNotifications(list);
  };

  useEffect(() => {
    loadNotifications();

    const handleUpdate = () => {
      loadNotifications();
    };

    window.addEventListener('tp_notifications_updated', handleUpdate);
    return () => {
      window.removeEventListener('tp_notifications_updated', handleUpdate);
    };
  }, [user]);

  // Close dropdown on outside click
  useEffect(() => {
    const handleClickOutside = (e) => {
      if (dropdownRef.current && !dropdownRef.current.contains(e.target)) {
        setShowDropdown(false);
      }
    };
    document.addEventListener('mousedown', handleClickOutside);
    return () => {
      document.removeEventListener('mousedown', handleClickOutside);
    };
  }, []);

  const unreadCount = notifications.filter((n) => !n.isRead).length;

  const handleNotificationClick = (n) => {
    markNotificationAsRead(n.id);
    setShowDropdown(false);
    if (n.jobId) {
      navigate(`/jobs/${n.jobId}`);
    } else {
      navigate('/jobs');
    }
  };

  const handleMarkAllRead = (e) => {
    e.stopPropagation();
    markAllNotificationsAsRead(user?.email);
    loadNotifications();
  };

  const handleLogout = () => {
    logout();
    navigate('/login');
  };

  return (
    <header className="jobseeker-navbar">
      <div className="navbar-left">
        <button
          onClick={onToggleSidebar}
          className="sidebar-toggle-btn"
          aria-label="Toggle Navigation Menu"
        >
          <Menu size={20} />
        </button>

        <Link to="/job-seeker" className="brand-logo">
          <div className="brand-icon">
            <Briefcase size={22} className="brand-symbol" />
          </div>
          <div className="brand-text">
            <span className="brand-name">TalentPulse</span>
            <span className="brand-tagline">Job Seeker Workspace</span>
          </div>
        </Link>
      </div>

      <div className="navbar-right">
        <Link to="/jobs" className="nav-quick-search" title="Search Jobs">
          <Search size={16} />
          <span className="search-placeholder-text">Browse Jobs...</span>
        </Link>

        {/* Real-Time Domain Opportunity Notification Bell */}
        <div className="relative" ref={dropdownRef} style={{ position: 'relative' }}>
          <button
            onClick={() => setShowDropdown((prev) => !prev)}
            className="btn btn-outline btn-sm"
            style={{
              position: 'relative',
              padding: '0.4rem 0.6rem',
              display: 'inline-flex',
              alignItems: 'center',
              justifyContent: 'center',
              borderRadius: '0.5rem',
            }}
            title="Domain Match Notifications"
          >
            <Bell size={18} />
            {unreadCount > 0 && (
              <span
                style={{
                  position: 'absolute',
                  top: '-4px',
                  right: '-4px',
                  backgroundColor: '#ef4444',
                  color: '#ffffff',
                  fontSize: '0.6875rem',
                  fontWeight: '700',
                  height: '18px',
                  minWidth: '18px',
                  padding: '0 4px',
                  borderRadius: '9999px',
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'center',
                  border: '2px solid white',
                }}
              >
                {unreadCount > 9 ? '9+' : unreadCount}
              </span>
            )}
          </button>

          {/* Notifications Dropdown Menu */}
          {showDropdown && (
            <div
              style={{
                position: 'absolute',
                right: 0,
                top: '110%',
                width: '340px',
                maxHeight: '440px',
                backgroundColor: 'var(--card-bg, #ffffff)',
                border: '1px solid var(--border-color, #e2e8f0)',
                borderRadius: '0.75rem',
                boxShadow: '0 10px 25px -5px rgba(0, 0, 0, 0.1), 0 8px 10px -6px rgba(0, 0, 0, 0.1)',
                zIndex: 1000,
                display: 'flex',
                flexDirection: 'column',
                overflow: 'hidden',
              }}
            >
              <div
                style={{
                  padding: '0.75rem 1rem',
                  borderBottom: '1px solid var(--border-color, #e2e8f0)',
                  display: 'flex',
                  alignItems: 'center',
                  justifyContent: 'space-between',
                  backgroundColor: 'var(--bg-subtle, #f8fafc)',
                }}
              >
                <div style={{ display: 'flex', alignItems: 'center', gap: '0.5rem' }}>
                  <Sparkles size={16} color="#3b82f6" />
                  <span style={{ fontWeight: 600, fontSize: '0.875rem' }}>
                    Domain Opportunities
                  </span>
                </div>
                {unreadCount > 0 && (
                  <button
                    onClick={handleMarkAllRead}
                    style={{
                      background: 'none',
                      border: 'none',
                      color: '#2563eb',
                      fontSize: '0.75rem',
                      fontWeight: 500,
                      cursor: 'pointer',
                    }}
                  >
                    Mark all read
                  </button>
                )}
              </div>

              <div style={{ overflowY: 'auto', maxHeight: '350px' }}>
                {notifications.length === 0 ? (
                  <div style={{ padding: '2rem 1rem', textAlign: 'center', color: '#64748b' }}>
                    <Bell size={28} style={{ margin: '0 auto 0.5rem', opacity: 0.4 }} />
                    <p style={{ fontSize: '0.875rem', margin: 0 }}>No notifications yet</p>
                    <p style={{ fontSize: '0.75rem', marginTop: '0.25rem' }}>
                      When recruiters post jobs in your matched domain, alerts will appear here.
                    </p>
                  </div>
                ) : (
                  notifications.map((n) => (
                    <div
                      key={n.id}
                      onClick={() => handleNotificationClick(n)}
                      style={{
                        padding: '0.75rem 1rem',
                        borderBottom: '1px solid var(--border-color, #f1f5f9)',
                        backgroundColor: n.isRead ? 'transparent' : 'rgba(59, 130, 246, 0.05)',
                        cursor: 'pointer',
                        transition: 'background-color 0.15s ease',
                      }}
                      onMouseEnter={(e) => {
                        e.currentTarget.style.backgroundColor = 'var(--bg-hover, #f8fafc)';
                      }}
                      onMouseLeave={(e) => {
                        e.currentTarget.style.backgroundColor = n.isRead
                          ? 'transparent'
                          : 'rgba(59, 130, 246, 0.05)';
                      }}
                    >
                      <div
                        style={{
                          display: 'flex',
                          alignItems: 'center',
                          justifyContent: 'space-between',
                          marginBottom: '0.25rem',
                        }}
                      >
                        <span
                          style={{
                            fontSize: '0.7rem',
                            fontWeight: 600,
                            padding: '0.1rem 0.4rem',
                            borderRadius: '4px',
                            backgroundColor: '#eff6ff',
                            color: '#1d4ed8',
                          }}
                        >
                          {n.domainRole || 'Opportunity'}
                        </span>
                        {!n.isRead && (
                          <span
                            style={{
                              width: '6px',
                              height: '6px',
                              borderRadius: '50%',
                              backgroundColor: '#3b82f6',
                            }}
                          />
                        )}
                      </div>
                      <p
                        style={{
                          fontSize: '0.8125rem',
                          fontWeight: n.isRead ? 400 : 600,
                          margin: '0 0 0.25rem 0',
                          lineHeight: 1.4,
                        }}
                      >
                        {n.title}
                      </p>
                      <p
                        style={{
                          fontSize: '0.75rem',
                          color: '#64748b',
                          margin: 0,
                          lineHeight: 1.3,
                        }}
                      >
                        {n.message}
                      </p>
                    </div>
                  ))
                )}
              </div>

              {notifications.length > 0 && (
                <div
                  style={{
                    padding: '0.5rem',
                    textAlign: 'center',
                    borderTop: '1px solid var(--border-color, #e2e8f0)',
                    backgroundColor: 'var(--bg-subtle, #f8fafc)',
                  }}
                >
                  <Link
                    to="/jobs"
                    onClick={() => setShowDropdown(false)}
                    style={{
                      fontSize: '0.75rem',
                      color: '#2563eb',
                      textDecoration: 'none',
                      fontWeight: 500,
                      display: 'inline-flex',
                      alignItems: 'center',
                      gap: '0.25rem',
                    }}
                  >
                    <span>View all matching jobs</span>
                    <ExternalLink size={12} />
                  </Link>
                </div>
              )}
            </div>
          )}
        </div>

        {user && (
          <div className="user-profile-badge">
            <span className="badge badge-seeker">
              <UserCheck size={14} style={{ marginRight: 4 }} />
              JOB SEEKER
            </span>
            <span className="user-name-display">{user.name || user.email}</span>
          </div>
        )}

        <ThemeToggle />

        <button
          onClick={handleLogout}
          className="btn btn-outline btn-sm logout-btn"
          title="Sign Out"
        >
          <LogOut size={16} />
          <span className="logout-text">Logout</span>
        </button>
      </div>
    </header>
  );
};

export default JobSeekerNavbar;
