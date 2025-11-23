package com.OrderService.Controller;

import com.OrderService.Entity.OrderEntity;
import com.OrderService.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping
    public OrderEntity createOrder(@RequestParam Long productId,
                                   @RequestParam Integer quantity) {
        return orderService.createOrder(productId, quantity);
    }

    @GetMapping("/product/{productId}")
    public List<OrderEntity> getOrdersByProduct(@PathVariable Long productId) {
        return orderService.getOrdersByProductId(productId);
    }
}

