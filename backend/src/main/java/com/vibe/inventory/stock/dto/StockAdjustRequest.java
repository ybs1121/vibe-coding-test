package com.vibe.inventory.stock.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record StockAdjustRequest(
        @NotNull(message = "조정 목표 수량은 필수입니다.")
        @PositiveOrZero(message = "조정 목표 수량은 0 이상이어야 합니다.")
        Integer targetQuantity,

        @Size(max = 200, message = "메모는 200자 이하로 입력해주세요.")
        String memo
) {

    public String trimmedMemo() {
        if (memo == null || memo.isBlank()) {
            return null;
        }

        return memo.trim();
    }
}
