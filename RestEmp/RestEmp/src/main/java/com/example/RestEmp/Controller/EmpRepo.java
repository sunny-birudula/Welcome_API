package com.example.RestEmp.Controller;

import com.example.RestEmp.Entity.Emp;
import com.example.RestEmp.Service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpRepo {
    @Autowired
    private EmpService empService;

    @PostMapping("/savee")
    public String save(Emp emp){
 empService.SaveEmp(emp);
return "success";    }
}



