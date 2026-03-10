package com.vibe.inventory.stock.dto;

import com.vibe.inventory.product.domain.Product;

public record ProductStockResponse(
        Long productId,
        String productName,
        String sku,
        int quantity,
        int lowStockThreshold,
        boolean lowStock
) {

    public static ProductStockResponse from(Product product) {
        return new ProductStockResponse(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getQuantity(),
                product.getLowStockThreshold(),
                product.isLowStock()
        );
    }
}
