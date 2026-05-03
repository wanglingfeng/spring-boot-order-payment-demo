# Order Payment Flow

## Main Flow

1. Client creates an order.
2. Server creates an order in `CREATED` state.
3. Client starts payment.
4. Server creates a payment transaction in `PENDING` state.
5. External provider returns a payment result callback.
6. Server verifies callback signature.
7. Server checks idempotency key.
8. Server marks payment as `SUCCESS`.
9. Server marks order as `PAID`.
10. Server publishes an order paid event.
11. Delivery service grants entitlement.
12. Server marks order as `DELIVERED`.

## Duplicate Callback

If the same callback arrives twice, the second call is accepted but ignored safely.

## Delivery Retry

If delivery failed after payment success, an admin retry API can deliver the order again. Duplicate delivery is prevented by a unique order delivery record.
