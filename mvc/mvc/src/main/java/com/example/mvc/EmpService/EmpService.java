package com.example.mvc.EmpService;

import com.example.mvc.EmpRepository.EmpRepo;
import com.example.mvc.Entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmpService {
    @Autowired
    private EmpRepo emprepo;

  public String saveemp(Employee emp) {
      Employee save = emprepo.save(emp);
      if (save != null)
          return "save successfully";

      else
          return "save failed";
  }
  public Employee getEmp(int id){
      Employee employee = emprepo.findById(id).get();
      if(employee != null){
          return  employee;
      }
      return null;
  }
}
