package com.vibe.inventory.stock.repository;

import com.vibe.inventory.stock.domain.StockMovement;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    List<StockMovement> findByProductId(Long productId, Sort sort);
}
