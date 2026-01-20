# E-Commerce Backend

Simple e-commerce backend built with Spring Boot for managing products, shopping cart, orders, and payments.

## What It Does

- Manage products (create, list, search)
- Shopping cart (add items, view, clear)
- Order management (create from cart, view history, cancel)
- Mock payment system (simulates payment gateway with webhooks)

## Tech Used

- Java 21
- Spring Boot 3.2.1
- MongoDB
- Maven

## How to Run

1. Install MongoDB (if not installed):
```bash
brew tap mongodb/brew
brew install mongodb-community@7.0
```

2. Start MongoDB:
```bash
brew services start mongodb-community@7.0
```

3. Run the app:
```bash
mvn spring-boot:run
```

App runs on `http://localhost:8080`

## Testing

Import `E-Commerce-Backend.postman_collection.json` in Postman

Or see `API_TESTING.md` for all URLs and test data

## API Endpoints

### Products
- `POST /api/products` - Add new product
- `GET /api/products` - Get all products  
- `GET /api/products/search?q=laptop` - Search products

### Cart
- `POST /api/cart/add` - Add item to cart
- `GET /api/cart/{userId}` - View cart
- `DELETE /api/cart/{userId}/clear` - Empty cart

### Orders
- `POST /api/orders` - Create order (from cart)
- `GET /api/orders/{orderId}` - Get order details
- `GET /api/orders/user/{userId}` - Get order history
- `POST /api/orders/{orderId}/cancel` - Cancel order

### Payments
- `POST /api/payments/create` - Start payment
- `POST /api/webhooks/payment` - Webhook endpoint (auto-called after 3 seconds)

## How Payment Works

When you create a payment, the system:
1. Generates a payment ID
2. Saves payment as PENDING
3. Waits 3 seconds (simulating payment processing)
4. Auto-calls webhook to mark payment as SUCCESS
5. Updates order status to PAID

## Testing

Use the included Postman collection: `E-Commerce-Backend.postman_collection.json`

Basic flow:
1. Create some products
2. Add products to cart
3. Create an order
4. Create payment
5. Wait 3 seconds - order automatically becomes PAID

## Project Structure

```
src/main/java/com/ecommerce/backend/
├── controller/    - API endpoints
├── service/       - Business logic  
├── repository/    - Database access
├── model/         - Data models
└── dto/           - Request/response objects
```
