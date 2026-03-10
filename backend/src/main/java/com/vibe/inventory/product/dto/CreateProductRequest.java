package com.vibe.inventory.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.Locale;

public record CreateProductRequest(
        @NotBlank(message = "상품명은 필수입니다.")
        @Size(max = 100, message = "상품명은 100자 이하로 입력해주세요.")
        String name,

        @NotBlank(message = "SKU는 필수입니다.")
        @Size(max = 50, message = "SKU는 50자 이하로 입력해주세요.")
        String sku,

        @NotBlank(message = "카테고리는 필수입니다.")
        @Size(max = 50, message = "카테고리는 50자 이하로 입력해주세요.")
        String category,

        @NotNull(message = "가격은 필수입니다.")
        @Positive(message = "가격은 0보다 커야 합니다.")
        BigDecimal price,

        @NotNull(message = "초기 재고는 필수입니다.")
        @PositiveOrZero(message = "초기 재고는 0 이상이어야 합니다.")
        Integer quantity,

        @NotNull(message = "재고 부족 기준값은 필수입니다.")
        @PositiveOrZero(message = "재고 부족 기준값은 0 이상이어야 합니다.")
        Integer lowStockThreshold
) {

    public String trimmedName() {
        return name.trim();
    }

    public String normalizedSku() {
        return sku.trim().toUpperCase(Locale.ROOT);
    }

    public String trimmedCategory() {
        return category.trim();
    }
}
