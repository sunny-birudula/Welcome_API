package com.example.Bike.Controller;

import com.example.Bike.Entity.Bike;
import com.example.Bike.Service.BikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class BikeController {
    @Autowired
    private BikeService bikeService;
    @PostMapping("/save")
    public String save(@RequestBody Bike bike){
        String insertion = bikeService.insertion(bike);
        return insertion.toString();
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        String s = bikeService.deletionById(id);
        return s;
    }
    @PutMapping("update/{id}")
    public String update(@PathVariable int id,@RequestBody Bike bike){
        bikeService.updateById(id,bike);
        return bike.toString();
    }
    @GetMapping("fetch/{id}")
    public Bike fetch(@PathVariable int id){
        Bike byId = bikeService.findById(id);
        return byId;
    }
}
