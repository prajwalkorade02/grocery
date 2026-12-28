
package com.example.grocery.repositoryservices;

import com.example.grocery.models.OrderEntity;
import com.example.grocery.repositories.OrderRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class OrderRepositoryService {

    private final OrderRepository orderRepository;

    public OrderRepositoryService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderEntity save(OrderEntity order) {
        return orderRepository.save(order);
    }

    public List<OrderEntity> findAll() {
        return orderRepository.findAll();
    }

    public Optional<OrderEntity> findById(Long id) {
        return orderRepository.findById(id);
    }

    public void deleteById(Long id) {
        orderRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return orderRepository.existsById(id);
    }
}
