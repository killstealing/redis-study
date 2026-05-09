package com.example.customerdetails.service;

import com.example.customerdetails.config.Idempotent;
import com.example.customerdetails.dto.OrderRequest;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Idempotent(key = "#req.userId+':'+#req.productId",expirre = 10,message = "请勿重复提交订单")
    public String createOrder(OrderRequest req){
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "订单创建成功，订单号："+System.currentTimeMillis();
    }
}
