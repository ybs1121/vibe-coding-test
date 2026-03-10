package com.vibe.inventory.product.dto;

import com.vibe.inventory.product.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductDetailResponse(
        Long id,
        String name,
        String sku,
        String category,
        BigDecimal price,
        int quantity,
        int lowStockThreshold,
        boolean lowStock,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {

    public static ProductDetailResponse from(Product product) {
        return new ProductDetailResponse(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getCategory(),
                product.getPrice(),
                product.getQuantity(),
                product.getLowStockThreshold(),
                product.isLowStock(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }
}
