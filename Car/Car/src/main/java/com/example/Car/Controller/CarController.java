package com.example.Car.Controller;

import com.example.Car.Entity.Car;
import com.example.Car.Repository.CarRepository;
import com.example.Car.Service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class CarController {
    @Autowired
    private CarService carService;
    public String add(Car car){
        String save = carService.save(car);
        return save;
    }
}
