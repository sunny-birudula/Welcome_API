package com.example.RestApi3.Controller;

import com.example.RestApi3.Entity.Laptop;
import com.example.RestApi3.Service.LaptopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LaptopController {
@Autowired
LaptopService laptopService;
@PostMapping("inserting")
    public Laptop insertLaptop(@RequestBody Laptop laptop){
    laptopService.save(laptop);
    return laptop;

}
@GetMapping("/getting/{id}")
    public ResponseEntity<Laptop> getLaptop(@PathVariable Integer id){
    Laptop laptop = laptopService.FindById(id);
    if(laptop != null){
        return new ResponseEntity<>(laptop, HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
@DeleteMapping("/deleting/{id}")
    public ResponseEntity<Laptop> deleteLaptop(@PathVariable Integer id){
    Laptop laptop = laptopService.deleteById(id);
    if(laptop != null)
        return new ResponseEntity<>(laptop,HttpStatus.OK);
    return new ResponseEntity<>(laptop,HttpStatus.NOT_FOUND);
}
}

