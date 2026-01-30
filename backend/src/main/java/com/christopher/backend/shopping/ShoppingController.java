package com.christopher.backend.shopping;

import com.christopher.backend.shopping.dto.CreateItemRequest;
import com.christopher.backend.shopping.dto.CreateListRequest;
import com.christopher.backend.shopping.dto.ShoppingItemResponse;
import com.christopher.backend.shopping.dto.ShoppingListResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ShoppingController {

    private final ShoppingService service;

    public ShoppingController(ShoppingService service) {
        this.service = service;
    }

    //Lists

    @GetMapping("/lists")
    public List<ShoppingListResponse> getLists(Authentication auth) {
        return service.getLists(auth.getName());
    }

    @PostMapping("/lists")
    public ResponseEntity<ShoppingListResponse> createList(Authentication auth,
                                                           @RequestBody CreateListRequest req) {
        ShoppingListResponse created = service.createList(auth.getName(), req.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/lists/{listId}")
    public ResponseEntity<Void> deleteList(Authentication auth, @PathVariable Long listId) {
        service.deleteList(auth.getName(), listId);
        return ResponseEntity.noContent().build();
    }

    //Items

    @GetMapping("/lists/{listId}/items")
    public List<ShoppingItemResponse> getItems(Authentication auth, @PathVariable Long listId) {
        return service.getItems(auth.getName(), listId);
    }

    @PostMapping("/lists/{listId}/items")
    public ResponseEntity<ShoppingItemResponse> addItem(Authentication auth,
                                                        @PathVariable Long listId,
                                                        @RequestBody CreateItemRequest req) {
        ShoppingItemResponse created = service.addItem(auth.getName(), listId, req.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping("/items/{itemId}/toggle")
    public ShoppingItemResponse toggle(Authentication auth, @PathVariable Long itemId) {
        return service.togglePurchased(auth.getName(), itemId);
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<Void> deleteItem(Authentication auth, @PathVariable Long itemId) {
        service.deleteItem(auth.getName(), itemId);
        return ResponseEntity.noContent().build();
    }
}
