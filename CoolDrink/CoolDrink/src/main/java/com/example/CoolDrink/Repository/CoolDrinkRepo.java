package com.example.CoolDrink.Repository;

import com.example.CoolDrink.Entity.CoolDrink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoolDrinkRepo extends JpaRepository<CoolDrink,Integer> {
}
