package com.vibe.inventory.product.exception;

import com.vibe.inventory.common.exception.BusinessException;
import com.vibe.inventory.common.exception.ErrorCode;

public class ProductNotFoundException extends BusinessException {

    public ProductNotFoundException(Long productId) {
        super(ErrorCode.PRODUCT_NOT_FOUND, productId + "번 상품을 찾을 수 없습니다.");
    }
}
