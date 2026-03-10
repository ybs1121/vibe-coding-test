package com.vibe.inventory.product.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

import com.vibe.inventory.product.domain.Product;
import com.vibe.inventory.product.dto.ProductListStatsResponse;
import com.vibe.inventory.product.dto.ProductSummaryResponse;
import com.vibe.inventory.product.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    @Test
    @DisplayName("재고 부족 필터를 사용하면 기준 이하 상품만 반환한다")
    void getProductsWithLowStockFilter() {
        Product lowStockProduct = product(1L, "LOW-001", 2, 3);
        Product normalProduct = product(2L, "NORMAL-001", 10, 3);
        given(productRepository.findAll(org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "createdAt")))
                .willReturn(List.of(lowStockProduct, normalProduct));

        List<ProductSummaryResponse> responses = productService.getProducts(null, true);

        assertThat(responses).hasSize(1);
        assertThat(responses.getFirst().sku()).isEqualTo("LOW-001");
    }

    @Test
    @DisplayName("상품 목록 요약 통계는 전체 상품과 재고 부족 상품 수를 함께 계산한다")
    void getProductListStats() {
        given(productRepository.findAll()).willReturn(List.of(
                product(1L, "LOW-001", 2, 3),
                product(2L, "NORMAL-001", 8, 3),
                product(3L, "LOW-002", 1, 2)
        ));

        ProductListStatsResponse response = productService.getProductListStats();

        assertThat(response.totalProducts()).isEqualTo(3);
        assertThat(response.lowStockProducts()).isEqualTo(2);
        assertThat(response.totalQuantity()).isEqualTo(11);
    }

    private Product product(Long id, String sku, int quantity, int lowStockThreshold) {
        Product product = Product.create("기본 상품", sku, "TOP", new BigDecimal("25000"), quantity, lowStockThreshold);
        ReflectionTestUtils.setField(product, "id", id);
        return product;
    }
}