
package com.example.grocery.controller;

import com.example.grocery.exchanges.OrderCreateRequest;
import com.example.grocery.models.OrderEntity;
import com.example.grocery.services.OrderService;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Create order
    @PostMapping
    public OrderEntity createOrder(
        @Valid @RequestBody OrderCreateRequest request) {
        return orderService.createOrder(
                request.getCustomerId(),
                request.getGroceryItemIds()
        );
    }

    // Get all orders
    @GetMapping
    public List<OrderEntity> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Get order by ID
    @GetMapping("/{id}")
    public OrderEntity getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }

    // Update order
    @PutMapping("/{id}")
    public OrderEntity updateOrder(
            @PathVariable Long id,
            @RequestBody OrderCreateRequest request) {

        return orderService.updateOrder(
                id,
                request.getCustomerId(),
                request.getGroceryItemIds()
        );
    }

    // Delete order
    @DeleteMapping("/{id}")
    public String deleteOrder(@PathVariable Long id) {
        orderService.deleteOrder(id);
        return "Order deleted successfully";
    }
}
