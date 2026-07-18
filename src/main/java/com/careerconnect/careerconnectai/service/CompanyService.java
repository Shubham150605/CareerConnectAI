package com.careerconnect.careerconnectai.service;

import com.careerconnect.careerconnectai.entity.Company;
import com.careerconnect.careerconnectai.repository.CompanyRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class CompanyService {

    private final CompanyRepository repository;

    public CompanyService(CompanyRepository repository) {
        this.repository = repository;
    }

    public Company addCompany(Company company) {
        return repository.save(company);
    }

    public Company getCompanyById(String companyId) {
        return repository.findById(companyId);
    }

    public Collection<Company> getAllCompanies() {
        return repository.findAll();
    }

    public void deleteCompany(String companyId) {
        repository.deleteById(companyId);
    }
}