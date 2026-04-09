package com.example.phone12.Service;

import com.example.phone12.Entity.Phonee;
import com.example.phone12.Repository.PhoneRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@Service
public class PhoneService {
@Autowired
private PhoneRepo phoneRepo;

public String  save(Phonee phonee){
    Phonee p=phoneRepo.save(phonee);
    if(p!=null){
        return "savedSuccessfully";
    }
    else{
        return "savedFail";
    }

}
public Phonee updating(Integer pid,Phonee phoneedtls){
    Optional<Phonee> optionalPhonee=phoneRepo.findById(pid);
    if(optionalPhonee.isPresent()){
        Phonee phonee =optionalPhonee.get();
        phonee.setPname(phoneedtls.getPname());
        phonee.setPmodel(phoneedtls.getPmodel());
        phonee.setPrice(phoneedtls.getPrice());
        return phoneRepo.save(phonee);
    }
    else{
        return null;
    }
}
public Phonee getById(Integer pid){
    Optional<Phonee> optionalPhonee=phoneRepo.findById(pid);
    if(optionalPhonee.isPresent()){
        return optionalPhonee.get();
    }
    else{
        return null;
    }
}
public String delete(@PathVariable Integer pid){
    phoneRepo.deleteById(pid);
    if(phoneRepo.findById(pid).isPresent()){
        return "deleteSuccessfully";
    }
    else{
        return "deleteFail";
    }
}
}
