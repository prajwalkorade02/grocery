
package com.example.grocery.repositoryservices;

import com.example.grocery.models.GroceryItemEntity;
import com.example.grocery.repositories.GroceryItemRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class GroceryItemRepositoryService {

    private final GroceryItemRepository groceryItemRepository;

    public GroceryItemRepositoryService(GroceryItemRepository groceryItemRepository) {
        this.groceryItemRepository = groceryItemRepository;
    }

    public GroceryItemEntity save(GroceryItemEntity groceryItem) {
        return groceryItemRepository.save(groceryItem);
    }

    public List<GroceryItemEntity> findAll() {
        return groceryItemRepository.findAll();
    }

    public Optional<GroceryItemEntity> findById(Long id) {
        return groceryItemRepository.findById(id);
    }

    public void deleteById(Long id) {
        groceryItemRepository.deleteById(id);
    }

    public boolean existsById(Long id) {
        return groceryItemRepository.existsById(id);
    }
}
