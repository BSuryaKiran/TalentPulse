package com.talentpulse.job.config;

import com.talentpulse.job.entity.*;
import com.talentpulse.job.repository.JobRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Configuration
public class JobDataInitializer {

    @Bean
    public CommandLineRunner initDemoJobs(JobRepository jobRepository) {
        return args -> {
            List<Job> existing = jobRepository.findAll();
            boolean updated = false;
            for (Job j : existing) {
                if (j.getDomainRole() == null || j.getDomainRole().trim().isEmpty()) {
                    j.setDomainRole(mapTitleToDomain(j.getTitle()));
                    updated = true;
                }
            }
            if (updated) {
                jobRepository.saveAll(existing);
            }

            boolean hasDemoRecruiterJobs = existing.stream()
                .anyMatch(j -> "recruiter@talentpulse.com".equalsIgnoreCase(j.getRecruiterEmail()));

            if (hasDemoRecruiterJobs) {
                return;
            }

            // Seed initial jobs across 10 domains for demo credentials into MySQL
            List<Job> demoJobs = Arrays.asList(
                createDemoJob(
                    "Senior React Developer",
                    "CloudPulse Technologies",
                    JobDomains.UI_UX_DESIGN,
                    "Lead our enterprise UI engineering team building scalable React dashboard systems.",
                    EmploymentType.FULL_TIME,
                    WorkMode.REMOTE,
                    "San Francisco, CA",
                    "3–5 Years",
                    "$110,000 - $140,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("React", "TypeScript", "Tailwind CSS", "Redux Toolkit", "Next.js"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Java Backend Microservices Engineer",
                    "Apex Systems Enterprise",
                    JobDomains.SOFTWARE_ENGINEERING,
                    "Build high-throughput Spring Boot microservices, Eureka discovery, and event pipelines.",
                    EmploymentType.FULL_TIME,
                    WorkMode.HYBRID,
                    "New York, NY",
                    "3–5 Years",
                    "$120,000 - $150,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("Java", "Spring Boot", "Microservices", "MySQL", "Docker", "REST API"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Machine Learning / AI Engineer",
                    "NeuralSphere AI Labs",
                    JobDomains.DATA_SCIENCE_AI,
                    "Train, evaluate, and deploy LLM fine-tuning pipelines and generative AI solutions.",
                    EmploymentType.FULL_TIME,
                    WorkMode.REMOTE,
                    "Boston, MA",
                    "2–4 Years",
                    "$135,000 - $170,000",
                    LocalDate.now().plusMonths(3),
                    Arrays.asList("Python", "PyTorch", "HuggingFace", "FastAPI", "NLP", "LangChain"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Cloud Platform & DevOps Specialist",
                    "Stratum Cloud Systems",
                    JobDomains.CLOUD_DEVOPS,
                    "Automate infrastructure provisioning with Terraform, Kubernetes clusters, and AWS.",
                    EmploymentType.FULL_TIME,
                    WorkMode.REMOTE,
                    "Seattle, WA",
                    "3–6 Years",
                    "$125,000 - $160,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("AWS", "Kubernetes", "Docker", "Terraform", "CI/CD", "Linux"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Cybersecurity Analyst & Threat Hunter",
                    "CyberGuard Defense",
                    JobDomains.CYBERSECURITY,
                    "Monitor security events, conduct vulnerability assessments, and safeguard cloud networks.",
                    EmploymentType.FULL_TIME,
                    WorkMode.HYBRID,
                    "Washington, DC",
                    "2–5 Years",
                    "$115,000 - $145,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("SIEM", "Network Security", "Penetration Testing", "OAuth2", "SOC"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Technical Product Manager",
                    "Vanguard Digital",
                    JobDomains.PRODUCT_MANAGEMENT,
                    "Define product roadmaps, drive agile sprint rituals, and translate customer needs into specs.",
                    EmploymentType.FULL_TIME,
                    WorkMode.HYBRID,
                    "Austin, TX",
                    "4–7 Years",
                    "$130,000 - $165,000",
                    LocalDate.now().plusMonths(1),
                    Arrays.asList("Agile", "Scrum", "Product Roadmap", "Jira", "User Research", "Data Analytics"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "QA Automation Engineer",
                    "QualityFirst Technologies",
                    JobDomains.QUALITY_ASSURANCE,
                    "Build automated end-to-end testing suites using Selenium, Cypress, and JUnit.",
                    EmploymentType.FULL_TIME,
                    WorkMode.REMOTE,
                    "Chicago, IL",
                    "2–4 Years",
                    "$95,000 - $125,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("Selenium", "Cypress", "Java", "TestNG", "Postman", "CI/CD"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Full Stack Engineer (React + Spring Boot)",
                    "NexGen Software Solutions",
                    JobDomains.FULL_STACK_DEVELOPMENT,
                    "Work across front-end React components and backend Spring Boot microservices.",
                    EmploymentType.FULL_TIME,
                    WorkMode.REMOTE,
                    "Austin, TX",
                    "1–3 Years",
                    "$90,000 - $120,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("React", "Java", "Spring Boot", "MySQL", "JavaScript", "REST APIs"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Senior Mobile Engineer (iOS & Android)",
                    "AppVibe Studio",
                    JobDomains.MOBILE_APP_DEVELOPMENT,
                    "Architect cross-platform and native mobile apps using Flutter and React Native.",
                    EmploymentType.FULL_TIME,
                    WorkMode.HYBRID,
                    "San Jose, CA",
                    "3–5 Years",
                    "$115,000 - $145,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("React Native", "Flutter", "iOS", "Android", "TypeScript", "REST APIs"),
                    "recruiter@talentpulse.com",
                    2L
                ),
                createDemoJob(
                    "Systems & Linux Infrastructure Administrator",
                    "CoreTech Global",
                    JobDomains.IT_INFRASTRUCTURE,
                    "Maintain enterprise Linux servers, DNS, active directories, and backup solutions.",
                    EmploymentType.FULL_TIME,
                    WorkMode.ON_SITE,
                    "Dallas, TX",
                    "2–5 Years",
                    "$85,000 - $110,000",
                    LocalDate.now().plusMonths(2),
                    Arrays.asList("Linux", "Bash", "System Administration", "Networking", "Storage"),
                    "recruiter@talentpulse.com",
                    2L
                )
            );

            jobRepository.saveAll(demoJobs);
        };
    }

    private Job createDemoJob(
            String title, String companyName, String domainRole, String description,
            EmploymentType employmentType, WorkMode workMode, String location,
            String experience, String salary, LocalDate deadline, List<String> skills,
            String recruiterEmail, Long recruiterId) {
        Job job = new Job();
        job.setTitle(title);
        job.setCompanyName(companyName);
        job.setDomainRole(domainRole);
        job.setDescription(description);
        job.setEmploymentType(employmentType);
        job.setWorkMode(workMode);
        job.setLocation(location);
        job.setExperience(experience);
        job.setSalary(salary);
        job.setApplicationDeadline(deadline);
        job.setRequiredSkills(skills);
        job.setStatus(JobStatus.ACTIVE);
        job.setRecruiterEmail(recruiterEmail);
        job.setRecruiterId(recruiterId);
        job.setApplicantCount(0);
        job.setPostedDate(LocalDateTime.now().minusDays(3));
        return job;
    }

    private String mapTitleToDomain(String title) {
        if (title == null) return JobDomains.SOFTWARE_ENGINEERING;
        String lower = title.toLowerCase();
        if (lower.contains("react") || lower.contains("ui") || lower.contains("frontend") || lower.contains("design")) return JobDomains.UI_UX_DESIGN;
        if (lower.contains("ai") || lower.contains("machine learning") || lower.contains("data")) return JobDomains.DATA_SCIENCE_AI;
        if (lower.contains("devops") || lower.contains("cloud") || lower.contains("platform")) return JobDomains.CLOUD_DEVOPS;
        if (lower.contains("security") || lower.contains("cyber")) return JobDomains.CYBERSECURITY;
        if (lower.contains("product")) return JobDomains.PRODUCT_MANAGEMENT;
        if (lower.contains("qa") || lower.contains("test")) return JobDomains.QUALITY_ASSURANCE;
        if (lower.contains("full stack") || lower.contains("fullstack")) return JobDomains.FULL_STACK_DEVELOPMENT;
        if (lower.contains("mobile") || lower.contains("android") || lower.contains("ios")) return JobDomains.MOBILE_APP_DEVELOPMENT;
        if (lower.contains("infra") || lower.contains("system") || lower.contains("linux")) return JobDomains.IT_INFRASTRUCTURE;
        return JobDomains.SOFTWARE_ENGINEERING;
    }
}
