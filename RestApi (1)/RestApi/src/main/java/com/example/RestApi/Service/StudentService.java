package com.example.RestApi.Service;

import com.example.RestApi.Entity.Student;

public interface StudentService {
    public Student findById(Integer id);
    public Student findByName(String name);
    public String save(Student student);
    public Student upsert(Student student);
    public Student deleteById(Integer id);
}
