package com.example.RestEmp.Service;

import com.example.RestEmp.Entity.Emp;
import com.example.RestEmp.Repository.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpService {
    @Autowired
    private EmpRepo empRepo;

    public String SaveEmp(Emp emp) {
        empRepo.save(emp);
        return emp.toString();
    }
    public String findEmpById(int id) {
        empRepo.findById(id);
        if (empRepo.findById(id).isPresent()) {
            return empRepo.findById(id).get().toString();
        } else {
            return "emp not found";
        }
    }
    public String deleteById(int id) {
        empRepo.deleteById(id);

        if (empRepo.findById(id).isPresent()) {
            return "emp deleted";
        }
        return "emp not found to Delete";
    }

}
