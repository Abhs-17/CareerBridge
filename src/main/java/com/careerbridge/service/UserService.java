package com.careerbridge.service;

import com.careerbridge.dto.auth.RegisterRequest;
import java.util.List;

import com.careerbridge.model.Role.RoleName;
import com.careerbridge.model.User;

public interface UserService {

    User registerUser(RegisterRequest request);

    List<User> getRecentUsers(int limit);

    long countByRole(RoleName roleName);

    void toggleUserEnabled(Long userId);
}
