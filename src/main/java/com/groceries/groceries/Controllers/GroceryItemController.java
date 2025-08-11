package com.groceries.groceries.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.service.annotation.PutExchange;

import com.groceries.groceries.Entites.GroceryItem;
import com.groceries.groceries.Repositories.CustomerRepository;
import com.groceries.groceries.Repositories.GroceryItemRepository;

import lombok.Delegate;

@RestController
@RequestMapping("/grocery-items")
public class GroceryItemController {
    @Autowired
    GroceryItemRepository groceryItemRepository;
    @GetMapping("/all")
    public List<GroceryItem> getAllGroceryItems() {
        List<GroceryItem> allItems = groceryItemRepository.findAll();
        return allItems;
    }
    @GetMapping("/{id}")
    public GroceryItem getGroceryItemById(@PathVariable Long id) {
        return groceryItemRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Grocery item with id " + id + " does not exist"));
    }
    @PostMapping("/add")
    public GroceryItem addGroceryItem(@RequestBody GroceryItem groceryItem) {    
        GroceryItem savedItem = groceryItemRepository.save(groceryItem);
        return savedItem;
    }
    @PutMapping("/update")
    public GroceryItem updateGroceryItem(@RequestBody GroceryItem groceryItem) {
        if(!groceryItemRepository.existsById(groceryItem.getId())){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Grocery item with id " + groceryItem.getId() + " does not exist");
        }
        GroceryItem updatedItem = groceryItemRepository.save(groceryItem);
        return updatedItem;
    }
    @DeleteMapping("/delete/{id}")
    public String deleteGroceryItem(@PathVariable Long id) {
    
        if(!groceryItemRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Grocery item with id " + id + " does not exist");
        }
        groceryItemRepository.deleteById(id);

        return "Grocery item deleted successfully";
    }
}
