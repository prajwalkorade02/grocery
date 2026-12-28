
package com.example.grocery.services;

import com.example.grocery.exceptions.ResourceNotFoundException;
import com.example.grocery.models.GroceryItemEntity;
import com.example.grocery.repositoryservices.GroceryItemRepositoryService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GroceryItemService {

    private final GroceryItemRepositoryService groceryItemRepositoryService;

    public GroceryItemService(GroceryItemRepositoryService groceryItemRepositoryService) {
        this.groceryItemRepositoryService = groceryItemRepositoryService;
    }

    public GroceryItemEntity createGroceryItem(GroceryItemEntity groceryItem) {
        return groceryItemRepositoryService.save(groceryItem);
    }

    public List<GroceryItemEntity> getAllGroceryItems() {
        return groceryItemRepositoryService.findAll();
    }

    public GroceryItemEntity getGroceryItemById(Long id) {
        return groceryItemRepositoryService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Grocery item not found with id: " + id));
    }

    public GroceryItemEntity updateGroceryItem(Long id, GroceryItemEntity updatedItem) {
        GroceryItemEntity existingItem = getGroceryItemById(id);

        existingItem.setName(updatedItem.getName());
        existingItem.setCategory(updatedItem.getCategory());
        existingItem.setPrice(updatedItem.getPrice());
        existingItem.setQuantity(updatedItem.getQuantity());

        return groceryItemRepositoryService.save(existingItem);
    }

    public void deleteGroceryItem(Long id) {
        GroceryItemEntity existingItem = getGroceryItemById(id);
        groceryItemRepositoryService.deleteById(existingItem.getId());
    }
}
