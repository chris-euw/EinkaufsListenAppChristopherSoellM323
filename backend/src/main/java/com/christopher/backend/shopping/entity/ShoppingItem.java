package com.christopher.backend.shopping.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "shopping_item")
public class ShoppingItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "list_id", nullable = false)
    private ShoppingList list;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private boolean purchased = false;

    public ShoppingItem() {}

    public ShoppingItem(ShoppingList list, String name) {
        this.list = list;
        this.name = name;
    }

    public Long getId() { return id; }
    public ShoppingList getList() { return list; }
    public String getName() { return name; }
    public boolean isPurchased() { return purchased; }

    public void setList(ShoppingList list) { this.list = list; }
    public void setName(String name) { this.name = name; }
    public void setPurchased(boolean purchased) { this.purchased = purchased; }
}
