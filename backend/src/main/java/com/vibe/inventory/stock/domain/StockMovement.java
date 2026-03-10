package com.vibe.inventory.stock.domain;

import com.vibe.inventory.common.domain.BaseTimeEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(
        name = "stock_movements",
        indexes = {
                @Index(name = "idx_stock_movements_product_id", columnList = "product_id")
        }
)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class StockMovement extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private StockMovementType type;

    @Column(nullable = false)
    private int quantity;

    @Column(length = 200)
    private String memo;

    private StockMovement(Long productId, StockMovementType type, int quantity, String memo) {
        this.productId = productId;
        this.type = type;
        this.quantity = quantity;
        this.memo = memo;
    }

    public static StockMovement of(Long productId, StockMovementType type, int quantity, String memo) {
        return new StockMovement(productId, type, quantity, memo);
    }
}
