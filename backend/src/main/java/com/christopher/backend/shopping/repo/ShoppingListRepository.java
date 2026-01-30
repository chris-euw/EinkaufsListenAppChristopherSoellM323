package com.christopher.backend.shopping.repo;

import com.christopher.backend.shopping.entity.ShoppingList;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ShoppingListRepository extends JpaRepository<ShoppingList, Long> {

    List<ShoppingList> findByOwnerUsernameOrderByIdDesc(String ownerUsername);

    Optional<ShoppingList> findByIdAndOwnerUsername(Long id, String ownerUsername);
}