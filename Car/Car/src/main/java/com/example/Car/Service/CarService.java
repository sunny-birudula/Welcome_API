package com.example.Car.Service;

import com.example.Car.Entity.Car;
import com.example.Car.Repository.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class CarService {
    @Autowired
    private CarRepository carRepository;
    public String save(@RequestBody Car car) {
        Car save = carRepository.save(car);
        if (save != null) {
            return "success";
        }
        return "fail";
    }


}
