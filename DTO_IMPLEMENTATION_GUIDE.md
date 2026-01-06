# REST API Endpoint Fixes - OrderItem, Payment, ShippingAddress

## Issue Summary
Three API endpoints were failing with 404 errors because the controllers were either unmapped or expected direct entity objects instead of DTOs, which caused foreign key constraint violations.

## Changes Made

### 1. OrderItemController (Fixed Endpoint Mapping)
**Original Mapping:** `/api/order-items` (hyphenated)
**New Mapping:** `/api/orderItems` (camelCase)

**Reason:** The postman-test-data.json file references `/api/orderItems` without hyphens, but the controller was mapped to `/api/order-items`. This caused 404 Not Found errors.

### 2. Created OrderItemDTO
- **File:** `src/main/java/com/example/__nguyentuanvduy/dto/OrderItemDTO.java`
- **Purpose:** Accept `orderId` and `productId` as Long values instead of full objects
- **Fields:** id, orderId, productId, quantity, price, subtotal

**Changes to OrderItemService:**
- Updated `createOrderItem(OrderItemDTO)` to fetch Order and Product entities by ID
- Updated `updateOrderItem(Long id, OrderItemDTO)` to resolve foreign keys
- Throws RuntimeException with descriptive message if Order or Product not found

**Changes to OrderItemController:**
- Updated `createOrderItem()` to accept OrderItemDTO
- Updated `updateOrderItem()` to accept OrderItemDTO

### 3. Created PaymentDTO
- **File:** `src/main/java/com/example/__nguyentuanvduy/dto/PaymentDTO.java`
- **Purpose:** Accept `orderId` as Long and payment details as strings
- **Fields:** id, orderId, paymentMethod (String), status (String), amount, paymentDate, transactionCode, description

**Changes to PaymentService:**
- Updated `createPayment(PaymentDTO)` to:
  - Fetch Order by orderId from database
  - Convert paymentMethod String to PaymentMethod enum
  - Convert status String to PaymentStatus enum
  - Use LocalDateTime.now() if paymentDate is null
- Updated `updatePayment(Long id, PaymentDTO)` with same enum conversions

**Changes to PaymentController:**
- Updated `createPayment()` to accept PaymentDTO
- Updated `updatePayment()` to accept PaymentDTO

### 4. Created ShippingAddressDTO
- **File:** `src/main/java/com/example/__nguyentuanvduy/dto/ShippingAddressDTO.java`
- **Purpose:** Accept `orderId` as Long instead of full Order object
- **Fields:** id, orderId, fullName, phone, address, city, district, ward, postalCode, notes

**Changes to ShippingAddressService:**
- Updated `createShippingAddress(ShippingAddressDTO)` to fetch Order by orderId
- Updated `updateShippingAddress(Long id, ShippingAddressDTO)` to resolve Order reference

**Changes to ShippingAddressController:**
- Fixed endpoint mapping from `/api/shipping-addresses` to `/api/shippingAddresses`
- Updated `createShippingAddress()` to accept ShippingAddressDTO
- Updated `updateShippingAddress()` to accept ShippingAddressDTO

## Compilation Status
✅ All 46 source files compiled successfully after changes

## API Endpoints (Updated)

### OrderItems
```
POST   /api/orderItems
GET    /api/orderItems
GET    /api/orderItems/{id}
PUT    /api/orderItems/{id}
DELETE /api/orderItems/{id}
```

### Payments
```
POST   /api/payments
GET    /api/payments
GET    /api/payments/{id}
PUT    /api/payments/{id}
DELETE /api/payments/{id}
```

### ShippingAddresses
```
POST   /api/shippingAddresses
GET    /api/shippingAddresses
GET    /api/shippingAddresses/{id}
PUT    /api/shippingAddresses/{id}
DELETE /api/shippingAddresses/{id}
```

## Test Data Format

**OrderItem DTO (for POST/PUT):**
```json
{
  "orderId": 1,
  "productId": 1,
  "quantity": 2,
  "price": 85000,
  "subtotal": 170000
}
```

**Payment DTO (for POST/PUT):**
```json
{
  "orderId": 1,
  "paymentMethod": "CREDIT_CARD",
  "status": "COMPLETED",
  "amount": 210000,
  "paymentDate": "2025-12-10T15:00:00",
  "transactionCode": "TXN20251210001",
  "description": "Thanh toán đơn hàng #1"
}
```

**ShippingAddress DTO (for POST/PUT):**
```json
{
  "orderId": 1,
  "fullName": "Trần Văn A",
  "phone": "0901234567",
  "address": "123 Đường Tôn Đức Thắng",
  "city": "Hồ Chí Minh",
  "district": "Quận 1",
  "ward": "Phường Bến Nghé",
  "postalCode": "700000",
  "notes": "Gọi trước khi giao hàng"
}
```

## Testing Instructions

1. Create Categories, Authors, Publishers first
2. Create Products with category/author/publisher IDs
3. Create Customers
4. Create Orders with customer ID
5. Create OrderItems with order ID and product ID
6. Create Payments with order ID
7. Create ShippingAddresses with order ID

Use the provided `postman-test-data.json` file as reference for the JSON structure.
