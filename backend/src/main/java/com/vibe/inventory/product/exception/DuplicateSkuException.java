package com.vibe.inventory.product.exception;

import com.vibe.inventory.common.exception.BusinessException;
import com.vibe.inventory.common.exception.ErrorCode;

public class DuplicateSkuException extends BusinessException {

    public DuplicateSkuException(String sku) {
        super(ErrorCode.DUPLICATE_SKU, "이미 사용 중인 SKU입니다: " + sku);
    }
}
