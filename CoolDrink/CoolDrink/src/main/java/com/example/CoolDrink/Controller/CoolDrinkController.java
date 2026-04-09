package com.example.CoolDrink.Controller;

import com.example.CoolDrink.Entity.CoolDrink;
import com.example.CoolDrink.Service.CoolDrinkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CoolDrinkController {
    @Autowired
    private CoolDrinkService coolDrinkService;
    @PostMapping("/creatingSource")
    public CoolDrink create(@RequestBody CoolDrink coolDrink){
        CoolDrink inserting = coolDrinkService.inserting(coolDrink);
        return inserting;
    }

}
