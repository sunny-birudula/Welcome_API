package com.example.MvcApplication.repository;

import com.example.MvcApplication.entity.EmployEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<EmployEntity, Integer>{
}
