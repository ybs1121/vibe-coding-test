package com.vibe.inventory.product.dto;

public record ProductListStatsResponse(
        int totalProducts,
        long lowStockProducts,
        long totalQuantity
) {
}