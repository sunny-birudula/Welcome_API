package com.example.Bike.Service;

import com.example.Bike.Entity.Bike;
import com.example.Bike.Repository.BikeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BikeService {
    @Autowired
    private BikeRepository bikeRepository;

    public String insertion(Bike bike){
        Bike save = bikeRepository.save(bike);
        if(save!= null){
            return "inserted data successfully";
        }
        else{
            return "inserted data could not be saved";
        }
    }

    public String deletionById(Integer id){
    bikeRepository.deleteById(id);
    if(bikeRepository.findById(id).isPresent()){
        return "deleted data successfully";
    }
    else{
        return "deleted data could not be found";
    }
    }

    public String updateById(Integer id,Bike bike){
        Bike bike1 = bikeRepository.findById(id).get();
        if(bike1 != null){
            bike1.setBname(bike.getBname());
            bike1.setBmodel(bike.getBmodel());
            bike1.setBprice(bike.getBprice());
            bikeRepository.save(bike1);
            return "data updated successfully";
        }
        else{
            return "data couldn't be found";
        }

    }
    public Bike findById(Integer id){
        Optional<Bike> byId = bikeRepository.findById(id);
        if(byId.isPresent()){
            return byId.get();
        }
        else{
            return null;
        }
    }
}



