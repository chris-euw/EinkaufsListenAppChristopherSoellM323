package com.christopher.backend.shopping.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "shopping_list")
public class ShoppingList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ownerUsername;

    @Column(nullable = false)
    private String name;

    @JsonIgnore
    @OneToMany(mappedBy = "list", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ShoppingItem> items = new ArrayList<>();

    public ShoppingList() {}

    public ShoppingList(String ownerUsername, String name) {
        this.ownerUsername = ownerUsername;
        this.name = name;
    }

    public Long getId() { return id; }
    public String getOwnerUsername() { return ownerUsername; }
    public String getName() { return name; }
    public List<ShoppingItem> getItems() { return items; }

    public void setOwnerUsername(String ownerUsername) { this.ownerUsername = ownerUsername; }
    public void setName(String name) { this.name = name; }
}