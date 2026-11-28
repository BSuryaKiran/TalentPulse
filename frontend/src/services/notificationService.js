/**
 * Notification Service for Job Seeker Real-Time Opportunity Alerts
 * Matches newly published jobs with the candidate's preferred domain or skills
 */

const STORAGE_KEY = 'tp_notifications';

export const getStoredNotifications = (userEmail = '') => {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (!raw) return [];
    const list = JSON.parse(raw);
    if (!Array.isArray(list)) return [];
    if (!userEmail) return list;
    return list.filter((n) => !n.recipientEmail || n.recipientEmail.toLowerCase() === userEmail.toLowerCase());
  } catch {
    return [];
  }
};

export const saveNotification = (notification) => {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    const list = raw ? JSON.parse(raw) : [];
    const updated = [notification, ...list.filter((n) => n.id !== notification.id)].slice(0, 50); // Keep last 50
    localStorage.setItem(STORAGE_KEY, JSON.stringify(updated));
    // Dispatch window event so open tabs/components update badge immediately
    window.dispatchEvent(new Event('tp_notifications_updated'));
    return updated;
  } catch {
    return [];
  }
};

export const markNotificationAsRead = (id) => {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (!raw) return;
    const list = JSON.parse(raw);
    const updated = list.map((n) => (n.id === id ? { ...n, isRead: true } : n));
    localStorage.setItem(STORAGE_KEY, JSON.stringify(updated));
    window.dispatchEvent(new Event('tp_notifications_updated'));
  } catch {
    // ignore
  }
};

export const markAllNotificationsAsRead = (userEmail = '') => {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (!raw) return;
    const list = JSON.parse(raw);
    const updated = list.map((n) => {
      if (!userEmail || !n.recipientEmail || n.recipientEmail.toLowerCase() === userEmail.toLowerCase()) {
        return { ...n, isRead: true };
      }
      return n;
    });
    localStorage.setItem(STORAGE_KEY, JSON.stringify(updated));
    window.dispatchEvent(new Event('tp_notifications_updated'));
  } catch {
    // ignore
  }
};

/**
 * Dispatches domain match notifications to job seekers when a recruiter creates/publishes a job
 */
export const dispatchJobDomainAlert = (job) => {
  if (!job || !job.domainRole) return;

  const notification = {
    id: `notif-${Date.now()}-${Math.random().toString(36).substring(2, 7)}`,
    type: 'DOMAIN_MATCH',
    title: `New Opportunity in ${job.domainRole}`,
    message: `${job.company || job.companyName || 'A top employer'} posted "${job.title}" matching your interest in ${job.domainRole}. Apply now!`,
    jobId: String(job.id),
    domainRole: job.domainRole,
    company: job.company || job.companyName || 'TalentPulse Employer',
    location: job.location || 'Remote',
    timestamp: new Date().toISOString(),
    isRead: false,
  };

  saveNotification(notification);
};
