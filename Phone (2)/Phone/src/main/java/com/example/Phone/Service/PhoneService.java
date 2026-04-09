package com.example.Phone.Service;

import com.example.Phone.Entity.Phone;
import com.example.Phone.Repository.PhoneRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PhoneService {
    @Autowired
    public PhoneRepo phoneRepo;


public Phone findById(Integer id) {
    return phoneRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Phone not found"));
}

    public String save(Phone phone) {
        Phone save = phoneRepo.save(phone);
        if (save != null) {
            return "save success";
        } else {
            return "save fail";
        }
    }

    public Phone update(Phone phone) {
        return phoneRepo.save(phone);
    }
    public String deleteById(Integer id) {
        phoneRepo.deleteById(id);
        return "Deleted";
    }
}
