package com.vibe.inventory.stock.dto;

import com.vibe.inventory.stock.domain.StockMovement;
import com.vibe.inventory.stock.domain.StockMovementType;
import java.time.LocalDateTime;

public record StockMovementResponse(
        Long id,
        StockMovementType type,
        int quantity,
        String memo,
        LocalDateTime createdAt
) {

    public static StockMovementResponse from(StockMovement stockMovement) {
        return new StockMovementResponse(
                stockMovement.getId(),
                stockMovement.getType(),
                stockMovement.getQuantity(),
                stockMovement.getMemo(),
                stockMovement.getCreatedAt()
        );
    }
}
