package com.christopher.backend.shopping.dto;

public class ShoppingListResponse {
    private Long id;
    private String name;

    public ShoppingListResponse() {}

    public ShoppingListResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
}