package com.example.MvcApplication.Controller;



import com.example.MvcApplication.entity.EmployEntity;
import com.example.MvcApplication.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class empRestController {
    @Autowired
    private EmployeeService service;

    @PostMapping("/save")
    public String saveEmp(@RequestBody EmployEntity emp){
        String response = service.saveEmp(emp);
        return response;
    }

    @GetMapping("/getemp/{id}")
    public ResponseEntity<EmployEntity> getEmployee(@PathVariable int id){
        EmployEntity emp = service.getEmp(id);
        return new ResponseEntity<EmployEntity>(emp, HttpStatus.OK);
    }

    @GetMapping("/getallemp")
    public ResponseEntity<List<EmployEntity>> getallEmployee(@RequestParam List id){
        List<EmployEntity> emp = service.getallEmp(id);
        return new ResponseEntity<List<EmployEntity>>(emp, HttpStatus.OK);
    }

    @PostMapping("/saveallemp")
    public ResponseEntity<List<EmployEntity>> saveallEmployee(@RequestBody List<EmployEntity> id){
        List<EmployEntity> emp = service.saveallEmp(id);
        return new ResponseEntity<List<EmployEntity>>(emp, HttpStatus.OK);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<EmployEntity> updateEmployee(
            @PathVariable Integer id,
            @RequestBody EmployEntity employee) {

        EmployEntity updated = service.updateEmp(id, employee);

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/deleteemp/{id}")
    public String deketeEmployee(@PathVariable int id){
        boolean b = service.deleteEmp(id);
        if (b){
            return "delete success";
        }
        return "delete  failed";
    }

}
