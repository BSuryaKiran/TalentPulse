-- =====================================================================
-- TalentPulse: Microservices Database Setup & Inspection Script
-- Run this entire script in MySQL Workbench
-- =====================================================================

-- ---------------------------------------------------------------------
-- 1. CREATE DATABASES (One for each microservice)
-- ---------------------------------------------------------------------
CREATE DATABASE IF NOT EXISTS talentpulse_auth
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE DATABASE IF NOT EXISTS talentpulse_jobs
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE DATABASE IF NOT EXISTS talentpulse_applications
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Verify created databases
SHOW DATABASES LIKE 'talentpulse_%';


-- =====================================================================
-- 2. AUTH SERVICE (talentpulse_auth)
-- =====================================================================
USE talentpulse_auth;

-- View tables created by Hibernate
SHOW TABLES;

-- Inspect schema structure
DESCRIBE users;
DESCRIBE user_experiences;
DESCRIBE user_educations;

-- Inspect registered users
SELECT id, full_name, email, role, phone, location, created_at 
FROM users;

-- Inspect relational career tables
SELECT e.id, u.full_name, e.company, e.role, e.start_date, e.end_date 
FROM user_experiences e
JOIN users u ON e.user_id = u.id;

SELECT edu.id, u.full_name, edu.institution, edu.degree, edu.field_of_study, edu.grad_year 
FROM user_educations edu
JOIN users u ON edu.user_id = u.id;


-- =====================================================================
-- 3. JOB SERVICE (talentpulse_jobs)
-- =====================================================================
USE talentpulse_jobs;

-- View tables created by Hibernate
SHOW TABLES;

-- Inspect job requisitions table
DESCRIBE jobs;
DESCRIBE job_skills;
DESCRIBE job_qualifications;
DESCRIBE job_responsibilities;
DESCRIBE job_benefits;

-- Query all active jobs with recruiter details
SELECT id, title, company_name, work_mode, employment_type, location, status, recruiter_email, posted_date 
FROM jobs;

-- Query jobs with their required skills
SELECT j.id, j.title, j.company_name, js.skill
FROM jobs j
LEFT JOIN job_skills js ON j.id = js.job_id
ORDER BY j.id;


-- =====================================================================
-- 4. APPLICATION SERVICE (talentpulse_applications)
-- =====================================================================
USE talentpulse_applications;

-- View tables created by Hibernate
SHOW TABLES;

-- Inspect applications table
DESCRIBE applications;

-- Query all candidate applications with status
SELECT id, job_id, candidate_id, candidate_name, candidate_email, status, applied_at 
FROM applications
ORDER BY applied_at DESC;

-- Status breakdown for recruiter ATS dashboard metrics
SELECT status, COUNT(*) AS count 
FROM applications 
GROUP BY status;


-- =====================================================================
-- 5. RESET / CLEANUP COMMANDS (USE ONLY IF YOU WANT A FRESH START)
-- =====================================================================
-- WARNING: These will delete all existing data in the respective service!
-- DROP DATABASE IF EXISTS talentpulse_auth;
-- DROP DATABASE IF EXISTS talentpulse_jobs;
-- DROP DATABASE IF EXISTS talentpulse_applications;
