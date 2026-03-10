# Front Setup

## Prerequisites
- Node.js 18+
- npm

## Install
```bash
npm install
```

## Run
```bash
npm run dev
```

## Build
```bash
npm run build
```

## API Connection
- Development proxy: `/api` -> `http://localhost:8080`
- Optional env: `VITE_API_BASE_URL`

## Main Screens
- `/products`: 상품 목록, 검색, 재고 상태 요약, 카드 클릭 필터
- `/products/new`: 상품 등록
- `/products/:productId`: 상품 수정, 입고/출고/재고조정, 이력 조회

## Notes
- 상품 목록 화면에서 `전체 상품 수`, `재고 부족 상품` 카드를 누르면 해당 목록으로 전환됩니다.
- 검색은 현재 선택된 목록 필터와 함께 동작합니다.