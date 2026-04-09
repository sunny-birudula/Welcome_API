package com.example.RestApi3.Repository;

import com.example.RestApi3.Entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepo extends JpaRepository<Laptop,Integer> {

}
