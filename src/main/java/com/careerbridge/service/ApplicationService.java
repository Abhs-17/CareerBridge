package com.careerbridge.service;

import java.util.List;

import com.careerbridge.dto.application.ApplicationRequest;
import com.careerbridge.model.JobApplication;
import com.careerbridge.model.User;
import com.careerbridge.model.enums.ApplicationStatus;

public interface ApplicationService {

    JobApplication applyToJob(ApplicationRequest request, User candidate);

    List<JobApplication> getApplicationsForUser(User user);

    List<JobApplication> getApplicationsForJob(Long jobId);

    JobApplication updateApplicationStatus(Long applicationId, ApplicationStatus status, User actor);
}
