package com.vibe.inventory.product.repository;

import com.vibe.inventory.product.domain.Product;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    boolean existsBySku(String sku);

    boolean existsBySkuAndIdNot(String sku, Long id);

    List<Product> findByNameContainingIgnoreCaseOrSkuContainingIgnoreCase(String nameKeyword, String skuKeyword, Sort sort);
}
