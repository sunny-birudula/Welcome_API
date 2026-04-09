package com.example.RestAPIPractice.Service;

import com.example.RestAPIPractice.Entity.Hostel;
import com.example.RestAPIPractice.Repository.HostelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

@Service
public class HostelService {
@Autowired
    private HostelRepo hostelRepo;
public String sSave(Hostel  hostel){
    Hostel save = hostelRepo.save(hostel);
    if(save != null){return "Successfully saved";}
    else return "Unable to save";
}
public Optional<Hostel> getById(Integer id){
    Hostel one = hostelRepo.getOne(id);
    return Optional.ofNullable(one);
}
public Optional<Hostel> deleteById(Integer id){
    hostelRepo.deleteById(id);
    return Optional.ofNullable(hostelRepo.getOne(id));
}
}
