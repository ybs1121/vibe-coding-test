package com.vibe.inventory.product.service;

import com.vibe.inventory.product.domain.Product;
import com.vibe.inventory.product.dto.CreateProductRequest;
import com.vibe.inventory.product.dto.ProductDetailResponse;
import com.vibe.inventory.product.dto.ProductListStatsResponse;
import com.vibe.inventory.product.dto.ProductSummaryResponse;
import com.vibe.inventory.product.dto.UpdateProductRequest;
import com.vibe.inventory.product.exception.DuplicateSkuException;
import com.vibe.inventory.product.exception.ProductNotFoundException;
import com.vibe.inventory.product.repository.ProductRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private static final Sort PRODUCT_SORT = Sort.by(Sort.Direction.DESC, "createdAt");

    private final ProductRepository productRepository;

    @Transactional
    public ProductDetailResponse createProduct(CreateProductRequest request) {
        if (productRepository.existsBySku(request.normalizedSku())) {
            throw new DuplicateSkuException(request.normalizedSku());
        }

        Product product = Product.create(
                request.trimmedName(),
                request.normalizedSku(),
                request.trimmedCategory(),
                request.price(),
                request.quantity(),
                request.lowStockThreshold()
        );

        return ProductDetailResponse.from(productRepository.save(product));
    }

    public List<ProductSummaryResponse> getProducts(String keyword, boolean lowStockOnly) {
        return loadProducts(keyword).stream()
                .filter(product -> !lowStockOnly || product.isLowStock())
                .map(ProductSummaryResponse::from)
                .toList();
    }

    public ProductListStatsResponse getProductListStats() {
        List<Product> products = productRepository.findAll();
        long lowStockProducts = products.stream()
                .filter(Product::isLowStock)
                .count();
        long totalQuantity = products.stream()
                .mapToLong(Product::getQuantity)
                .sum();

        return new ProductListStatsResponse(products.size(), lowStockProducts, totalQuantity);
    }

    public ProductDetailResponse getProduct(Long productId) {
        return ProductDetailResponse.from(findProduct(productId));
    }

    @Transactional
    public ProductDetailResponse updateProduct(Long productId, UpdateProductRequest request) {
        Product product = findProduct(productId);

        if (productRepository.existsBySkuAndIdNot(request.normalizedSku(), productId)) {
            throw new DuplicateSkuException(request.normalizedSku());
        }

        product.updateBasicInfo(
                request.trimmedName(),
                request.normalizedSku(),
                request.trimmedCategory(),
                request.price(),
                request.lowStockThreshold()
        );

        return ProductDetailResponse.from(product);
    }

    @Transactional
    public void deleteProduct(Long productId) {
        Product product = findProduct(productId);
        productRepository.delete(product);
    }

    private List<Product> loadProducts(String keyword) {
        if (StringUtils.hasText(keyword)) {
            return productRepository.findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(
                    keyword.trim(),
                    keyword.trim(),
                    PRODUCT_SORT
            );
        }

        return productRepository.findAll(PRODUCT_SORT);
    }

    private Product findProduct(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(productId));
    }
}