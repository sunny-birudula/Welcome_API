package com.example.Customer.Controller;

import com.example.Customer.Entity.Customer;
import com.example.Customer.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class CustomerController {

@Autowired
private CustomerService customerService;

@PostMapping("/saving")
    public String save(@RequestBody Customer customer){
    String insertion = customerService.insertion(customer);
    return insertion;
}

@PutMapping("/update/{id}")
    public String update(@PathVariable Integer id, @RequestBody Customer customer){
    String updating = customerService.updating(customer);

    return updating;
}

@GetMapping("/getting/{id}")
    public Customer getting(@PathVariable Integer id){
    Customer byId = customerService.findById(id);
    return byId;
}
@DeleteMapping("/deleting/{id}")
    public String deleting(@PathVariable Integer id){
    String delete = customerService.delete(id);
    return delete;
}
}
