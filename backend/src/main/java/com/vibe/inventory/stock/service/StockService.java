package com.vibe.inventory.stock.service;

import com.vibe.inventory.product.domain.Product;
import com.vibe.inventory.product.exception.ProductNotFoundException;
import com.vibe.inventory.product.repository.ProductRepository;
import com.vibe.inventory.stock.domain.StockMovement;
import com.vibe.inventory.stock.domain.StockMovementType;
import com.vibe.inventory.stock.dto.ProductStockResponse;
import com.vibe.inventory.stock.dto.StockAdjustRequest;
import com.vibe.inventory.stock.dto.StockChangeRequest;
import com.vibe.inventory.stock.dto.StockMovementResponse;
import com.vibe.inventory.stock.repository.StockMovementRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StockService {

    private static final Sort MOVEMENT_SORT = Sort.by(Sort.Direction.DESC, "createdAt");

    private final ProductRepository productRepository;
    private final StockMovementRepository stockMovementRepository;

    public ProductStockResponse getProductStock(Long productId) {
        return ProductStockResponse.from(findProduct(productId));
    }

    public List<StockMovementResponse> getMovements(Long productId) {
        findProduct(productId);

        return stockMovementRepository.findByProductId(productId, MOVEMENT_SORT)
                .stream()
                .map(StockMovementResponse::from)
                .toList();
    }

    @Transactional
    public ProductStockResponse increaseStock(Long productId, StockChangeRequest request) {
        Product product = findProduct(productId);
        product.increaseQuantity(request.quantity());

        stockMovementRepository.save(StockMovement.of(
                product.getId(),
                StockMovementType.IN,
                request.quantity(),
                request.trimmedMemo()
        ));

        return ProductStockResponse.from(product);
    }

    @Transactional
    public ProductStockResponse decreaseStock(Long productId, StockChangeRequest request) {
        Product product = findProduct(productId);
        product.decreaseQuantity(request.quantity());

        stockMovementRepository.save(StockMovement.of(
                product.getId(),
                StockMovementType.OUT,
                request.quantity(),
                request.trimmedMemo()
        ));

        return ProductStockResponse.from(product);
    }

    @Transactional
    public ProductStockResponse adjustStock(Long productId, StockAdjustRequest request) {
        Product product = findProduct(productId);

        // ADJUST 이력의 quantity는 최종 수량으로 맞추기 위해 실제로 변한 차이값을 저장한다.
        int delta = product.adjustQuantity(request.targetQuantity());

        stockMovementRepository.save(StockMovement.of(
                product.getId(),
                StockMovementType.ADJUST,
                delta,
                request.trimmedMemo()
        ));

        return ProductStockResponse.from(product);
    }

    private Product findProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }
}
