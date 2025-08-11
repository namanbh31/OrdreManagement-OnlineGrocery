package com.groceries.groceries.Controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.groceries.groceries.DTO.OrderRequest;
import com.groceries.groceries.Entites.GroceryItem;
import com.groceries.groceries.Entites.Order;
import com.groceries.groceries.Repositories.CustomerRepository;
import com.groceries.groceries.Repositories.GroceryItemRepository;
import com.groceries.groceries.Repositories.OrderRepository;

@RestController
@RequestMapping("/orders")
public class OrderController {
    @Autowired
    OrderRepository orderRepository;
    @Autowired
    GroceryItemRepository groceryItemRepository;
    @Autowired
    CustomerRepository customerRepository;
    @GetMapping("/all")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    @PutMapping("update/{id}")
    public Order getOrderById(@PathVariable Long id, @RequestBody Order updateOrderReq) {
        List<GroceryItem> groceryItems = new ArrayList<>();
        Order order = orderRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Order with id " + id + " does not exist"));
        Double totalAmt = 0.0;
        for(GroceryItem groceryItemId : updateOrderReq.getGroceryItem()) {
            GroceryItem groceryItem = groceryItemRepository.findById(groceryItemId.getId()).get();
            groceryItems.add(groceryItem);
            totalAmt += groceryItem.getPrice() * groceryItemId.getQuantity();
        }
        order.setTotalAmount(totalAmt);
        order.setGroceryItem(groceryItems);
        order.setCustomer(customerRepository.findById(updateOrderReq.getCustomer().getId())
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer with id " + updateOrderReq.getCustomer().getId() + " does not exist")));
        return orderRepository.save(order);
    }
    @PostMapping("/add")
    public Order addOrder(@RequestBody Order order) {
        List<GroceryItem> groceryItems = new ArrayList<>();
        Double totalAmt = 0.0;
        for(GroceryItem groceryItem : order.getGroceryItem()) {
            if(groceryItemRepository.existsById(groceryItem.getId())) {
                Optional<GroceryItem> groceryItemOpt = groceryItemRepository.findById(groceryItem.getId());
                if (groceryItemOpt.isPresent()) {
                    GroceryItem item = groceryItemOpt.get();
                    groceryItems.add(item);
                    totalAmt += item.getPrice() * groceryItem.getQuantity();
                }
            }
        }
        order.setTotalAmount(totalAmt);
        order.setGroceryItem(groceryItems);
        order.setCustomer(customerRepository.findById(order.getCustomer().getId()).get());
        return orderRepository.save(order);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id) {
        if(!orderRepository.existsById(id)){
            return "Order with id " + id + " does not exist";
        }
        orderRepository.deleteById(id);
        return "Order with id " + id + " deleted successfully";
    }
}
