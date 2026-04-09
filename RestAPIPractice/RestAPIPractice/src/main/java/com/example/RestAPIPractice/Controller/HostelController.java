package com.example.RestAPIPractice.Controller;

import com.example.RestAPIPractice.Entity.Hostel;
import com.example.RestAPIPractice.Service.HostelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class HostelController {
@Autowired
    private HostelService hostelService;
@PostMapping("/save")
    public String saving(@RequestBody Hostel hostel){
    String s = hostelService.sSave(hostel);
    if(s==null){
        return "Hostel Save Failed";
    }
    return s;
}
@GetMapping("Getting/{id}")
    public ResponseEntity<Hostel> getById(@PathVariable Integer id) {
    Optional<Hostel> byId = hostelService.getById(id);
    if (byId.isPresent()) {
        return new ResponseEntity<>(byId.get(), HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);

}
@DeleteMapping("/deleting/{id}")
    public ResponseEntity<Hostel> deleteById(@PathVariable Integer id){
    Optional<Hostel> hostel = hostelService.deleteById(id);
    if(hostel.isPresent()) {
        return new ResponseEntity<>(hostel.get(), HttpStatus.OK);
    }
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}


}
