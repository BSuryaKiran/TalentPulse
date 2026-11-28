package com.talentpulse.application.repository;

import com.talentpulse.application.entity.Application;
import com.talentpulse.application.entity.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    boolean existsByJobIdAndCandidateId(Long jobId, Long candidateId);

    boolean existsByJobIdAndCandidateEmail(Long jobId, String candidateEmail);

    Optional<Application> findByJobIdAndCandidateId(Long jobId, Long candidateId);

    List<Application> findByCandidateId(Long candidateId);

    List<Application> findByCandidateIdAndStatus(Long candidateId, ApplicationStatus status);

    List<Application> findByCandidateEmail(String candidateEmail);

    List<Application> findByCandidateEmailAndStatus(String candidateEmail, ApplicationStatus status);

    List<Application> findByRecruiterId(Long recruiterId);

    List<Application> findByRecruiterIdAndStatus(Long recruiterId, ApplicationStatus status);

    List<Application> findByRecruiterEmail(String recruiterEmail);

    List<Application> findByRecruiterEmailAndStatus(String recruiterEmail, ApplicationStatus status);

    @Query("SELECT a FROM Application a WHERE " +
           "((:recruiterId IS NOT NULL AND a.recruiterId = :recruiterId) OR " +
           "(:recruiterEmail IS NOT NULL AND LOWER(a.recruiterEmail) = LOWER(:recruiterEmail))) " +
           "AND (:status IS NULL OR a.status = :status)")
    List<Application> findByRecruiterIdOrRecruiterEmail(
            @Param("recruiterId") Long recruiterId,
            @Param("recruiterEmail") String recruiterEmail,
            @Param("status") ApplicationStatus status
    );

    List<Application> findByJobId(Long jobId);

    List<Application> findByJobIdAndStatus(Long jobId, ApplicationStatus status);

    @Query("SELECT a FROM Application a WHERE " +
           "(:candidateId IS NULL OR a.candidateId = :candidateId) AND " +
           "(:recruiterId IS NULL OR a.recruiterId = :recruiterId) AND " +
           "(:jobId IS NULL OR a.jobId = :jobId) AND " +
           "(:status IS NULL OR a.status = :status)")
    Page<Application> searchApplications(
            @Param("candidateId") Long candidateId,
            @Param("recruiterId") Long recruiterId,
            @Param("jobId") Long jobId,
            @Param("status") ApplicationStatus status,
            Pageable pageable
    );
}
