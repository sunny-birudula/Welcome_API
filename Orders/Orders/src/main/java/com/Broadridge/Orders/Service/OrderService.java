package com.Broadridge.Orders.Service;

import com.Broadridge.Orders.Entity.Orders;
import com.Broadridge.Orders.Repository.OrderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;

    public String Save(Orders orders) {
        Orders save = orderRepo.save(orders);
        if (save != null) {
            return "success";
        }
        return "fail";
    }

    public Orders findById(Integer Id) {
        orderRepo.findById(Id);
        if (orderRepo.findById(Id) != null) {
            return orderRepo.findById(Id).get();
        }
        return null;
    }

    public String DeleteOrderById(Integer Id) {
        orderRepo.deleteById(Id);
        if (orderRepo.findById(Id) != null) {
            return "success";
        }
        return "fail";
    }
}

