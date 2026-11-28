// 10 Predefined Industry Domains / Roles for Job Requisitions
export const JOB_DOMAINS = [
  'Software Engineering',
  'Data Science & AI',
  'Cloud & DevOps',
  'Cybersecurity',
  'Product Management',
  'UI/UX Design',
  'Quality Assurance & Testing',
  'Full Stack Development',
  'Mobile App Development',
  'IT Infrastructure & Systems',
];

export const INITIAL_JOBS = [
  {
    id: 'job-101',
    title: 'Senior React Developer',
    company: 'CloudPulse Technologies',
    companyName: 'CloudPulse Technologies',
    domainRole: 'UI/UX Design',
    location: 'San Francisco, CA',
    isRemote: true,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$110,000 - $140,000',
    department: 'Frontend Engineering',
    postedDate: '2026-03-01',
    deadline: '2026-04-15',
    skills: ['React', 'JavaScript', 'Redux', 'TypeScript', 'Tailwind CSS', 'Vite'],
    description:
      'CloudPulse Technologies is looking for a passionate Senior React Developer to join our Cloud Applications team. You will build highly interactive, accessible, and performant user interfaces for enterprise analytics workflows.',
    responsibilities: [
      'Architect and build modern, responsive web interfaces using React and JavaScript.',
      'Collaborate with backend engineers to define API endpoints and data models.',
      'Optimize web application performance, accessibility, and cross-browser compatibility.',
    ],
    qualifications: [
      '3+ years of professional web application development experience with React.',
      'Strong proficiency in JavaScript (ES6+), HTML5, CSS3, and DOM manipulation.',
      'Experience with REST APIs, state management libraries, and Vite/Webpack.',
    ],
  },
  {
    id: 'job-102',
    title: 'Java Backend Developer',
    company: 'Apex Systems Enterprise',
    companyName: 'Apex Systems Enterprise',
    domainRole: 'Software Engineering',
    location: 'New York, NY',
    isRemote: false,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$120,000 - $150,000',
    department: 'Backend Engineering',
    postedDate: '2026-03-03',
    deadline: '2026-04-20',
    skills: ['Java', 'Spring Boot', 'Microservices', 'PostgreSQL', 'Docker', 'REST API'],
    description:
      'Apex Systems is seeking a Java Backend Developer to build scalable microservices powering our core workforce management portal.',
    responsibilities: [
      'Develop robust Spring Boot microservices and RESTful API endpoints.',
      'Design clean database schemas and write efficient SQL queries.',
    ],
    qualifications: [
      '3+ years of experience developing backend applications in Java and Spring Boot.',
      'Solid knowledge of microservice architecture and relational databases.',
    ],
  },
  {
    id: 'job-103',
    title: 'Software Engineer - Full Stack',
    company: 'NexGen Software Solutions',
    companyName: 'NexGen Software Solutions',
    domainRole: 'Full Stack Development',
    location: 'Austin, TX',
    isRemote: true,
    employmentType: 'Full Time',
    experienceLevel: '0–2 Years',
    salaryRange: '$85,000 - $105,000',
    department: 'Product Engineering',
    postedDate: '2026-03-05',
    deadline: '2026-04-10',
    skills: ['React', 'Node.js', 'Java', 'JavaScript', 'MySQL', 'Git'],
    description:
      'NexGen Software is hiring an enthusiastic Full Stack Software Engineer to build features across our web portal and cloud backend.',
    responsibilities: [
      'Develop end-to-end features from front-end React components to backend APIs.',
      'Write clean, modular code with comprehensive unit and integration tests.',
    ],
    qualifications: [
      'Proficiency with React and modern server languages (Node.js or Java).',
      'Solid grasp of relational databases and REST API principles.',
    ],
  },
  {
    id: 'job-104',
    title: 'Cloud & DevOps Engineer',
    company: 'Stratum Cloud Systems',
    companyName: 'Stratum Cloud Systems',
    domainRole: 'Cloud & DevOps',
    location: 'Seattle, WA',
    isRemote: true,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$125,000 - $155,000',
    department: 'Infrastructure',
    postedDate: '2026-03-07',
    deadline: '2026-04-25',
    skills: ['AWS', 'Kubernetes', 'Docker', 'Terraform', 'CI/CD', 'Linux'],
    description:
      'Build and maintain highly available cloud infrastructure, Kubernetes clusters, and automated deployment pipelines.',
    responsibilities: [
      'Manage multi-region AWS cloud infrastructure and Kubernetes workloads.',
      'Build and maintain CI/CD pipelines for microservice container deployments.',
    ],
    qualifications: [
      '3+ years of experience with AWS, Docker, Kubernetes, and Infrastructure as Code.',
    ],
  },
  {
    id: 'job-105',
    title: 'Machine Learning / AI Engineer',
    company: 'NeuralSphere AI Labs',
    companyName: 'NeuralSphere AI Labs',
    domainRole: 'Data Science & AI',
    location: 'Boston, MA',
    isRemote: true,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$135,000 - $170,000',
    department: 'AI Research',
    postedDate: '2026-03-08',
    deadline: '2026-04-30',
    skills: ['Python', 'PyTorch', 'HuggingFace', 'FastAPI', 'NLP', 'LangChain'],
    description:
      'Design, train, and deploy advanced machine learning models and large language model workflows for intelligent search and recommendation.',
    responsibilities: [
      'Develop neural network architectures and productionize LLM agents.',
      'Optimize latency and throughput of inference pipelines.',
    ],
    qualifications: [
      'Strong mathematics, statistics, and deep learning foundation with PyTorch.',
    ],
  },
  {
    id: 'job-106',
    title: 'Cybersecurity Analyst',
    company: 'CyberGuard Defense',
    companyName: 'CyberGuard Defense',
    domainRole: 'Cybersecurity',
    location: 'Washington, DC',
    isRemote: false,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$115,000 - $145,000',
    department: 'Security Operations',
    postedDate: '2026-03-10',
    deadline: '2026-04-28',
    skills: ['SIEM', 'Network Security', 'Penetration Testing', 'OAuth2', 'SOC'],
    description:
      'Protect critical enterprise systems through real-time threat monitoring, vulnerability analysis, and incident response.',
    responsibilities: [
      'Conduct vulnerability scans, threat modeling, and security audits.',
      'Maintain perimeter defenses, firewalls, and authentication policies.',
    ],
    qualifications: [
      'Experience in security operations, ethical hacking, or network administration.',
    ],
  },
  {
    id: 'job-107',
    title: 'Technical Product Manager',
    company: 'Vanguard Digital',
    companyName: 'Vanguard Digital',
    domainRole: 'Product Management',
    location: 'Austin, TX',
    isRemote: true,
    employmentType: 'Full Time',
    experienceLevel: '5+ Years',
    salaryRange: '$130,000 - $165,000',
    department: 'Product',
    postedDate: '2026-03-11',
    deadline: '2026-05-01',
    skills: ['Agile', 'Scrum', 'Product Roadmap', 'Jira', 'User Research', 'Data Analytics'],
    description:
      'Lead cross-functional engineering and design squads to deliver high-impact cloud recruiting tools.',
    responsibilities: [
      'Define product strategy, backlog priorities, and feature specifications.',
      'Work alongside recruiters and candidates to map user journey improvements.',
    ],
    qualifications: [
      'Proven experience driving SaaS or enterprise software products to market.',
    ],
  },
  {
    id: 'job-108',
    title: 'QA Automation Engineer',
    company: 'QualityFirst Technologies',
    companyName: 'QualityFirst Technologies',
    domainRole: 'Quality Assurance & Testing',
    location: 'Chicago, IL',
    isRemote: true,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$95,000 - $125,000',
    department: 'Engineering Quality',
    postedDate: '2026-03-12',
    deadline: '2026-04-22',
    skills: ['Selenium', 'Cypress', 'Java', 'TestNG', 'Postman', 'CI/CD'],
    description:
      'Ensure impeccable software quality by architecting automated test frameworks for web and microservice platforms.',
    responsibilities: [
      'Write end-to-end regression tests and automated smoke test suites.',
      'Partner with developers to identify edge cases and performance bottlenecks.',
    ],
    qualifications: [
      'Experience with Cypress, Selenium WebDriver, and automated API testing.',
    ],
  },
  {
    id: 'job-109',
    title: 'Mobile Engineer (React Native & Flutter)',
    company: 'AppVibe Studio',
    companyName: 'AppVibe Studio',
    domainRole: 'Mobile App Development',
    location: 'San Jose, CA',
    isRemote: true,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$115,000 - $145,000',
    department: 'Mobile Engineering',
    postedDate: '2026-03-13',
    deadline: '2026-04-29',
    skills: ['React Native', 'Flutter', 'iOS', 'Android', 'TypeScript', 'REST APIs'],
    description:
      'Deliver world-class mobile experiences for hundreds of thousands of active job seekers across iOS and Android.',
    responsibilities: [
      'Build responsive mobile applications with smooth native animations.',
      'Integrate push notifications, background sync, and offline storage.',
    ],
    qualifications: [
      '2+ years developing mobile apps with React Native or Flutter.',
    ],
  },
  {
    id: 'job-110',
    title: 'Systems & Infrastructure Administrator',
    company: 'CoreTech Global',
    companyName: 'CoreTech Global',
    domainRole: 'IT Infrastructure & Systems',
    location: 'Dallas, TX',
    isRemote: false,
    employmentType: 'Full Time',
    experienceLevel: '2–5 Years',
    salaryRange: '$85,000 - $110,000',
    department: 'IT Operations',
    postedDate: '2026-03-14',
    deadline: '2026-04-27',
    skills: ['Linux', 'Bash', 'System Administration', 'Networking', 'Storage'],
    description:
      'Maintain on-premise and hybrid cloud server infrastructure, DNS routing, and enterprise workstation security.',
    responsibilities: [
      'Configure Linux server instances, monitor system health, and manage backups.',
      'Troubleshoot hardware, hypervisors, and enterprise networks.',
    ],
    qualifications: [
      'Strong command line proficiency in Linux (RHEL, Ubuntu) and networking fundamentals.',
    ],
  },
];

// Helper to get local jobs from localStorage or fallback to initial jobs
export const getJobs = () => {
  try {
    const stored = localStorage.getItem('tp_jobs');
    if (stored) {
      const parsed = JSON.parse(stored);
      if (Array.isArray(parsed) && parsed.length > 0) {
        return parsed;
      }
    }
  } catch {
    // Ignore and fallback
  }
  return INITIAL_JOBS;
};

export const saveJobs = (jobs) => {
  try {
    localStorage.setItem('tp_jobs', JSON.stringify(jobs));
  } catch {
    // Ignore
  }
};

export const getJobById = (id) => {
  const jobs = getJobs();
  return jobs.find((job) => String(job.id) === String(id)) || null;
};

