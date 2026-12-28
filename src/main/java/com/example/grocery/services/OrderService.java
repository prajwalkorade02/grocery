
package com.example.grocery.services;

import com.example.grocery.exceptions.ResourceNotFoundException;
import com.example.grocery.models.CustomerEntity;
import com.example.grocery.models.GroceryItemEntity;
import com.example.grocery.models.OrderEntity;
import com.example.grocery.repositoryservices.OrderRepositoryService;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepositoryService orderRepositoryService;
    private final CustomerService customerService;
    private final GroceryItemService groceryItemService;

    public OrderService(
            OrderRepositoryService orderRepositoryService,
            CustomerService customerService,
            GroceryItemService groceryItemService) {
        this.orderRepositoryService = orderRepositoryService;
        this.customerService = customerService;
        this.groceryItemService = groceryItemService;
    }

    @Transactional
    public OrderEntity createOrder(Long customerId, List<Long> groceryItemIds) {

        CustomerEntity customer = customerService.getCustomerById(customerId);

        List<GroceryItemEntity> groceryItems = new ArrayList<>();
        double totalPrice = 0.0;

        for (Long itemId : groceryItemIds) {
            GroceryItemEntity item = groceryItemService.getGroceryItemById(itemId);
            groceryItems.add(item);
            totalPrice += item.getPrice();
        }

        OrderEntity order = new OrderEntity();
        order.setCustomer(customer);
        order.setGroceryItems(groceryItems);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalPrice(totalPrice);

        return orderRepositoryService.save(order);
    }

    public List<OrderEntity> getAllOrders() {
        return orderRepositoryService.findAll();
    }

    public OrderEntity getOrderById(Long id) {
        return orderRepositoryService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Order not found with id: " + id));
    }

    @Transactional
    public OrderEntity updateOrder(
            Long id,
            Long customerId,
            List<Long> groceryItemIds) {

        OrderEntity existingOrder = getOrderById(id);
        CustomerEntity customer = customerService.getCustomerById(customerId);

        List<GroceryItemEntity> groceryItems = new ArrayList<>();
        double totalPrice = 0.0;

        for (Long itemId : groceryItemIds) {
            GroceryItemEntity item = groceryItemService.getGroceryItemById(itemId);
            groceryItems.add(item);
            totalPrice += item.getPrice();
        }

        existingOrder.setCustomer(customer);
        existingOrder.setGroceryItems(groceryItems);
        existingOrder.setTotalPrice(totalPrice);

        return orderRepositoryService.save(existingOrder);
    }

    @Transactional
    public void deleteOrder(Long id) {
        OrderEntity existingOrder = getOrderById(id);
        orderRepositoryService.deleteById(existingOrder.getId());
    }
}
