package com.Broadridge.Orders.Controller;

import com.Broadridge.Orders.Entity.Orders;
import com.Broadridge.Orders.Service.OrderService;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {
    @Autowired
    public OrderService orderService;
    @PostMapping("/save")
    public String saveOrder(@RequestBody Orders orders){
        String save = orderService.Save(orders);
        return save;
    }

    @GetMapping("/getting/{Id}")
    public Orders getOrder(@PathVariable("Id") Integer Id){
        return orderService.findById(Id);
    }
    @DeleteMapping("/Deleting")
    public String deleteOrder(@PathVariable("Id") Integer Id){
        String s = orderService.DeleteOrderById(Id);
        return s;
    }

}
