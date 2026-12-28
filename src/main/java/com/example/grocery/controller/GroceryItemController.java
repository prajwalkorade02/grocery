
package com.example.grocery.controller;

import com.example.grocery.models.GroceryItemEntity;
import com.example.grocery.services.GroceryItemService;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/grocery-items")
public class GroceryItemController {

    private final GroceryItemService groceryItemService;

    public GroceryItemController(GroceryItemService groceryItemService) {
        this.groceryItemService = groceryItemService;
    }

    // Create grocery item
    @PostMapping
    public GroceryItemEntity createGroceryItem(@RequestBody GroceryItemEntity groceryItem) {
        return groceryItemService.createGroceryItem(groceryItem);
    }

    // Get all grocery items
    @GetMapping
    public List<GroceryItemEntity> getAllGroceryItems() {
        return groceryItemService.getAllGroceryItems();
    }

    // Get grocery item by ID
    @GetMapping("/{id}")
    public GroceryItemEntity getGroceryItemById(@PathVariable Long id) {
        return groceryItemService.getGroceryItemById(id);
    }

    // Update grocery item
    @PutMapping("/{id}")
    public GroceryItemEntity updateGroceryItem(
            @PathVariable Long id,
            @RequestBody GroceryItemEntity groceryItem) {
        return groceryItemService.updateGroceryItem(id, groceryItem);
    }

    // Delete grocery item
    @DeleteMapping("/{id}")
    public String deleteGroceryItem(@PathVariable Long id) {
        groceryItemService.deleteGroceryItem(id);
        return "Grocery item deleted successfully";
    }
}
