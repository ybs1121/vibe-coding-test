package com.vibe.inventory.stock.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record StockChangeRequest(
        @NotNull(message = "변경 수량은 필수입니다.")
        @Positive(message = "변경 수량은 1 이상이어야 합니다.")
        Integer quantity,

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
