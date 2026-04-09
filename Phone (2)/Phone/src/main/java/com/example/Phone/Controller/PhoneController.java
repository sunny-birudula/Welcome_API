package com.example.Phone.Controller;

import com.example.Phone.Entity.Phone;
import com.example.Phone.Service.PhoneService;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PhoneController {
    @Autowired
    private PhoneService phoneService;

    @PostMapping("/save")
    public Phone save(@RequestBody Phone phone) {
        String save = phoneService.save(phone);
        return phone;
    }
    @PutMapping("/update{id}")
    public Phone update(Phone phone) {
        return phoneService.update(phone);
    }
    @GetMapping("/phones/{id}")
    public ResponseEntity<Phone> findById(@PathVariable Integer id) {
        Phone byId = phoneService.findById(id);
        return ResponseEntity.ok(byId);
    }
    @DeleteMapping("/deletingData/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Integer id) {
        phoneService.deleteById(id);
        return ResponseEntity.ok("Deleted successfully");
    }


}

