package com.example.phone12.Controller;

import com.example.phone12.Entity.Phonee;
import com.example.phone12.Service.PhoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class PhoneController {
@Autowired
private PhoneService phoneService;
@PostMapping("/inserting")
    public Phonee save(@RequestBody Phonee phonee){
    phoneService.save(phonee);
    if(phonee!=null) {
        return phonee;
    }

    return phonee;
}

@PutMapping("/update/{pid}")
    public Phonee update(@RequestBody Phonee phonee,@PathVariable Integer pid){
    Phonee updatedPhone=phoneService.updating(pid,phonee);
    if(updatedPhone!=null) {
        return updatedPhone;
    }
    else{
        return null;
    }
}
@GetMapping("/Gettingphone/{pid}")
    public Phonee GetById(@RequestParam Integer pid){
    phoneService.getById(pid);
    return phoneService.getById(pid);
}
@DeleteMapping("/deleting/{pid}")
    public Phonee deleteById(@RequestParam Integer pid){
    phoneService.delete(pid);
    return phoneService.getById(pid);

}

}
