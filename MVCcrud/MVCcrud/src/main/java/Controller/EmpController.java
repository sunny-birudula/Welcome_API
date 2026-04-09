package Controller;

import Entity.Employee;
import Service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpController {
    @Autowired
    private EmpService empService;
    @PostMapping("/save")
    public Employee savee(@RequestBody Employee employee) {
        String s = empService.saveEmp(employee);
        return employee;
    }
}
