package com.christopher.backend.shopping.repo;

import com.christopher.backend.shopping.entity.ShoppingItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ShoppingItemRepository extends JpaRepository<ShoppingItem, Long> {

    List<ShoppingItem> findByListIdOrderByIdDesc(Long listId);

    Optional<ShoppingItem> findByIdAndListOwnerUsername(Long itemId, String ownerUsername);
}
