package com.example.Company.Controller;

import com.example.Company.Entity.Company;
import com.example.Company.Service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CompanyController {
    @Autowired
    private CompanyService companyService;
    @PostMapping("/insert")
    public String addingCompany(@RequestBody Company company){
        return companyService.addCompany(company);
    }

    @PutMapping("updating/{id}")
    public String UpdateCompany(@PathVariable Integer id, @RequestBody Company company){
        String s = companyService.UpdateCompany(id, company);
        return s;
    }
    @DeleteMapping("/Daleting/{id}")
    public String DeleteCompany(@PathVariable Integer id){
        String s = companyService.deleteCompany(id);
        return s;
    }
    @GetMapping("/accessing/{id}")
    public Company getCompany(@PathVariable Integer id){
        Company byId = companyService.findById(id);
        return byId;
    }
}
