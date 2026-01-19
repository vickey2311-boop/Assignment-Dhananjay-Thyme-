package com.assisgnment10.assisgnment10.Controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

public class Products {
    @GetMapping("/products")
    public String products(Model model) {
        List<Product> productlist = Arrays.asList(
            new Product("Mobile", 130000.0),
            new Product("Headphone", 17000.0),
            new Product("Charger", 2500.0)
        );
        model.addAttribute("products", productlist);
        return "products"; 
    }
}

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}