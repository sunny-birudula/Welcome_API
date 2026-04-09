package com.example.RestApi.Controller;

import com.example.RestApi.Entity.Student;
import com.example.RestApi.Service.StudentService;
import com.example.RestApi.Service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    private StudentServiceImpl studentServiceImpl;

    @PostMapping("/savingstudentobj")
    public String save(@RequestBody Student student){
    String save = studentServiceImpl.save(student);
    return save;
}
@GetMapping("GettingStudent/{id}")
    public ResponseEntity<Student> findById(@PathVariable Integer id){
    Student byId = studentServiceImpl.findById(id);
    return new ResponseEntity<>(byId,HttpStatus.OK);
}
@DeleteMapping("/deleleting/{id}")
    public ResponseEntity<String> delete(@PathVariable Integer id){
    Student student = studentServiceImpl.deleteById(id);
    if(student == null)
        return new ResponseEntity<>("delete failed",HttpStatus.NOT_FOUND);
    else
         return new ResponseEntity<>("delete successfully", HttpStatus.CREATED);
}
}
