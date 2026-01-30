package com.christopher.backend.shopping;

import com.christopher.backend.error.NotFoundException;
import com.christopher.backend.shopping.dto.ShoppingItemResponse;
import com.christopher.backend.shopping.dto.ShoppingListResponse;
import com.christopher.backend.shopping.entity.ShoppingItem;
import com.christopher.backend.shopping.entity.ShoppingList;
import com.christopher.backend.shopping.repo.ShoppingItemRepository;
import com.christopher.backend.shopping.repo.ShoppingListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ShoppingService {

    private final ShoppingListRepository listRepo;
    private final ShoppingItemRepository itemRepo;

    public ShoppingService(ShoppingListRepository listRepo, ShoppingItemRepository itemRepo) {
        this.listRepo = listRepo;
        this.itemRepo = itemRepo;
    }

    //Lists

    public List<ShoppingListResponse> getLists(String username) {
        return listRepo.findByOwnerUsernameOrderByIdDesc(username).stream()
                .map(l -> new ShoppingListResponse(l.getId(), l.getName()))
                .toList();
    }

    @Transactional
    public ShoppingListResponse createList(String username, String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("List name must not be empty");
        }
        ShoppingList list = listRepo.save(new ShoppingList(username, name.trim()));
        return new ShoppingListResponse(list.getId(), list.getName());
    }

    @Transactional
    public void deleteList(String username, Long listId) {
        ShoppingList list = listRepo.findByIdAndOwnerUsername(listId, username)
                .orElseThrow(() -> new NotFoundException("List not found"));
        listRepo.delete(list); // cascades delete items
    }

    //Items

    public List<ShoppingItemResponse> getItems(String username, Long listId) {
        listRepo.findByIdAndOwnerUsername(listId, username)
                .orElseThrow(() -> new NotFoundException("List not found"));

        return itemRepo.findByListIdOrderByIdDesc(listId).stream()
                .map(i -> new ShoppingItemResponse(i.getId(), i.getName(), i.isPurchased()))
                .toList();
    }

    @Transactional
    public ShoppingItemResponse addItem(String username, Long listId, String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Item name must not be empty");
        }

        ShoppingList list = listRepo.findByIdAndOwnerUsername(listId, username)
                .orElseThrow(() -> new NotFoundException("List not found"));

        ShoppingItem item = itemRepo.save(new ShoppingItem(list, name.trim()));
        return new ShoppingItemResponse(item.getId(), item.getName(), item.isPurchased());
    }

    @Transactional
    public ShoppingItemResponse togglePurchased(String username, Long itemId) {
        ShoppingItem item = itemRepo.findByIdAndListOwnerUsername(itemId, username)
                .orElseThrow(() -> new NotFoundException("Item not found"));

        item.setPurchased(!item.isPurchased());
        return new ShoppingItemResponse(item.getId(), item.getName(), item.isPurchased());
    }

    @Transactional
    public void deleteItem(String username, Long itemId) {
        ShoppingItem item = itemRepo.findByIdAndListOwnerUsername(itemId, username)
                .orElseThrow(() -> new NotFoundException("Item not found"));
        itemRepo.delete(item);
    }
}

