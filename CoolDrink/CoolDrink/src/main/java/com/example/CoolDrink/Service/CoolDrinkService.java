package com.example.CoolDrink.Service;

import com.example.CoolDrink.Entity.CoolDrink;
import com.example.CoolDrink.Repository.CoolDrinkRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CoolDrinkService {
    @Autowired
    private CoolDrinkRepo coolDrinkRepo;

    public CoolDrink inserting( CoolDrink coolDrink) {
        CoolDrink save = coolDrinkRepo.save(coolDrink);
        if(save!= null){
            return save;

        }
        else{
            return null;
        }
    }
}
