# Spring Boot Order Payment Demo

This is a public portfolio demo for a production-style order and payment backend.

It is not company code. It is a clean, simplified implementation based on common backend patterns I have used in real production systems: order lifecycle, payment callback verification, idempotency, retry-safe fulfillment, and event-driven delivery.

## What This Project Demonstrates

- Java 17 and Spring Boot backend design
- RESTful APIs for order creation, payment, callback, and retry
- Order and payment state management
- Order buy flow based on `OrderTradeService -> FlowEngine -> Cmp`
- Clear separation between order domain objects and persistence entities
- Flow engine based payment processing
- Idempotent payment callback handling
- Duplicate fulfillment prevention
- External payment provider boundary
- Transactional domain services
- Event publishing after successful payment
- SQL persistence with JPA
- Testable service-layer design

## Business Flow

```mermaid
flowchart LR
    A["Client creates order"] --> B["buy_order_flow"]
    B --> C["BuildOrderCmp"]
    C --> D["SaveOrderCmp"]
    D --> E["Order PAYING"]
    E --> F["Start payment"]
    F --> G["Payment PENDING"]
    G --> H["Payment provider callback"]
    H --> I["Verify signature"]
    I --> J["Idempotency check"]
    J --> K["Order PAID"]
    K --> L["Publish payment event"]
    L --> M["Deliver entitlement"]
    M --> N["Order DELIVERED"]
```

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web
- Spring Validation
- Spring Data JPA
- H2 for local quick start
- MySQL-ready configuration
- Docker Compose for MySQL and Redis
- JUnit 5
- OpenAPI / Swagger UI

## How to Run

```bash
./gradlew bootRun
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

Angular API console:

```bash
cd frontend
npm install
npm start
```

```text
http://127.0.0.1:4200/
```

The Angular dev server proxies `/api` requests to `http://localhost:8080`.

H2 Console:

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:order_payment_demo
```

## API Examples

Create an order:

```bash
curl -X POST http://localhost:8080/api/orders \
  -H 'Content-Type: application/json' \
  -d '{
    "customerId": "vip-10001",
    "items": [
      {"sku": "VIP-PACK-001", "name": "VIP Pack", "quantity": 1, "unitPrice": 1999}
    ]
  }'
```

Start payment:

```bash
curl -X POST http://localhost:8080/api/orders/{orderNo}/pay \
  -H 'Content-Type: application/json' \
  -d '{"provider": "MOCK_WALLET"}'
```

Simulate callback:

```bash
curl -X POST http://localhost:8080/api/orders/callback/mock-provider \
  -H 'Content-Type: application/json' \
  -d '{
    "provider": "MOCK_WALLET",
    "providerTransactionId": "mock-tx-10001",
    "orderNo": "replace-with-order-no",
    "amount": 1999,
    "currency": "USD",
    "status": "SUCCESS",
    "signature": "wallet-signature"
  }'
```

Retry delivery:

```bash
curl -X POST http://localhost:8080/api/admin/orders/{orderNo}/retry-delivery
```

## Idempotency Design

Payment callbacks may be retried by external providers. The demo stores each callback using a unique idempotency key:

```text
provider + providerTransactionId + status
```

If the same callback arrives again, the service returns the existing result and does not deliver the order twice.

## Flow Engine Design

Order creation and payment execution are implemented through a small flow engine instead of putting every step in one service method.

```text
OrderApplicationService
  -> OrderTradeService.buy(context)
      -> lockExecute(lockKey, context)
      -> FlowEngine
          -> FlowFactory
          -> buy_order_flow
              -> BuildOrderCmp
              -> SaveOrderCmp

PaymentApplicationService
  -> PaymentTradeService.startPayment(context)
      -> lockExecute(lockKey, context)
      -> FlowEngine
          -> FlowFactory
          -> start_payment_flow
              -> LoadOrderCmp
              -> CreatePaymentTransactionCmp

PaymentApplicationService
  -> PaymentTradeService.handleCallback(context)
      -> lockExecute(lockKey, context)
      -> FlowEngine
          -> FlowFactory
          -> payment_callback_flow
              -> LoadOrderCmp
              -> HandlePaymentCallbackCmp
              -> SaveOrderCmp
              -> PublishOrderPaidEventCmp
```

`Flow` keeps only coarse business stages as components. Small, tightly-coupled payment callback steps such as provider verification, idempotency recording, transaction update, and marking the order paid live inside `HandlePaymentCallbackCmp`, so the flow stays readable without hiding the main process.

This keeps the business process explicit and makes it easier to dynamically add steps such as risk checks, audit logging, retry scheduling, provider-specific validation, or outbox publishing.

## Order Layering

The order module follows a production-style separation similar to the original private system this public demo was modeled after:

```text
service/context/flow      - BuyOrderContext and order flow input/output context
service/context/flow/payment - payment flow input/output context
service/model/order       - order service input/output models
service/model/payment     - payment command/result models
service/model/delivery    - delivery result models
service/flow/impl/order   - order Cmp steps such as BuildOrderCmp, LoadOrderCmp, and SaveOrderCmp
service/flow/impl/payment - payment Cmp steps
service/flow/base         - Flow, FlowFactory, FlowEngine, and component base types
service/factory          - small factories for payment callback and delivery routing
service/domain/order      - Order and OrderItem domain objects
service/domain/delivery   - delivery domain objects and enums
service/domain/payment    - payment domain objects and enums
service/interfaces        - application, trade, domain service, callback, and delivery contracts
service/impl              - service implementations
service/event             - domain event abstraction
db/entity/order           - JPA persistence entities only
db/entity/delivery        - delivery persistence entities
db/entity/idempotency     - idempotency persistence entities
db/entity/payment         - payment persistence entities
db/convert                - domain/entity conversion
db/repository             - Spring Data persistence repositories
```

`BuildOrderCmp` builds the order domain object. `SaveOrderCmp` is reused by order creation and payment callback flows to persist the order according to the context persist type. The JPA entity layer does not contain order execution logic.

## Production Notes

In a production system, I would usually extend this design with:

- Redis or database-backed distributed locks
- Kafka or another durable event bus
- Outbox table for reliable event publishing
- Real payment provider signature verification
- Audit logs for sensitive customer and payment changes
- Metrics and alerts for delayed payments and failed delivery

## Tests

```bash
./gradlew test
```

The service tests cover:

- Creating orders
- Starting payments
- Payment callback success
- Duplicate callback idempotency
- Retry-safe delivery
