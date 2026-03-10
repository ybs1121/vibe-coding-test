package com.vibe.inventory.stock.controller;

import com.vibe.inventory.stock.dto.ProductStockResponse;
import com.vibe.inventory.stock.dto.StockAdjustRequest;
import com.vibe.inventory.stock.dto.StockChangeRequest;
import com.vibe.inventory.stock.dto.StockMovementResponse;
import com.vibe.inventory.stock.service.StockService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/products/{productId}")
public class ProductStockController {

    private final StockService stockService;

    @GetMapping("/stock")
    public ProductStockResponse getProductStock(@PathVariable Long productId) {
        return stockService.getProductStock(productId);
    }

    @PostMapping("/stock/in")
    public ProductStockResponse increaseStock(
            @PathVariable Long productId,
            @Valid @RequestBody StockChangeRequest request
    ) {
        return stockService.increaseStock(productId, request);
    }

    @PostMapping("/stock/out")
    public ProductStockResponse decreaseStock(
            @PathVariable Long productId,
            @Valid @RequestBody StockChangeRequest request
    ) {
        return stockService.decreaseStock(productId, request);
    }

    @PostMapping("/stock/adjust")
    public ProductStockResponse adjustStock(
            @PathVariable Long productId,
            @Valid @RequestBody StockAdjustRequest request
    ) {
        return stockService.adjustStock(productId, request);
    }

    @GetMapping("/movements")
    public List<StockMovementResponse> getMovements(@PathVariable Long productId) {
        return stockService.getMovements(productId);
    }
}
