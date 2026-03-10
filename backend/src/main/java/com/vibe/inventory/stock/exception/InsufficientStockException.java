package com.vibe.inventory.stock.exception;

import com.vibe.inventory.common.exception.BusinessException;
import com.vibe.inventory.common.exception.ErrorCode;

public class InsufficientStockException extends BusinessException {

    public InsufficientStockException(Long productId, String productName, int currentQuantity, int requestedQuantity) {
        super(
                ErrorCode.INSUFFICIENT_STOCK,
                productId + "번 상품(" + productName + ")의 재고가 부족합니다. 현재 재고="
                        + currentQuantity + ", 요청 수량=" + requestedQuantity
        );
    }
}
