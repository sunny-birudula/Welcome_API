package com.example.mvc.EmpController;

import com.example.mvc.EmpService.EmpService;
import com.example.mvc.Entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmpController {
    @Autowired
    private EmpService empService;
    @PostMapping("/save")
    public String saveEmp(@RequestBody Employee employee){
        String s = empService.saveemp(employee);
        return s;
    }
    @GetMapping("/getbyid/{id}")
    public ResponseEntity<Employee> getEmpById(@PathVariable int id){
        Employee emp = empService.getEmp(id);
        return new ResponseEntity<Employee>(emp, HttpStatus.OK);

    }
}
