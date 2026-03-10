# Backend Setup

## Prerequisites
- Java 21
- Gradle

## Run
```bash
gradle bootRun
```

## Test
```bash
gradle test
```

## Main API
- POST `/api/products`
- GET `/api/products?keyword=&lowStockOnly=`
- GET `/api/products/summary`
- GET `/api/products/{productId}`
- PUT `/api/products/{productId}`
- DELETE `/api/products/{productId}`
- GET `/api/products/{productId}/stock`
- POST `/api/products/{productId}/stock/in`
- POST `/api/products/{productId}/stock/out`
- POST `/api/products/{productId}/stock/adjust`
- GET `/api/products/{productId}/movements`

## Notes
- H2 console: `http://localhost:8080/h2-console`
- In-memory DB URL: `jdbc:h2:mem:inventory`
- `lowStockOnly=true`를 주면 재고 부족 상품만 목록으로 조회할 수 있습니다.
- `ADJUST` movement quantity stores the delta applied to reach the target quantity.