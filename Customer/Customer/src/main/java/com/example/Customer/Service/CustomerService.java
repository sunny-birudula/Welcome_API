package com.example.Customer.Service;

import com.example.Customer.Entity.Customer;
import com.example.Customer.Repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerService {
@Autowired
    private CustomerRepo customerRepo;
public String insertion(Customer customer){
    Customer save = customerRepo.save(customer);
    if(save != null){
        return "insertion successful";
    }
    else{
        return "insertion unsuccessful";
    }
}

public Customer findById(Integer id){
    Optional<Customer> byId = customerRepo.findById(id);
    if(byId.isPresent()){
        return byId.get();
    }
    else{
        return null;
    }

}

public String delete(Integer id) {
    Optional<Customer> byId = customerRepo.findById(id);
    if (byId.isPresent()) {
        customerRepo.delete(byId.get());
        return "delete successful";
    } else {
        return "delete unsuccessful";
    }
}
public String updating(Customer customer){
    Customer save = customerRepo.save(customer);
    if(save != null){
        save.setCname(customer.getCname());
        save.setCid(customer.getCid());
        save.setCbill(customer.getCbill());
        return "update successful";

    }
    else{
        return "update unsuccessful";
    }
}

}
