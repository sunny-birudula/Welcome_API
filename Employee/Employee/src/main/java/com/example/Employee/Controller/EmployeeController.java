package com.example.Employee.Controller;

import com.example.Employee.Entity.Employee;
import com.example.Employee.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/insertion")
    public Employee insert(@RequestBody Employee employee){
        Employee insertion = employeeService.insertion(employee);
        return insertion;
    }

    @PutMapping("/Updation/{id}")
    public ResponseEntity<Employee> update(@PathVariable Integer id, @RequestBody Employee employee){
        Employee employee1 = employeeService.updateEmployee(id, employee);
        if(employee1 != null){
            return new ResponseEntity<>(employee1,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(employee1,HttpStatus.NOT_FOUND);
        }

    }
    @PatchMapping("/partialUpdate/{id}")
    public ResponseEntity<Employee> partialUpdate(@PathVariable Integer id, @RequestBody Employee employee){
        Employee employee1 = employeeService.paritialUpdate(employee);
        if(employee1 != null){
            return new ResponseEntity<>(employee1,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(employee1,HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/delete_operation/{id}")
    public ResponseEntity<Employee> delete(@PathVariable Integer id){
        Employee employee = employeeService.deletingEmplloyeeById(id);
        if(employee != null){
        return new ResponseEntity<>(HttpStatus.OK);
    }
        else{
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);}
    }
    @GetMapping("accessing/{id}")
    public ResponseEntity<Employee> accessingEmployeeById(@PathVariable Integer id){
        Employee employee = employeeService.accessingEmployeesById(id);
        if(employee != null){
            return new ResponseEntity<>(employee,HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}

