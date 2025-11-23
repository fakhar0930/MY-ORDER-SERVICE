package com.OrderService.Service;

import com.OrderService.Client.ProductServiceClient;
import com.OrderService.Entity.OrderEntity;
import com.OrderService.Entity.Product;
import com.OrderService.Repo.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductServiceClient productServiceClient;

    public OrderEntity createOrder(Long productId, Integer quantity) {
        // fetch product details from Product Service
        Product product = productServiceClient.getProductById(productId);

        OrderEntity order = new OrderEntity();
        order.setProductId(product.getId());
        order.setQuantity(quantity);
        order.setPricePerUnit(product.getPrice());
        order.setTotalPrice(product.getPrice() * quantity);

        return orderRepository.save(order);
    }

    public List<OrderEntity> getOrdersByProductId(Long productId) {
        return orderRepository.findByProductId(productId);
    }
}
