package com.careerbridge.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerbridge.model.Job;
import com.careerbridge.model.User;
import com.careerbridge.model.enums.JobStatus;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByStatus(JobStatus status);

    List<Job> findByPostedBy(User user);
}
