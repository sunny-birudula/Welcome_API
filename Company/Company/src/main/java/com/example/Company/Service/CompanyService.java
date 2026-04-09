package com.example.Company.Service;

import com.example.Company.Entity.Company;
import com.example.Company.Repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CompanyService {
   @Autowired
   private CompanyRepo companyRepo;


        //insert
        public String addCompany(Company company){
            Company save = companyRepo.save(company);
            if(save != null){
                return "successfully added";
            }
            return "failed to add";
        }

     //update
    public String UpdateCompany(Integer id,Company company){
        Company company1 = companyRepo.findById(id).get();
        if(company1 != null) {

            company1.setCname(company.getCname());
            company1.setCaddress(company.getCaddress());
            company1.setCempCount(company.getCempCount());
            company1.setStartedYear(company.getStartedYear());

            companyRepo.save(company1);
            return "successfully updated";
        }
        else{
            return "failed to updated";
        }
    }
    //delete
    public String deleteCompany(Integer id){
        Company company = companyRepo.findById(id).get();
        if(company != null) {
            companyRepo.delete(company);
            return "successfully deleted";
        }
        return "failed to deleted";
    }

    //access
    public Company findById(Integer id){
        Company company = companyRepo.findById(id).get();
        return company;
    }


    }

