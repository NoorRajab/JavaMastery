package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
public class HelloController {
    @Autowired
    private ProductRepository productRepository;

    @PostConstruct
    public void seedDatabase(){
        if(productRepository.count() ==0){
            productRepository.save(new WebProduct("E-101", "MacBook Pro", 10));
            productRepository.save(new WebProduct("F-202", "Cabbages", 45));
            productRepository.save(new WebProduct("P-303", "Organic Milk", 15));
            System.out.println("Database successfully seeded with initial warehouse products!");
        }
    }

    @GetMapping("/inventory")
    public List<WebProduct> getAllProducts(){
        return productRepository.findAll();
    }
    @PostMapping("/ship")
    public String shipProduct(@RequestParam String id, @RequestParam int amount){
        Optional<WebProduct> productOpt= productRepository.findById(id);

        if(productOpt.isEmpty()){
            return "Error: Product with ID " + id + " not found in the SQL Database.";
        }
        WebProduct found = productOpt.get();

        if(amount > found.getQuantity()){
            return "Error: Insufficient stock! Available: " + found.getQuantity() + ", Requested: " + amount;
        }
        if(amount <= 0){
            return "Error: Shipping amount must be greater than zero.";
        }

        found.setQuantity(found.getQuantity() - amount);
        productRepository.save(found);

        return "Success! Shipped " + amount + " units of " + found.getName() + ". Remaining stock: " + found.getQuantity();
    }
}
