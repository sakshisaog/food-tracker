package com.saksh.foodtracker;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {

    List<FoodItem> findByUserIdOrderByExpiryDateAsc(Long userId);

    List<FoodItem> findByUserIdAndNameContainingIgnoreCaseOrderByExpiryDateAsc(
            Long userId,
            String keyword);
}