package com.vibe.inventory.stock.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import com.vibe.inventory.product.domain.Product;
import com.vibe.inventory.product.repository.ProductRepository;
import com.vibe.inventory.stock.domain.StockMovement;
import com.vibe.inventory.stock.domain.StockMovementType;
import com.vibe.inventory.stock.dto.ProductStockResponse;
import com.vibe.inventory.stock.dto.StockAdjustRequest;
import com.vibe.inventory.stock.dto.StockChangeRequest;
import com.vibe.inventory.stock.exception.InsufficientStockException;
import com.vibe.inventory.stock.repository.StockMovementRepository;
import java.math.BigDecimal;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)
class StockServiceTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private StockMovementRepository stockMovementRepository;

    @InjectMocks
    private StockService stockService;

    @Test
    @DisplayName("입고 처리 시 재고가 증가하고 IN 이력이 저장된다")
    void increaseStock() {
        Product product = product(1L, 10, 3);
        given(productRepository.findById(1L)).willReturn(Optional.of(product));
        given(stockMovementRepository.save(any(StockMovement.class))).willAnswer(invocation -> invocation.getArgument(0));

        ProductStockResponse response = stockService.increaseStock(1L, new StockChangeRequest(5, "신규 입고"));

        assertThat(response.quantity()).isEqualTo(15);
        assertThat(response.lowStock()).isFalse();

        ArgumentCaptor<StockMovement> captor = ArgumentCaptor.forClass(StockMovement.class);
        verify(stockMovementRepository).save(captor.capture());
        assertThat(captor.getValue().getType()).isEqualTo(StockMovementType.IN);
        assertThat(captor.getValue().getQuantity()).isEqualTo(5);
    }

    @Test
    @DisplayName("출고 처리 시 재고가 감소하고 OUT 이력이 저장된다")
    void decreaseStock() {
        Product product = product(1L, 10, 3);
        given(productRepository.findById(1L)).willReturn(Optional.of(product));
        given(stockMovementRepository.save(any(StockMovement.class))).willAnswer(invocation -> invocation.getArgument(0));

        ProductStockResponse response = stockService.decreaseStock(1L, new StockChangeRequest(4, "판매 출고"));

        assertThat(response.quantity()).isEqualTo(6);

        ArgumentCaptor<StockMovement> captor = ArgumentCaptor.forClass(StockMovement.class);
        verify(stockMovementRepository).save(captor.capture());
        assertThat(captor.getValue().getType()).isEqualTo(StockMovementType.OUT);
        assertThat(captor.getValue().getQuantity()).isEqualTo(4);
    }

    @Test
    @DisplayName("재고보다 많은 수량을 출고하려고 하면 예외가 발생한다")
    void decreaseStockWhenQuantityIsInsufficient() {
        Product product = product(1L, 2, 1);
        given(productRepository.findById(1L)).willReturn(Optional.of(product));

        assertThatThrownBy(() -> stockService.decreaseStock(1L, new StockChangeRequest(3, "오류 테스트")))
                .isInstanceOf(InsufficientStockException.class)
                .hasMessageContaining("재고가 부족합니다");

        verify(stockMovementRepository, never()).save(any(StockMovement.class));
    }

    @Test
    @DisplayName("재고 조정 시 ADJUST 이력이 차이값으로 저장된다")
    void adjustStock() {
        Product product = product(1L, 8, 2);
        given(productRepository.findById(1L)).willReturn(Optional.of(product));
        given(stockMovementRepository.save(any(StockMovement.class))).willAnswer(invocation -> invocation.getArgument(0));

        ProductStockResponse response = stockService.adjustStock(1L, new StockAdjustRequest(3, "실사 조정"));

        assertThat(response.quantity()).isEqualTo(3);

        ArgumentCaptor<StockMovement> captor = ArgumentCaptor.forClass(StockMovement.class);
        verify(stockMovementRepository).save(captor.capture());
        assertThat(captor.getValue().getType()).isEqualTo(StockMovementType.ADJUST);
        assertThat(captor.getValue().getQuantity()).isEqualTo(-5);
    }

    private Product product(Long id, int quantity, int lowStockThreshold) {
        Product product = Product.create("기본 티셔츠", "SKU-001", "TOP", new BigDecimal("29000"), quantity, lowStockThreshold);
        ReflectionTestUtils.setField(product, "id", id);
        return product;
    }
}
