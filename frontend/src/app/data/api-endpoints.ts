import { ApiEndpoint } from '../models/api-console.models';

const paymentProviders = [
  { label: '钱包支付', value: 'MOCK_WALLET' },
  { label: 'Apple Pay', value: 'MOCK_APPLE_PAY' },
  { label: 'Google Pay', value: 'MOCK_GOOGLE_PAY' }
];

const paymentStatuses = [
  { label: '成功', value: 'SUCCESS' },
  { label: '失败', value: 'FAILED' }
];

const defaultItems = JSON.stringify([
  {
    sku: 'VIP-PACK-001',
    name: 'VIP Pack',
    quantity: 1,
    unitPrice: 1999
  }
], null, 2);

function parseJsonArray(value: unknown): unknown[] {
  if (typeof value !== 'string' || value.trim() === '') {
    return [];
  }
  const parsed = JSON.parse(value);
  return Array.isArray(parsed) ? parsed : [];
}

export const API_ENDPOINTS: ApiEndpoint[] = [
  {
    id: 'create-order',
    group: 'client',
    name: '创建订单',
    method: 'POST',
    path: '/api/orders',
    fields: [
      { key: 'customerId', label: '客户 ID', type: 'text', defaultValue: 'vip-10001', required: true },
      { key: 'currency', label: '币种', type: 'text', defaultValue: 'USD', required: true },
      { key: 'items', label: '订单明细 JSON', type: 'json', defaultValue: defaultItems, required: true, rows: 9 }
    ],
    buildBody: (value) => ({
      customerId: value['customerId'],
      currency: value['currency'],
      items: parseJsonArray(value['items'])
    })
  },
  {
    id: 'get-order',
    group: 'client',
    name: '查询订单',
    method: 'GET',
    path: '/api/orders/{orderNo}',
    fields: [
      { key: 'orderNo', label: '订单号', type: 'text', defaultValue: 'replace-with-order-no', required: true, pathParam: true }
    ]
  },
  {
    id: 'start-payment',
    group: 'client',
    name: '发起支付',
    method: 'POST',
    path: '/api/orders/{orderNo}/pay',
    fields: [
      { key: 'orderNo', label: '订单号', type: 'text', defaultValue: 'replace-with-order-no', required: true, pathParam: true },
      { key: 'provider', label: '支付渠道', type: 'select', defaultValue: 'MOCK_WALLET', required: true, options: paymentProviders }
    ],
    buildBody: (value) => ({
      provider: value['provider']
    })
  },
  {
    id: 'mock-callback',
    group: 'client',
    name: '模拟支付回调',
    method: 'POST',
    path: '/api/orders/callback/mock-provider',
    fields: [
      { key: 'provider', label: '支付渠道', type: 'select', defaultValue: 'MOCK_WALLET', required: true, options: paymentProviders },
      { key: 'providerTransactionId', label: '渠道交易号', type: 'text', defaultValue: 'mock-tx-10001', required: true },
      { key: 'orderNo', label: '订单号', type: 'text', defaultValue: 'replace-with-order-no', required: true },
      { key: 'amount', label: '金额', type: 'number', defaultValue: 1999, required: true },
      { key: 'currency', label: '币种', type: 'text', defaultValue: 'USD', required: true },
      { key: 'status', label: '支付状态', type: 'select', defaultValue: 'SUCCESS', required: true, options: paymentStatuses },
      { key: 'signature', label: '签名', type: 'text', defaultValue: 'wallet-signature', required: true }
    ],
    buildBody: (value) => ({
      provider: value['provider'],
      providerTransactionId: value['providerTransactionId'],
      orderNo: value['orderNo'],
      amount: Number(value['amount']),
      currency: value['currency'],
      status: value['status'],
      signature: value['signature']
    })
  },
  {
    id: 'retry-delivery',
    group: 'admin',
    name: '重试发货',
    method: 'POST',
    path: '/api/admin/orders/{orderNo}/retry-delivery',
    fields: [
      { key: 'orderNo', label: '订单号', type: 'text', defaultValue: 'replace-with-order-no', required: true, pathParam: true }
    ]
  }
];
