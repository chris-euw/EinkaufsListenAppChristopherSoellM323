package com.christopher.backend.shopping.dto;

public class ShoppingItemResponse {
    private Long id;
    private String name;
    private boolean purchased;

    public ShoppingItemResponse() {}

    public ShoppingItemResponse(Long id, String name, boolean purchased) {
        this.id = id;
        this.name = name;
        this.purchased = purchased;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public boolean isPurchased() { return purchased; }
}