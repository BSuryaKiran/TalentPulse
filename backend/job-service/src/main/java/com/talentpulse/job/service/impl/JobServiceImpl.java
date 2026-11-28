package com.talentpulse.job.service.impl;

import com.talentpulse.job.dto.CreateJobRequest;
import com.talentpulse.job.dto.JobResponse;
import com.talentpulse.job.dto.UpdateJobRequest;
import com.talentpulse.job.entity.EmploymentType;
import com.talentpulse.job.entity.Job;
import com.talentpulse.job.entity.JobStatus;
import com.talentpulse.job.entity.WorkMode;
import com.talentpulse.job.exception.ResourceNotFoundException;
import com.talentpulse.job.exception.UnauthorizedJobAccessException;
import com.talentpulse.job.repository.JobRepository;
import com.talentpulse.job.service.JobService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    @Override
    public JobResponse createJob(CreateJobRequest request, String recruiterEmail, Long recruiterId) {
        com.talentpulse.job.security.UserPrincipal principal = com.talentpulse.job.security.UserPrincipal.getAuthenticatedPrincipal();
        String effectiveEmail = (principal != null)
                ? principal.getEmail()
                : (recruiterEmail != null && !recruiterEmail.trim().isEmpty() ? recruiterEmail.trim().toLowerCase() : request.getRecruiterEmail());

        Long effectiveId = (principal != null && principal.getUserId() != null)
                ? principal.getUserId()
                : (recruiterId != null ? recruiterId : request.getRecruiterId());

        if (effectiveEmail == null || effectiveEmail.trim().isEmpty()) {
            throw new UnauthorizedJobAccessException("Authenticated recruiter identity is required to post a job.");
        }

        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setCompanyName(request.getCompanyName());
        job.setDomainRole(request.getDomainRole());
        job.setDescription(request.getDescription());
        job.setEmploymentType(EmploymentType.fromString(request.getEmploymentType()));
        job.setWorkMode(WorkMode.fromString(request.getWorkMode()));
        job.setLocation(request.getLocation());
        job.setExperience(request.getExperience());
        job.setSalary(request.getSalary());
        job.setApplicationDeadline(request.getApplicationDeadline());
        job.setRequiredSkills(request.getRequiredSkills());
        job.setQualifications(request.getQualifications());
        job.setResponsibilities(request.getResponsibilities());
        job.setBenefits(request.getBenefits());
        job.setAdditionalInformation(request.getAdditionalInformation());
        job.setPostedDate(LocalDateTime.now());
        job.setApplicantCount(0);
        job.setRecruiterId(effectiveId);
        job.setRecruiterEmail(effectiveEmail);

        // Determine Status
        JobStatus targetStatus = request.getStatus() != null ? request.getStatus() : JobStatus.DRAFT;
        if (targetStatus == JobStatus.ACTIVE) {
            validatePublishRequirements(job);
        }
        job.setStatus(targetStatus);

        Job savedJob = jobRepository.save(job);
        return JobResponse.fromEntity(savedJob);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(JobResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getActiveJobs() {
        return getActiveJobs(null);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getActiveJobs(String domain) {
        if (domain != null && !domain.trim().isEmpty()) {
            return jobRepository.findByStatusAndDomainRole(JobStatus.ACTIVE, domain.trim()).stream()
                    .map(JobResponse::fromEntity)
                    .collect(Collectors.toList());
        }
        return jobRepository.findByStatus(JobStatus.ACTIVE).stream()
                .map(JobResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getJobsByDomain(String domain) {
        if (domain == null || domain.trim().isEmpty()) {
            return getActiveJobs();
        }
        return jobRepository.findByDomainRole(domain.trim()).stream()
                .map(JobResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public JobResponse getJobById(Long id) {
        Job job = findJobEntityById(id);
        return JobResponse.fromEntity(job);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getRecruiterJobs(String recruiterEmail, Long recruiterId) {
        com.talentpulse.job.security.UserPrincipal principal = com.talentpulse.job.security.UserPrincipal.getAuthenticatedPrincipal();
        boolean isAdmin = principal != null && "ADMIN".equalsIgnoreCase(principal.getRole());

        String effectiveEmail = (!isAdmin && principal != null) ? principal.getEmail() : recruiterEmail;
        Long effectiveId = (!isAdmin && principal != null && principal.getUserId() != null) ? principal.getUserId() : recruiterId;

        if (effectiveEmail != null && !effectiveEmail.trim().isEmpty()) {
            return jobRepository.findByRecruiterEmail(effectiveEmail.trim().toLowerCase()).stream()
                    .map(JobResponse::fromEntity)
                    .collect(Collectors.toList());
        }
        if (effectiveId != null) {
            return jobRepository.findByRecruiterId(effectiveId).stream()
                    .map(JobResponse::fromEntity)
                    .collect(Collectors.toList());
        }
        if (isAdmin) {
            return getAllJobs();
        }
        return java.util.Collections.emptyList();
    }

    @Override
    public JobResponse updateJob(Long id, UpdateJobRequest request, String recruiterEmail, Long recruiterId) {
        Job job = findJobEntityById(id);
        verifyOwnership(job, recruiterEmail, recruiterId);

        job.setTitle(request.getTitle());
        job.setCompanyName(request.getCompanyName());
        if (request.getDomainRole() != null && !request.getDomainRole().trim().isEmpty()) {
            job.setDomainRole(request.getDomainRole().trim());
        }
        job.setDescription(request.getDescription());
        job.setEmploymentType(EmploymentType.fromString(request.getEmploymentType()));
        job.setWorkMode(WorkMode.fromString(request.getWorkMode()));
        job.setLocation(request.getLocation());
        job.setExperience(request.getExperience());
        job.setSalary(request.getSalary());
        job.setApplicationDeadline(request.getApplicationDeadline());
        job.setRequiredSkills(request.getRequiredSkills());
        job.setQualifications(request.getQualifications());
        job.setResponsibilities(request.getResponsibilities());
        job.setBenefits(request.getBenefits());
        job.setAdditionalInformation(request.getAdditionalInformation());

        if (request.getStatus() != null) {
            if (request.getStatus() == JobStatus.ACTIVE) {
                validatePublishRequirements(job);
            }
            job.setStatus(request.getStatus());
        }

        Job updatedJob = jobRepository.save(job);
        return JobResponse.fromEntity(updatedJob);
    }

    @Override
    public JobResponse publishJob(Long id, String recruiterEmail, Long recruiterId) {
        Job job = findJobEntityById(id);
        verifyOwnership(job, recruiterEmail, recruiterId);
        validatePublishRequirements(job);

        job.setStatus(JobStatus.ACTIVE);
        Job publishedJob = jobRepository.save(job);
        return JobResponse.fromEntity(publishedJob);
    }

    @Override
    public JobResponse closeJob(Long id, String recruiterEmail, Long recruiterId) {
        Job job = findJobEntityById(id);
        verifyOwnership(job, recruiterEmail, recruiterId);

        job.setStatus(JobStatus.CLOSED);
        Job closedJob = jobRepository.save(job);
        return JobResponse.fromEntity(closedJob);
    }

    @Override
    public void deleteJob(Long id, String recruiterEmail, Long recruiterId) {
        Job job = findJobEntityById(id);
        verifyOwnership(job, recruiterEmail, recruiterId);
        jobRepository.delete(job);
    }

    private Job findJobEntityById(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job requisition not found with ID: " + id));
    }

    private void verifyOwnership(Job job, String requesterEmail, Long requesterId) {
        com.talentpulse.job.security.UserPrincipal principal = com.talentpulse.job.security.UserPrincipal.getAuthenticatedPrincipal();
        if (principal != null && "ADMIN".equalsIgnoreCase(principal.getRole())) {
            return; // Admins have platform-wide modification authorization
        }

        String effectiveEmail = (principal != null) ? principal.getEmail() : requesterEmail;
        Long effectiveId = (principal != null && principal.getUserId() != null) ? principal.getUserId() : requesterId;

        if (effectiveEmail == null && effectiveId == null) {
            throw new UnauthorizedJobAccessException("Authentication is required to modify this job requisition.");
        }

        boolean emailMatches = effectiveEmail != null && job.getRecruiterEmail() != null
                && job.getRecruiterEmail().equalsIgnoreCase(effectiveEmail.trim());
        boolean idMatches = effectiveId != null && job.getRecruiterId() != null
                && job.getRecruiterId().equals(effectiveId);

        if (!emailMatches && !idMatches) {
            throw new UnauthorizedJobAccessException("You do not have permission to modify this job requisition.");
        }
    }

    private void validatePublishRequirements(Job job) {
        if (job.getTitle() == null || job.getTitle().trim().isEmpty()) {
            throw new IllegalStateException("Cannot publish job: Title is required.");
        }
        if (job.getCompanyName() == null || job.getCompanyName().trim().isEmpty()) {
            throw new IllegalStateException("Cannot publish job: Company name is required.");
        }
        if (job.getDescription() == null || job.getDescription().trim().isEmpty()) {
            throw new IllegalStateException("Cannot publish job: Description is required.");
        }
        if (job.getApplicationDeadline() != null && job.getApplicationDeadline().isBefore(LocalDate.now())) {
            throw new IllegalStateException("Cannot publish job: Application deadline cannot be in the past.");
        }
    }
}
