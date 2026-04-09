package com.example.RestAPIPractice.Repository;

import com.example.RestAPIPractice.Entity.Hostel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HostelRepo extends JpaRepository<Hostel, Integer> {

}
