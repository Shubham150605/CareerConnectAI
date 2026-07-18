package com.careerconnect.careerconnectai.controller;

import com.careerconnect.careerconnectai.entity.Company;
import com.careerconnect.careerconnectai.service.CompanyService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyService service;

    public CompanyController(CompanyService service) {
        this.service = service;
    }

    @PostMapping
    public Company addCompany(@RequestBody Company company) {
        return service.addCompany(company);
    }

    @GetMapping("/{id}")
    public Company getCompany(@PathVariable String id) {
        return service.getCompanyById(id);
    }

    @GetMapping
    public Collection<Company> getAllCompanies() {
        return service.getAllCompanies();
    }

    @DeleteMapping("/{id}")
    public String deleteCompany(@PathVariable String id) {
        service.deleteCompany(id);
        return "Company deleted successfully.";
    }
}