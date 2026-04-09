package com.example.Employee.Service;

import com.example.Employee.Entity.Employee;
import com.example.Employee.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;

    //insert
    public Employee insertion(Employee employee){
        Employee save = employeeRepo.save(employee);
        return save;
    }

    //full update
    public Employee updateEmployee(Integer id, Employee employee) {
        Employee byId = employeeRepo.findById(id).get();
        if (byId != null) {
            byId.setEmpName(employee.getEmpName());
           byId.setEmpMail(employee.getEmpMail());
            byId.setEmpPhone(employee.getEmpPhone());
            byId.setEJob(employee.getEJob());
            byId.setSalary(employee.getSalary());
            byId.setDeptno(employee.getDeptno());
            employeeRepo.save(byId);

           return byId;
        }
        else{
           return null;
        }
    }
    //partial Update
    public Employee paritialUpdate(Employee employee){
        Employee employee1 = employeeRepo.findById(employee.getEmpId()).get();
        if (employee1 != null) {
        employee1.setEmpName(employee.getEmpName());
        employee1.setEmpMail(employee.getEmpMail());
        employee1.setDeptno(employee.getDeptno());
        employeeRepo.save(employee1);
        return employee1;
    }
        else{
        return null;
        }
    }
    //Delete
    public Employee deletingEmplloyeeById(Integer id){
        Employee employee = employeeRepo.findById(id).get();
        if (employee != null) {
            employeeRepo.delete(employee);
            return employee;
        }
        return employee;
    }

    //access
    public Employee accessingEmployeesById(Integer id){
        Employee employee = employeeRepo.findById(id).get();
        if (employee != null) {
            return employee;
        }
        return null;
    }
}
