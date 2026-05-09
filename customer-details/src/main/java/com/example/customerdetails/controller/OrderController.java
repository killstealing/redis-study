package com.example.customerdetails.controller;

import com.example.customerdetails.dto.OrderRequest;
import com.example.customerdetails.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/order")
    public String createOrder(@RequestBody OrderRequest request){
        return orderService.createOrder(request);
    }
}
