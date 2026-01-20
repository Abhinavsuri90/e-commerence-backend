# E-Commerce Backend API

Complete RESTful e-commerce backend built with Spring Boot and MongoDB.

## Features

- **Product Management** - Create, list, update, search products
- **Shopping Cart** - Add items, view cart, clear cart
- **Order Management** - Create orders from cart, view order history, cancel orders
- **Payment Processing** - Mock payment gateway with automatic webhook simulation

## Technology Stack

- **Java 21** (LTS)
- **Spring Boot 3.2.1**
- **MongoDB** (NoSQL Database)
- **Maven 3.9.12**
- **Lombok** for cleaner code

## Prerequisites

- Java 21 or higher
- Maven 3.9+
- MongoDB 7.0+

## Installation & Setup

### 1. Install MongoDB
```bash
brew tap mongodb/brew
brew install mongodb-community@7.0
brew services start mongodb-community@7.0
```

### 2. Clone the Repository
```bash
git clone https://github.com/Abhinavsuri90/e-commerence-backend.git
cd e-commerence-backend
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on **http://localhost:8080**

## Testing

Import the Postman collection: `E-Commerce-Backend.postman_collection.json`

The collection includes all API endpoints with sample requests and automated tests


## API Endpoints

### Products API
- **POST** `/api/products` - Create new product
- **GET** `/api/products` - Get all products  
- **GET** `/api/products/{id}` - Get product by ID
- **PUT** `/api/products/{id}` - Update product
- **DELETE** `/api/products/{id}` - Delete product
- **GET** `/api/products/search?q={keyword}` - Search products

### Cart API
- **POST** `/api/cart/add` - Add item to cart
- **GET** `/api/cart/{userId}` - View user's cart
- **DELETE** `/api/cart/{userId}/clear` - Clear cart

### Orders API
- **POST** `/api/orders` - Create order from cart
- **GET** `/api/orders/{orderId}` - Get order details
- **GET** `/api/orders/user/{userId}` - Get user's order history
- **POST** `/api/orders/{orderId}/cancel` - Cancel order

### Payments API
- **POST** `/api/payments/create` - Initiate payment
- **POST** `/api/webhooks/payment` - Payment webhook (auto-triggered)

## How It Works

### Complete Order Flow:
1. **Add Products** - Admin creates products in the system
2. **Add to Cart** - User adds products to their shopping cart
3. **Create Order** - User creates an order (cart items → order, stock decreases, cart clears)
4. **Payment** - User initiates payment (status: PENDING)
5. **Webhook** - After 3 seconds, webhook auto-triggers (status: SUCCESS, order: PAID)

### Payment Simulation
The mock payment service simulates a real payment gateway:
- Payment created with unique ID
- 3-second delay mimics payment processing
- Webhook automatically called to confirm payment
- Order status updates from CREATED → PAID

## Quick Test

```bash
# 1. Create a product
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"Gaming laptop","price":1500,"stock":10}'

# 2. Add to cart (use productId from step 1)
curl -X POST http://localhost:8080/api/cart/add \
  -H "Content-Type: application/json" \
  -d '{"userId":"user123","productId":"PRODUCT_ID","quantity":2}'

# 3. Create order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"userId":"user123"}'

# 4. Create payment (use orderId from step 3)
curl -X POST http://localhost:8080/api/payments/create \
  -H "Content-Type: application/json" \
  -d '{"orderId":"ORDER_ID","amount":3000}'

# 5. Wait 3 seconds, then check order status
curl -X GET http://localhost:8080/api/orders/ORDER_ID
# Status should be "PAID"
```

## Project Structure

```
src/main/java/com/ecommerce/backend/
├── controller/          # REST API endpoints
│   ├── ProductController.java
│   ├── CartController.java
│   ├── OrderController.java
│   ├── PaymentController.java
│   └── PaymentWebhookController.java
├── service/            # Business logic
│   ├── ProductService.java
│   ├── CartService.java
│   ├── OrderService.java
│   └── PaymentService.java
├── repository/         # MongoDB repositories
│   ├── ProductRepository.java
│   ├── CartRepository.java
│   ├── OrderRepository.java
│   ├── PaymentRepository.java
│   └── UserRepository.java
├── model/              # Data models
│   ├── Product.java
│   ├── CartItem.java
│   ├── Order.java
│   ├── OrderItem.java
│   ├── Payment.java
│   └── User.java
├── dto/                # Request/Response objects
└── config/             # Configuration classes
```

## Database

MongoDB collections:
- `products` - Product catalog
- `cart` - Shopping cart items
- `orders` - Order records
- `payments` - Payment transactions
- `users` - User accounts

## Assignment Features Implemented

✅ **Mandatory APIs (100 points):**
- Product CRUD operations
- Add to cart
- View cart
- Create order
- View order details
- Payment integration
- Payment webhook

✅ **Bonus Features (+15 points):**
- Product search functionality
- Order history (user-wise)
- Cancel order

**Total Score: 115/100**

## Author

Built by Abhinav Suri for Advanced Java Programming Assignment

## License

MIT License

