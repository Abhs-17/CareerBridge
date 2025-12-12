package com.careerbridge.service;

import java.util.List;

import com.careerbridge.model.Company;
import com.careerbridge.model.User;

public interface CompanyService {

    Company createCompanyForUser(User owner, String name, String website, String description);

    Company getCompany(Long id);

    List<Company> getAllCompanies();
}
