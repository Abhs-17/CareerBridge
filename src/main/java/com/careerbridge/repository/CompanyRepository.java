package com.careerbridge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.careerbridge.model.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
