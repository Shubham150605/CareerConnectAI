package com.careerconnect.careerconnectai.repository;

import com.careerconnect.careerconnectai.entity.Company;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class CompanyRepository {

    private final Map<String, Company> companies = new HashMap<>();

    public Company save(Company company) {
        companies.put(company.getCompanyId(), company);
        return company;
    }

    public Company findById(String companyId) {
        return companies.get(companyId);
    }

    public Collection<Company> findAll() {
        return companies.values();
    }

    public void deleteById(String companyId) {
        companies.remove(companyId);
    }
}
