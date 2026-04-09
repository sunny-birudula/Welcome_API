package com.example.phone12.Repository;

import com.example.phone12.Entity.Phonee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PhoneRepo extends JpaRepository<Phonee, Integer> {
}
