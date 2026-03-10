# Backend Guide

## 기술 스택
- Java 21
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Gradle 또는 Maven 중 하나로 일관되게 사용
- Lombok 사용 가능

## 목표
의류 재고관리 시스템의 REST API를 구현한다.

## 아키텍처 원칙
- package-by-feature 또는 계층형 구조 중 하나를 일관되게 사용한다.
- 초반에는 이해하기 쉬운 구조를 우선한다.
- Controller / Service / Repository / Entity / DTO를 명확히 분리한다.
- Entity를 API 응답으로 직접 노출하지 않는다.
- 요청/응답 DTO를 분리한다.

## 도메인 규칙
- Product는 상품 기본 정보를 가진다.
- 재고 변경은 Product quantity를 변경하고 동시에 StockMovement 이력을 남긴다.
- 출고 시 quantity가 부족하면 예외를 반환한다.
- 재고 조정은 ADJUST 타입으로 기록한다.

## API 원칙
- REST 스타일을 기본으로 한다.
- 예시:
  - POST /api/products
  - GET /api/products
  - GET /api/products/{id}
  - PUT /api/products/{id}
  - DELETE /api/products/{id}
  - POST /api/products/{id}/stock/in
  - POST /api/products/{id}/stock/out
  - POST /api/products/{id}/stock/adjust
  - GET /api/products/{id}/movements

## 응답/예외 처리
- 공통 예외 응답 형식을 사용한다.
- 유효성 검증 실패, 리소스 없음, 재고 부족을 구분한다.
- 적절한 HTTP status를 사용한다.

## DB 원칙
- 개발 초기에는 H2를 사용한다.
- JPA 매핑은 과하지 않게 단순하게 유지한다.
- createdAt, updatedAt 같은 기본 시간 컬럼을 고려한다.

## 테스트
- 핵심 비즈니스 로직은 테스트 가능하게 작성한다.
- 최소한 재고 입고/출고/부족 예외 케이스는 검증 가능해야 한다.