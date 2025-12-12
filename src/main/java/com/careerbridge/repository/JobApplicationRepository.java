package com.careerbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerbridge.model.JobApplication;
import com.careerbridge.model.User;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByCandidate(User candidate);

    List<JobApplication> findByJobId(Long jobId);
}
