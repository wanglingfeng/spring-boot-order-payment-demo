# Architecture Notes

The code is intentionally organized around business capabilities rather than technical layers only.

```text
api       - REST controllers and request/response DTOs
service/context/flow - order flow contexts such as BuyOrderContext
service/context/flow/payment - payment flow contexts
service/model/order  - order service input/output models
service/model/payment - payment command/result models
service/model/delivery - delivery result models
service/flow/impl/order - order Cmp steps such as BuildOrderCmp, LoadOrderCmp, and SaveOrderCmp
service/flow/impl/payment - payment Cmp steps
service/flow/base    - Flow, FlowFactory, FlowEngine, and component base types
service/factory      - small factories for payment callback and delivery routing
service/domain/order - order domain objects, separated from persistence entities
service/domain/delivery - delivery domain objects and enums
service/domain/payment - payment domain objects and enums
service/interfaces   - application, trade, domain service, callback, idempotency, and delivery contracts
service/impl         - service implementations
service/event        - domain event abstraction and local implementation
db/entity/order      - persistence entities only
db/entity/delivery   - delivery persistence entities
db/entity/idempotency - idempotency persistence entities
db/entity/payment    - payment persistence entities
db/convert/*         - domain/entity conversion
db/repository/*      - Spring Data repositories
common    - shared error handling and utility code
```

This mirrors production payment/order systems where the main risk is not CRUD, but state consistency across external callbacks, database transactions, retries, and fulfillment.

## Important Boundaries

- `OrderApplicationService` builds the `BuyOrderContext` and delegates order creation to `OrderTradeService.buy`.
- `OrderTradeServiceImpl` follows the `buy -> lockExecute -> FlowEngine.execute` shape.
- `BuildOrderCmp` creates the `Order` domain object; `HandlePaymentCallbackCmp` applies paid status on successful callback; `SaveOrderCmp` persists orders through `OrderService`.
- `LoadOrderCmp` is reused by both start-payment and callback flows.
- `PublishOrderPaidEventCmp` is placed after `SaveOrderCmp` so fulfillment sees the persisted paid state.
- `OrderEntity` and `OrderItemEntity` are persistence objects only and do not contain execution logic.
- `PaymentApplicationService` builds payment contexts and delegates execution to `PaymentTradeService`.
- `PaymentTradeServiceImpl` follows the `startPayment/handleCallback -> lockExecute -> FlowEngine.execute` shape.
- `FlowConfig` assembles `buy_order_flow`, `start_payment_flow`, and `payment_callback_flow` explicitly.
- `FlowEngine` loads a `Flow` from `FlowFactory` by context code and executes its component list.
- `AbstractFlowComponent` provides a typed component template for each `Cmp`.
- `PaymentVerifierFactory` routes payment verification to the provider-specific processor by `PaymentProvider`.
- `DeliveryFactory` routes fulfillment by `OrderType`; `DeliveryService` keeps duplicate prevention and order status updates centralized.
- `DomainEventPublisher` can be replaced by Kafka, Pulsar, or an outbox-based publisher.

## Why This Is a Single Module

The demo is intentionally single-module to keep it easy to read and run from GitHub. In production, the same boundaries can be split into services or modules when team size, deployment needs, and traffic justify it.
