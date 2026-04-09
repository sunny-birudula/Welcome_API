package com.example.MvcApplication.service;


import com.example.MvcApplication.entity.EmployEntity;
import com.example.MvcApplication.repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo repo;

    public String saveEmp(EmployEntity emp){
        EmployEntity employ = repo.save(emp);
        if(employ != null){
            return "saving succes";
        }
        return "not saved";
    }

    public EmployEntity getEmp(int id){
        Optional<EmployEntity> employ = repo.findById(id);
        if(employ.isPresent()){
            return employ.get();
        }
        return null;
    }

    public List<EmployEntity> getallEmp(List<Integer> id){
        List allById = repo.findAllById(id);
        if(allById != null){
            return allById;
        }
        return null;
    }


    public List<EmployEntity> saveallEmp(List<EmployEntity> employEntities){
        List saveAll = repo.saveAll(employEntities);
        if(saveAll != null){
            return saveAll;
        }
        return null;
    }



    public EmployEntity updateEmp(int id, EmployEntity newData){
        return repo.findById(id)
                .map(existingEmp -> {
                    existingEmp.setFirstName(newData.getFirstName());
                    existingEmp.setLastName(newData.getLastName());
                    existingEmp.setEmail(newData.getEmail());
                    existingEmp.setPhone(newData.getPhone());
                    existingEmp.setGender(newData.getGender());
                    existingEmp.setDepartment(newData.getDepartment());
                    existingEmp.setDesignation(newData.getDesignation());
                    existingEmp.setSalary(newData.getSalary());
                    existingEmp.setAddress(newData.getAddress());
                    existingEmp.setDateOfJoining(newData.getDateOfJoining());
                    existingEmp.setDateOfBirth(newData.getDateOfBirth());

                    return repo.save(existingEmp);
                }).orElse(null);
    }

    public boolean deleteEmp(int id) {
        repo.deleteById(id);
        Optional<EmployEntity> employ = repo.findById(id);
        if (employ.isPresent()) {
            return true;
        }
        return false;
    }

}