# API Test Guide cho Postman

## Base URL
```
http://localhost:8080/api
```

---

## 1. USERS API

### Create User (POST)
```
POST http://localhost:8080/api/users
Content-Type: application/json

{
  "username": "admin01",
  "password": "admin123",
  "email": "admin@productstore.com",
  "fullName": "Quản Trị Viên",
  "role": "ADMIN",
  "isActive": true
}
```

### Get All Users
```
GET http://localhost:8080/api/users
```

### Get User By ID
```
GET http://localhost:8080/api/users/1
```

### Get User By Username
```
GET http://localhost:8080/api/users/username/admin01
```

### Update User
```
PUT http://localhost:8080/api/users/1
Content-Type: application/json

{
  "username": "admin01",
  "password": "admin123",
  "email": "admin@productstore.com",
  "fullName": "Quản Trị Viên Cập Nhật",
  "role": "ADMIN",
  "isActive": true
}
```

### Delete User
```
DELETE http://localhost:8080/api/users/1
```

---

## 2. CATEGORIES API

### Create Category
```
POST http://localhost:8080/api/categories
Content-Type: application/json

{
  "name": "Tiểu Thuyết",
  "description": "Sách tiểu thuyết văn học",
  "isActive": true
}
```

### Get All Categories
```
GET http://localhost:8080/api/categories
```

### Get Active Categories
```
GET http://localhost:8080/api/categories/active
```

### Get Category By ID
```
GET http://localhost:8080/api/categories/1
```

### Update Category
```
PUT http://localhost:8080/api/categories/1
Content-Type: application/json

{
  "name": "Tiểu Thuyết Cập Nhật",
  "description": "Sách tiểu thuyết văn học",
  "isActive": true
}
```

### Delete Category
```
DELETE http://localhost:8080/api/categories/1
```

---

## 3. AUTHORS API

### Create Author
```
POST http://localhost:8080/api/authors
Content-Type: application/json

{
  "name": "Nguyễn Nhật Ánh",
  "biography": "Tác giả nổi tiếng của Việt Nam",
  "isActive": true
}
```

### Get All Authors
```
GET http://localhost:8080/api/authors
```

### Get Active Authors
```
GET http://localhost:8080/api/authors/active
```

### Get Author By ID
```
GET http://localhost:8080/api/authors/1
```

### Update Author
```
PUT http://localhost:8080/api/authors/1
Content-Type: application/json

{
  "name": "Nguyễn Nhật Ánh",
  "biography": "Tác giả nổi tiếng của Việt Nam - Cập nhật",
  "isActive": true
}
```

### Delete Author
```
DELETE http://localhost:8080/api/authors/1
```

---

## 4. PUBLISHERS API

### Create Publisher
```
POST http://localhost:8080/api/publishers
Content-Type: application/json

{
  "name": "Nhà Xuất Bản Kim Đồng",
  "address": "Hà Nội, Việt Nam",
  "phone": "0243838080",
  "email": "contact@kimdongtv.com",
  "isActive": true
}
```

### Get All Publishers
```
GET http://localhost:8080/api/publishers
```

### Get Active Publishers
```
GET http://localhost:8080/api/publishers/active
```

### Get Publisher By ID
```
GET http://localhost:8080/api/publishers/1
```

### Update Publisher
```
PUT http://localhost:8080/api/publishers/1
Content-Type: application/json

{
  "name": "Nhà Xuất Bản Kim Đồng",
  "address": "Hà Nội, Việt Nam",
  "phone": "0243838080",
  "email": "contact@kimdongtv.com",
  "isActive": true
}
```

### Delete Publisher
```
DELETE http://localhost:8080/api/publishers/1
```

---

## 5. PRODUCTS API

### Create Product
```
POST http://localhost:8080/api/products
Content-Type: application/json

{
  "title": "Chiếc Lá Bay",
  "isbn": "978-604-50-5647-3",
  "categoryId": 1,
  "authorId": 1,
  "publisherId": 1,
  "description": "Một tác phẩm kinh điển của Nguyễn Nhật Ánh",
  "price": 85000,
  "quantity": 50,
  "mainImage": "https://example.com/chiec-la-bay.jpg",
  "additionalImages": "https://example.com/img1.jpg,https://example.com/img2.jpg",
  "publishedDate": "2010-01-15T00:00:00",
  "isActive": true
}
```

### Get All Products
```
GET http://localhost:8080/api/products
```

### Get Active Products
```
GET http://localhost:8080/api/products/active
```

### Get Product By ID
```
GET http://localhost:8080/api/products/1
```

### Get Products By Category
```
GET http://localhost:8080/api/products/category/1
```

### Get Products By Author
```
GET http://localhost:8080/api/products/author/1
```

### Search Products By Title
```
GET http://localhost:8080/api/products/search?title=Chiếc
```

### Update Product
```
PUT http://localhost:8080/api/products/1
Content-Type: application/json

{
  "title": "Chiếc Lá Bay",
  "isbn": "978-604-50-5647-3",
  "categoryId": 1,
  "authorId": 1,
  "publisherId": 1,
  "description": "Một tác phẩm kinh điển của Nguyễn Nhật Ánh",
  "price": 95000,
  "quantity": 60,
  "mainImage": "https://example.com/chiec-la-bay.jpg",
  "additionalImages": "https://example.com/img1.jpg,https://example.com/img2.jpg",
  "publishedDate": "2010-01-15T00:00:00",
  "isActive": true
}
```

### Delete Product
```
DELETE http://localhost:8080/api/products/1
```

---

## 6. CUSTOMERS API

### Create Customer
```
POST http://localhost:8080/api/customers
Content-Type: application/json

{
  "fullName": "Trần Văn A",
  "email": "tranan@email.com",
  "phone": "0901234567",
  "address": "123 Đường Tôn Đức Thắng, Quận 1, TP.HCM",
  "isActive": true
}
```

### Get All Customers
```
GET http://localhost:8080/api/customers
```

### Get Active Customers
```
GET http://localhost:8080/api/customers/active
```

### Get Customer By ID
```
GET http://localhost:8080/api/customers/1
```

### Search Customers By Name
```
GET http://localhost:8080/api/customers/search?fullName=Trần
```

### Update Customer
```
PUT http://localhost:8080/api/customers/1
Content-Type: application/json

{
  "fullName": "Trần Văn A",
  "email": "tranan@email.com",
  "phone": "0901234567",
  "address": "123 Đường Tôn Đức Thắng, Quận 1, TP.HCM",
  "isActive": true
}
```

### Delete Customer
```
DELETE http://localhost:8080/api/customers/1
```

---

## 7. ORDERS API

### Create Order
```
POST http://localhost:8080/api/orders
Content-Type: application/json

{
  "customerId": 1,
  "orderDate": "2025-12-10T14:30:00",
  "status": "PENDING",
  "totalAmount": 210000,
  "notes": "Giao hàng nhanh vào buổi sáng"
}
```

### Get All Orders
```
GET http://localhost:8080/api/orders
```

### Get Order By ID
```
GET http://localhost:8080/api/orders/1
```

### Get Orders By Customer
```
GET http://localhost:8080/api/orders/customer/1
```

### Get Orders By Status
```
GET http://localhost:8080/api/orders/status/PENDING
```

### Get Orders By Date Range
```
GET http://localhost:8080/api/orders/date-range?startDate=2025-12-01T00:00:00&endDate=2025-12-31T23:59:59
```

### Update Order
```
PUT http://localhost:8080/api/orders/1
Content-Type: application/json

{
  "customerId": 1,
  "orderDate": "2025-12-10T14:30:00",
  "status": "CONFIRMED",
  "totalAmount": 210000,
  "notes": "Giao hàng nhanh vào buổi sáng"
}
```

### Delete Order
```
DELETE http://localhost:8080/api/orders/1
```

---

## 8. ORDER ITEMS API

### Create Order Item
```
POST http://localhost:8080/api/order-items
Content-Type: application/json

{
  "orderId": 1,
  "productId": 1,
  "quantity": 2,
  "price": 85000,
  "subtotal": 170000
}
```

### Get All Order Items
```
GET http://localhost:8080/api/order-items
```

### Get Order Item By ID
```
GET http://localhost:8080/api/order-items/1
```

### Get Order Items By Order
```
GET http://localhost:8080/api/order-items/order/1
```

### Update Order Item
```
PUT http://localhost:8080/api/order-items/1
Content-Type: application/json

{
  "orderId": 1,
  "productId": 1,
  "quantity": 3,
  "price": 85000,
  "subtotal": 255000
}
```

### Delete Order Item
```
DELETE http://localhost:8080/api/order-items/1
```

### Delete Order Items By Order
```
DELETE http://localhost:8080/api/order-items/order/1
```

---

## 9. PAYMENTS API

### Create Payment
```
POST http://localhost:8080/api/payments
Content-Type: application/json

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

### Get All Payments
```
GET http://localhost:8080/api/payments
```

### Get Payment By ID
```
GET http://localhost:8080/api/payments/1
```

### Get Payment By Order
```
GET http://localhost:8080/api/payments/order/1
```

### Get Payment By Transaction Code
```
GET http://localhost:8080/api/payments/transaction/TXN20251210001
```

### Get Payments By Status
```
GET http://localhost:8080/api/payments/status/COMPLETED
```

### Update Payment
```
PUT http://localhost:8080/api/payments/1
Content-Type: application/json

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

### Delete Payment
```
DELETE http://localhost:8080/api/payments/1
```

---

## 10. SHIPPING ADDRESSES API

### Create Shipping Address
```
POST http://localhost:8080/api/shipping-addresses
Content-Type: application/json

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

### Get All Shipping Addresses
```
GET http://localhost:8080/api/shipping-addresses
```

### Get Shipping Address By ID
```
GET http://localhost:8080/api/shipping-addresses/1
```

### Get Shipping Addresses By Order
```
GET http://localhost:8080/api/shipping-addresses/order/1
```

### Update Shipping Address
```
PUT http://localhost:8080/api/shipping-addresses/1
Content-Type: application/json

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

### Delete Shipping Address
```
DELETE http://localhost:8080/api/shipping-addresses/1
```

---

## Thứ Tự Test Khuyến Nghị

1. **Categories** - Create 3 categories trước
2. **Authors** - Create 2-3 authors
3. **Publishers** - Create 2 publishers
4. **Products** - Create products (cần category, author, publisher IDs)
5. **Users** - Create admin và user accounts
6. **Customers** - Create customers
7. **Orders** - Create orders (cần customer ID)
8. **OrderItems** - Add items vào order (cần order ID, product ID)
9. **Payments** - Create payments (cần order ID)
10. **ShippingAddresses** - Add shipping (cần order ID)

---

## Status Code Responses

- **200 OK** - Request thành công
- **201 Created** - Tài nguyên được tạo thành công
- **204 No Content** - Xóa thành công
- **400 Bad Request** - Dữ liệu không hợp lệ
- **404 Not Found** - Tài nguyên không tìm thấy
- **500 Internal Server Error** - Lỗi server

---

## Notes

- Tất cả endpoint đều hỗ trợ CORS (`@CrossOrigin(origins = "*")`)
- Sử dụng JSON format cho request/response
- Các ID được tạo auto-increment từ 1
- Dates sử dụng ISO 8601 format: `yyyy-MM-ddTHH:mm:ss`
