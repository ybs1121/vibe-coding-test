package com.vibe.inventory.product.domain;

import com.vibe.inventory.common.domain.BaseTimeEntity;
import com.vibe.inventory.stock.exception.InsufficientStockException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Entity
@Table(name = "products")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private int lowStockThreshold;

    private Product(String name, String sku, String category, BigDecimal price, int quantity, int lowStockThreshold) {
        this.name = name;
        this.sku = sku;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.lowStockThreshold = lowStockThreshold;
    }

    public static Product create(String name, String sku, String category, BigDecimal price, int quantity, int lowStockThreshold) {
        return new Product(name, sku, category, price, quantity, lowStockThreshold);
    }

    public void updateBasicInfo(String name, String sku, String category, BigDecimal price, int lowStockThreshold) {
        this.name = name;
        this.sku = sku;
        this.category = category;
        this.price = price;
        this.lowStockThreshold = lowStockThreshold;
    }

    public void increaseQuantity(int amount) {
        this.quantity += amount;
    }

    public void decreaseQuantity(int amount) {
        if (this.quantity < amount) {
            throw new InsufficientStockException(this.id, this.name, this.quantity, amount);
        }

        this.quantity -= amount;
    }

    public int adjustQuantity(int targetQuantity) {
        int delta = targetQuantity - this.quantity;
        this.quantity = targetQuantity;
        return delta;
    }

    public boolean isLowStock() {
        return this.quantity <= this.lowStockThreshold;
    }
}
