package com.example.RestApi3.Service;

import com.example.RestApi3.Entity.Laptop;

public interface LaptopService {
    public Laptop FindById(Integer Id);// getting
    public String save(Laptop laptop);//creating//inserting
    public Laptop deleteById(Integer Id);

}
