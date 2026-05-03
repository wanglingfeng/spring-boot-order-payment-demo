# API Examples

## Create Order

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

## Start Payment

```bash
curl -X POST http://localhost:8080/api/orders/1/pay \
  -H 'Content-Type: application/json' \
  -d '{"provider": "MOCK_WALLET"}'
```

## Mock Provider Callback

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

## Query Order

```bash
curl http://localhost:8080/api/orders/1
```

## Retry Delivery

```bash
curl -X POST http://localhost:8080/api/admin/orders/1/retry-delivery
```
