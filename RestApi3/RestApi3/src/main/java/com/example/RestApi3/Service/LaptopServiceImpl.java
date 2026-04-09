package com.example.RestApi3.Service;

import com.example.RestApi3.Entity.Laptop;
import com.example.RestApi3.Repository.LaptopRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class LaptopServiceImpl implements LaptopService{
    @Autowired
    private LaptopRepo laptopRepo;

    @Override
    public Laptop FindById(Integer id) {
        Optional<Laptop> byId = laptopRepo.findById(id);
        if(byId.isPresent()){
            return byId.get();
        }
        return null;
    }

    @Override
    public String save(Laptop laptop) {
        Laptop save = laptopRepo.save(laptop);
        if(save!= null)
            return"success";
        return "not success";
    }

    @Override
    public Laptop deleteById(Integer id) {
        laptopRepo.deleteById(id);
        return null;
    }
}
