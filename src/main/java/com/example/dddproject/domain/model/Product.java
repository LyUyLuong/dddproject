package com.example.dddproject.domain.model;

import lombok.Getter;

@Getter
public class Product {

    private Long id;
    private String name;

    // Constructor for persistence layer (reconstruction)
    public Product(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Factory method for creating new product
    public static Product create(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        return new Product(null, name);
    }

    // Domain behavior: change name
    public void changeName(String newName) {
        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty");
        }
        this.name = newName;
    }

}
