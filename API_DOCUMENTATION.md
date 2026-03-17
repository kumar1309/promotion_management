# PromoEngineX Backend API Documentation

## Base Information
- Base URL: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`
- Auth type: JWT Bearer Token
- Header: `Authorization: Bearer <token>`

## Response Wrapper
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

## Auth APIs

### POST `/api/auth/login`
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

### POST `/api/auth/customer/signup`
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

### GET `/api/auth/oauth2/success`
- Access: Public

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Google OAuth login success",
  "data": "Use /oauth2/authorization/google to initiate OAuth login"
}
```

## Admin User APIs

### POST `/api/admin/users`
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
    "createdAt": "2026-03-17T10:00:00",
    "updatedAt": "2026-03-17T10:00:00"
  }
}
```

### GET `/api/admin/users`
- Access: `ADMIN`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Internal users fetched",
  "data": [
    {
      "userId": 2,
      "name": "Maya",
      "email": "maya@promoengine.com",
      "phone": "9000000001",
      "role": "MERCHANDISER",
      "createdAt": "2026-03-17T10:00:00",
      "updatedAt": "2026-03-17T10:00:00"
    }
  ]
}
```

### DELETE `/api/admin/users/{userId}`
- Access: `ADMIN`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Internal user deleted",
  "data": null
}
```

## Audit Log APIs

### GET `/api/audit-logs`
- Access: `ADMIN`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Audit logs fetched",
  "data": [
    {
      "auditId": 1,
      "userId": 1,
      "userEmail": "admin@promoengine.com",
      "userName": "Retail Admin",
      "action": "PRODUCT_DELETE",
      "metadata": "Deleted productId=10, sku=PA-1",
      "timestamp": "2026-03-17T10:25:00"
    }
  ]
}
```

## Catalog APIs

### POST `/api/catalog/categories`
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

### GET `/api/catalog/categories?q=elect`
- Access: Authenticated

Request:
```json
{}
```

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

### DELETE `/api/catalog/categories/{categoryId}`
- Access: `ADMIN`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Category deleted",
  "data": null
}
```

### POST `/api/catalog/products`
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
    "categoryId": 1,
    "categoryName": "Electronics",
    "name": "Smartphone X",
    "sku": "SPX-100",
    "price": 30000,
    "imageUrl": "https://img.example.com/spx-100.jpg"
  }
}
```

### GET `/api/catalog/products?q=phone`
- Access: Authenticated

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Products fetched",
  "data": [
    {
      "productId": 1,
      "categoryId": 1,
      "categoryName": "Electronics",
      "name": "Smartphone X",
      "sku": "SPX-100",
      "price": 30000,
      "imageUrl": "https://img.example.com/spx-100.jpg"
    }
  ]
}
```

### DELETE `/api/catalog/products/{productId}`
- Access: `ADMIN`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Product deleted",
  "data": null
}
```

## Promotion APIs

### POST `/api/promotions`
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
    "description": "10% off on selected products",
    "status": "PENDING",
    "discountType": "PERCENTAGE",
    "discountValue": 10,
    "minAmount": 1000,
    "minQuantity": 1,
    "startDate": "2026-03-10",
    "endDate": "2026-03-31",
    "type": "PRODUCT",
    "createdBy": 2,
    "productIds": [1],
    "categoryIds": []
  }
}
```

### PATCH `/api/promotions/{promotionId}/status?status=APPROVED`
- Access: `STORE_MANAGER`

Request:
```json
{}
```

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

### GET `/api/promotions/active`
- Access: Authenticated

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Active promotions",
  "data": [
    {
      "promotionId": 1,
      "name": "Festival Offer",
      "status": "APPROVED"
    }
  ]
}
```

### GET `/api/promotions`
- Access: `MERCHANDISER`, `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Promotions fetched",
  "data": [
    {
      "promotionId": 1,
      "name": "Festival Offer",
      "status": "APPROVED"
    }
  ]
}
```

### DELETE `/api/promotions/{promotionId}`
- Access: `MERCHANDISER`, `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Promotion deleted",
  "data": null
}
```

## Coupon APIs

### POST `/api/coupons`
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

### PATCH `/api/coupons/{couponId}/status?status=APPROVED`
- Access: `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Coupon status updated",
  "data": {
    "couponId": 1,
    "status": "APPROVED"
  }
}
```

### GET `/api/coupons/active`
- Access: `CUSTOMER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Active coupons",
  "data": [
    {
      "couponId": 1,
      "couponCode": "SAVE20",
      "status": "APPROVED"
    }
  ]
}
```

### GET `/api/coupons`
- Access: `MARKETING_MANAGER`, `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Coupons fetched",
  "data": [
    {
      "couponId": 1,
      "couponCode": "SAVE20",
      "status": "APPROVED"
    }
  ]
}
```

### DELETE `/api/coupons/{couponId}`
- Access: `MARKETING_MANAGER`, `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Coupon deleted",
  "data": null
}
```

## Campaign APIs

### POST `/api/campaigns`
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

### PATCH `/api/campaigns/{campaignId}/status?status=APPROVED`
- Access: `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Campaign status updated",
  "data": {
    "campaignId": 1,
    "status": "APPROVED"
  }
}
```

### GET `/api/campaigns/active?age=18`
- Access: `CUSTOMER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Active campaigns",
  "data": [
    {
      "campaignId": 1,
      "campaignName": "Teen Week",
      "status": "APPROVED"
    }
  ]
}
```

### GET `/api/campaigns`
- Access: `MARKETING_MANAGER`, `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Campaigns fetched",
  "data": [
    {
      "campaignId": 1,
      "campaignName": "Teen Week",
      "status": "APPROVED"
    }
  ]
}
```

### DELETE `/api/campaigns/{campaignId}`
- Access: `MARKETING_MANAGER`, `STORE_MANAGER`

Request:
```json
{}
```

Response:
```json
{
  "success": true,
  "message": "Campaign deleted",
  "data": null
}
```

## Redemption APIs

### POST `/api/redemptions/checkout`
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

## Analytics APIs

### GET `/api/analytics/summary`
- Access: `STORE_MANAGER`

Request:
```json
{}
```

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

## Notification APIs

### GET `/api/notifications/me`
- Access: `ADMIN`, `MERCHANDISER`, `MARKETING_MANAGER`, `STORE_MANAGER`

Request:
```json
{}
```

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
      "targetUserId": 4,
      "createdAt": "2026-03-17T10:45:00"
    }
  ]
}
```

### PATCH `/api/notifications/{id}/read`
- Access: Authenticated

Request:
```json
{}
```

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
