# PromoEngineX Backend API Documentation

## Base Information
- Base URL: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`
- Auth type: JWT Bearer Token
- Header: `Authorization: Bearer <token>`

## Standard Response Wrapper
All APIs return:

```json
{
  "success": true,
  "message": "...",
  "data": {}
}
```

## Roles
- `ADMIN`
- `MERCHANDISER`
- `MARKETING_MANAGER`
- `STORE_MANAGER`
- `CUSTOMER`

## Module 1: Identity and Access

### 1. Login
- Method: `POST`
- URL: `/api/auth/login`
- Access: Public

Request:
```json
{
  "email": "admin@promoengine.com",
  "password": "admin@123"
}
```

Response:
```json
{
  "success": true,
  "message": "Login successful",
  "data": {
    "token": "eyJhbGci...",
    "email": "admin@promoengine.com",
    "role": "ADMIN"
  }
}
```

### 2. Customer Signup
- Method: `POST`
- URL: `/api/auth/customer/signup`
- Access: Public

Request:
```json
{
  "name": "Arun",
  "email": "arun@gmail.com",
  "password": "Arun@123",
  "phone": "9876543210",
  "age": 25
}
```

Response:
```json
{
  "success": true,
  "message": "Customer signup successful",
  "data": {
    "token": "eyJhbGci...",
    "email": "arun@gmail.com",
    "role": "CUSTOMER"
  }
}
```

### 3. OAuth Success Callback
- Method: `GET`
- URL: `/api/auth/oauth2/success`
- Access: Public

Response:
```json
{
  "success": true,
  "message": "Google OAuth login success",
  "data": "Use /oauth2/authorization/google to initiate OAuth login"
}
```

### 4. Admin Creates Internal User
- Method: `POST`
- URL: `/api/admin/users`
- Access: `ADMIN`

Request:
```json
{
  "name": "Maya",
  "email": "maya@promoengine.com",
  "password": "Maya@123",
  "phone": "9000000001",
  "role": "MERCHANDISER"
}
```

Response:
```json
{
  "success": true,
  "message": "Internal user created",
  "data": {
    "userId": 2,
    "name": "Maya",
    "email": "maya@promoengine.com",
    "phone": "9000000001",
    "role": "MERCHANDISER",
    "createdAt": "2026-03-10T21:00:00",
    "updatedAt": "2026-03-10T21:00:00"
  }
}
```

## Module 2: Product and Category Mapping

### 5. Create Category
- Method: `POST`
- URL: `/api/catalog/categories`
- Access: `ADMIN`

Request:
```json
{
  "categoryName": "Electronics"
}
```

Response:
```json
{
  "success": true,
  "message": "Category created",
  "data": {
    "categoryId": 1,
    "categoryName": "Electronics"
  }
}
```

### 6. Create Product
- Method: `POST`
- URL: `/api/catalog/products`
- Access: `ADMIN`

Request:
```json
{
  "categoryId": 1,
  "name": "Smartphone X",
  "sku": "SPX-100",
  "price": 30000,
  "imageUrl": "https://img.example.com/spx-100.jpg"
}
```

Response:
```json
{
  "success": true,
  "message": "Product created",
  "data": {
    "productId": 1,
    "name": "Smartphone X",
    "sku": "SPX-100",
    "price": 30000,
    "imageUrl": "https://img.example.com/spx-100.jpg"
  }
}
```

### 7. Search Products
- Method: `GET`
- URL: `/api/catalog/products?q=phone`
- Access: Authenticated

Response:
```json
{
  "success": true,
  "message": "Products fetched",
  "data": [
    {
      "productId": 1,
      "name": "Smartphone X",
      "sku": "SPX-100",
      "price": 30000
    }
  ]
}
```

### 8. Search Categories
- Method: `GET`
- URL: `/api/catalog/categories?q=elect`
- Access: Authenticated

Response:
```json
{
  "success": true,
  "message": "Categories fetched",
  "data": [
    {
      "categoryId": 1,
      "categoryName": "Electronics"
    }
  ]
}
```

## Module 3: Promotion Management

### 9. Create Promotion
- Method: `POST`
- URL: `/api/promotions`
- Access: `MERCHANDISER`

Request:
```json
{
  "name": "Festival Offer",
  "description": "10% off on selected products",
  "discountType": "PERCENTAGE",
  "discountValue": 10,
  "minAmount": 1000,
  "minQuantity": 1,
  "startDate": "2026-03-10",
  "endDate": "2026-03-31",
  "type": "PRODUCT",
  "productIds": [1],
  "categoryIds": []
}
```

Response:
```json
{
  "success": true,
  "message": "Promotion created and sent for approval",
  "data": {
    "promotionId": 1,
    "name": "Festival Offer",
    "status": "PENDING"
  }
}
```

### 10. Approve or Reject Promotion
- Method: `PATCH`
- URL: `/api/promotions/{promotionId}/status?status=APPROVED`
- Access: `STORE_MANAGER`

Response:
```json
{
  "success": true,
  "message": "Promotion status updated",
  "data": {
    "promotionId": 1,
    "status": "APPROVED"
  }
}
```

### 11. List Active Promotions
- Method: `GET`
- URL: `/api/promotions/active`
- Access: Authenticated

### 12. List All Promotions
- Method: `GET`
- URL: `/api/promotions`
- Access: `MERCHANDISER`, `STORE_MANAGER`

## Module 4: Coupon Management

### 13. Create Coupon
- Method: `POST`
- URL: `/api/coupons`
- Access: `MARKETING_MANAGER`

Request:
```json
{
  "couponCode": "SAVE20",
  "couponName": "Summer Save",
  "description": "Flat 20 off",
  "usageLimit": 100,
  "discountType": "FLAT",
  "amount": 20,
  "minCartValue": 200,
  "maxDiscount": 20,
  "startDate": "2026-03-10",
  "endDate": "2026-03-31"
}
```

Response:
```json
{
  "success": true,
  "message": "Coupon created and sent for approval",
  "data": {
    "couponId": 1,
    "couponCode": "SAVE20",
    "status": "PENDING"
  }
}
```

### 14. Approve or Reject Coupon
- Method: `PATCH`
- URL: `/api/coupons/{couponId}/status?status=APPROVED`
- Access: `STORE_MANAGER`

### 15. List Active Coupons
- Method: `GET`
- URL: `/api/coupons/active`
- Access: `CUSTOMER`

### 16. List All Coupons
- Method: `GET`
- URL: `/api/coupons`
- Access: `MARKETING_MANAGER`, `STORE_MANAGER`

## Module 5: Campaign Management

### 17. Create Campaign
- Method: `POST`
- URL: `/api/campaigns`
- Access: `MARKETING_MANAGER`

Request:
```json
{
  "campaignName": "Teen Week",
  "description": "15% discount for teen segment",
  "minAge": 13,
  "maxAge": 19,
  "discountType": "PERCENTAGE",
  "amount": 15,
  "startDate": "2026-03-10",
  "endDate": "2026-03-20",
  "productIds": [1],
  "categoryIds": [1]
}
```

Response:
```json
{
  "success": true,
  "message": "Campaign created and sent for approval",
  "data": {
    "campaignId": 1,
    "campaignName": "Teen Week",
    "status": "PENDING"
  }
}
```

### 18. Approve or Reject Campaign
- Method: `PATCH`
- URL: `/api/campaigns/{campaignId}/status?status=APPROVED`
- Access: `STORE_MANAGER`

### 19. List Active Campaigns By Age
- Method: `GET`
- URL: `/api/campaigns/active?age=18`
- Access: `CUSTOMER`

### 20. List All Campaigns
- Method: `GET`
- URL: `/api/campaigns`
- Access: `MARKETING_MANAGER`, `STORE_MANAGER`

## Module 6: Redemption Engine

### 21. Checkout and Redeem
- Method: `POST`
- URL: `/api/redemptions/checkout`
- Access: `CUSTOMER`

Request:
```json
{
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ],
  "couponCode": "SAVE20"
}
```

Response:
```json
{
  "success": true,
  "message": "Checkout successful",
  "data": {
    "orderId": 101,
    "totalAmount": 60000.00,
    "discountAmount": 6020.00,
    "finalAmount": 53980.00,
    "appliedPromotions": "[1]",
    "appliedCampaigns": "[1]",
    "appliedCoupon": "SAVE20"
  }
}
```

## Module 7: Analytics

### 22. Analytics Summary
- Method: `GET`
- URL: `/api/analytics/summary`
- Access: `STORE_MANAGER`

Response:
```json
{
  "success": true,
  "message": "Analytics summary fetched",
  "data": [
    {
      "referenceType": "PROMOTION",
      "totalEvents": 10,
      "totalAmount": 15000
    },
    {
      "referenceType": "CAMPAIGN",
      "totalEvents": 8,
      "totalAmount": 12000
    },
    {
      "referenceType": "COUPON",
      "totalEvents": 7,
      "totalAmount": 9000
    }
  ]
}
```

## Module 8: Notifications

### 23. Get My Notifications
- Method: `GET`
- URL: `/api/notifications/me`
- Access: `ADMIN`, `MERCHANDISER`, `MARKETING_MANAGER`, `STORE_MANAGER`

Response:
```json
{
  "success": true,
  "message": "Notifications fetched",
  "data": [
    {
      "notificationId": 1,
      "message": "Coupon pending approval: SAVE20",
      "status": "UNREAD",
      "category": "COUPON",
      "createdBy": 3,
      "targetUserId": 4
    }
  ]
}
```

### 24. Mark Notification as Read
- Method: `PATCH`
- URL: `/api/notifications/{id}/read`
- Access: Authenticated

Response:
```json
{
  "success": true,
  "message": "Notification marked as read",
  "data": {
    "notificationId": 1,
    "status": "READ"
  }
}
```

## Error Response Examples

Validation error:
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "email": "must be a well-formed email address"
  }
}
```

Business error:
```json
{
  "success": false,
  "message": "Coupon code already exists",
  "data": null
}
```

Not found:
```json
{
  "success": false,
  "message": "Product not found",
  "data": null
}
```
