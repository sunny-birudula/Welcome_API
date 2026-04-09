package Service;

import Entity.Employee;
import Repo.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class EmpService {
    @Autowired
    private EmpRepo empRepo;

    public String saveEmp(Employee emp) {
        Employee save = empRepo.save(emp);
        if (emp != null) {
            return "saveSuccess";
        }
        return "notSaved";
    }

//    public Employee getEmp(int id){
//        Optional<Employee> employ = EmpRepo.findById(id);
//        if(employ.isPresent()){
//            return employ.get();
//        }
//       return null;
//    }
}
