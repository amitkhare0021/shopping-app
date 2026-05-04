package com.shppping.order_service.controller;

import com.shppping.order_service.entity.OrderEntity;
import com.shppping.order_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class OrderController {

    @Autowired
    public OrderService orderService;


    @PostMapping("/order")
    public ResponseEntity<OrderEntity> placeOrder(@RequestBody OrderEntity orderDetails){
        OrderEntity response = orderService.placeOrder(orderDetails);

       return  ResponseEntity.ok(response);
    }

//
//    @GetMapping
//    public ResponseEntity<OrderEntity> GetOrderById(@RequestParam String id){
//        return ResponseEntity.ok(null);
//    }
//
//
//
//    @GetMapping
//    public ResponseEntity<List<OrderEntity>> getAllOrderDetails(){
//       return ResponseEntity.ok(null);
//    }
//
//    @GetMapping
//    public ResponseEntity<Void> deleteOrderById(@RequestParam String id){
//        return ResponseEntity.ok(null);
//    }
//
//
//
//    @PutMapping
//    public ResponseEntity<OrderEntity> updateOrder(@RequestParam String id){
//        return ResponseEntity.ok(null);
//    }


}
