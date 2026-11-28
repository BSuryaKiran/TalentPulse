package com.talentpulse.job.repository;

import com.talentpulse.job.entity.EmploymentType;
import com.talentpulse.job.entity.Job;
import com.talentpulse.job.entity.JobStatus;
import com.talentpulse.job.entity.WorkMode;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {

    List<Job> findByStatus(JobStatus status);

    List<Job> findByRecruiterEmail(String recruiterEmail);

    List<Job> findByRecruiterId(Long recruiterId);

    List<Job> findByRecruiterEmailAndStatus(String recruiterEmail, JobStatus status);

    List<Job> findByDomainRole(String domainRole);

    List<Job> findByStatusAndDomainRole(JobStatus status, String domainRole);

    @Query("SELECT j FROM Job j WHERE j.status = :status AND " +
           "(:domainRole IS NULL OR :domainRole = '' OR LOWER(j.domainRole) = LOWER(:domainRole)) AND " +
           "(:keyword IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(j.companyName) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
           "(:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%'))) AND " +
           "(:workMode IS NULL OR j.workMode = :workMode) AND " +
           "(:employmentType IS NULL OR j.employmentType = :employmentType)")
    Page<Job> searchJobs(
            @Param("status") JobStatus status,
            @Param("domainRole") String domainRole,
            @Param("keyword") String keyword,
            @Param("location") String location,
            @Param("workMode") WorkMode workMode,
            @Param("employmentType") EmploymentType employmentType,
            Pageable pageable
    );

    @Query("SELECT j FROM Job j WHERE (:recruiterEmail IS NULL OR j.recruiterEmail = :recruiterEmail) AND (:recruiterId IS NULL OR j.recruiterId = :recruiterId)")
    Page<Job> findJobsByRecruiter(
            @Param("recruiterEmail") String recruiterEmail,
            @Param("recruiterId") Long recruiterId,
            Pageable pageable
    );
}
