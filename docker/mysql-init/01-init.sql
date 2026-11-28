-- TalentPulse MySQL Initialization Script
CREATE DATABASE IF NOT EXISTS talentpulse_auth;
CREATE DATABASE IF NOT EXISTS talentpulse_jobs;
CREATE DATABASE IF NOT EXISTS talentpulse_applications;

GRANT ALL PRIVILEGES ON talentpulse_auth.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON talentpulse_jobs.* TO 'root'@'%';
GRANT ALL PRIVILEGES ON talentpulse_applications.* TO 'root'@'%';
FLUSH PRIVILEGES;
