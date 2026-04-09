package com.example.RestApi.Service;

import com.example.RestApi.Entity.Student;
import com.example.RestApi.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
private StudentRepo studentRepo;
    @Override
    public Student findById(Integer id) {
        Student student = studentRepo.findById(id).get();
        if(student !=null)
            return student;
        return null;
    }

    @Override
    public Student findByName(String name) {
        return null;
    }


    @Override
    public String save(Student student) {
        Student save = studentRepo.save(student);
        if(save != null){
            return save.toString();
        }
        return "not saved";
    }

    @Override
    public Student upsert(Student student) {
        return null;
    }

    @Override
    public Student deleteById(Integer id) {
        return null;
    }
}
