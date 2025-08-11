package com.groceries.groceries.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="grocery_items")
@Data
@NoArgsConstructor
public class GroceryItem {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String category;
    private Double price;
    private Integer quantity;

    
}
