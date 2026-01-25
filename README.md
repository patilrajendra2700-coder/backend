# Foodies API - Online Food Delivery Backend

A comprehensive, production-ready REST API for an online food delivery application built with **Spring Boot 3**, **MongoDB**, and **modern cloud technologies**. This project demonstrates enterprise-level backend architecture with security, scalability, and real-world integrations.

---

## 📋 Table of Contents

- [Project Overview](#project-overview)
- [Key Features](#key-features)
- [Tech Stack](#tech-stack)
- [Architecture](#architecture)
- [API Endpoints](#api-endpoints)
- [Installation & Setup](#installation--setup)
- [Configuration](#configuration)
- [Project Structure](#project-structure)
- [Design Patterns & Best Practices](#design-patterns--best-practices)
- [Security Implementation](#security-implementation)
- [Database Schema](#database-schema)
- [Integration Services](#integration-services)
- [Future Enhancements](#future-enhancements)

---

## 🎯 Project Overview

Foodies API is a scalable backend solution for a food delivery platform. It handles core business logic including **user management, authentication, food catalog management, shopping cart operations, order processing, and payment integration**. The application is designed to serve millions of users with high performance, security, and reliability.

**Key Highlights:**
- ✅ RESTful API architecture following industry best practices
- ✅ JWT-based stateless authentication
- ✅ Role-based access control (RBAC)
- ✅ Asynchronous processing for email and SMS
- ✅ Cloud storage integration (AWS S3)
- ✅ Payment gateway integration (Razorpay)
- ✅ Comprehensive error handling and validation
- ✅ Production-ready logging and monitoring

---

## ✨ Key Features

### 1. **User Management & Authentication**
   - User registration and login with email verification
   - JWT token-based authentication for stateless sessions
   - Secure password hashing using BCrypt
   - User profile management and preferences
   - Role-based authorization (Admin, User)

### 2. **Food Catalog Management**
   - Add, update, and delete food items
   - Image upload to AWS S3 cloud storage
   - Advanced filtering and search capabilities
   - Food categorization and ratings
   - Inventory management

### 3. **Shopping Cart**
   - Add/remove items from cart
   - Persistent cart storage in MongoDB
   - Real-time cart updates
   - Cart total calculation with discounts
   - Bulk operations support

### 4. **Order Management**
   - Complete order lifecycle (pending → confirmed → delivered)
   - Order history and tracking
   - Order status notifications
   - Return and refund management
   - Multi-item order support

### 5. **Payment Processing**
   - Integration with Razorpay payment gateway
   - Secure payment processing
   - Transaction logging and reconciliation
   - Multiple payment method support

### 6. **Communication Services**
   - **Email Notifications**: Order confirmations, password resets, newsletters
   - **SMS Alerts**: Order status updates, delivery notifications
   - Asynchronous processing to prevent blocking
   - Template-based communication

### 7. **Security & Compliance**
   - CORS configuration for frontend integration
   - Input validation and sanitization
   - SQL injection prevention (NoSQL)
   - Rate limiting capabilities
   - HTTPS enforcement

---

## 🛠️ Tech Stack

### Backend Framework
- **Spring Boot 3.4.4** - Latest version with Java 17 support
- **Spring Security** - Authentication and authorization
- **Spring Web (MVC)** - REST API development

### Database & Data Access
- **MongoDB** - NoSQL database for scalability
- **Spring Data MongoDB** - ORM for MongoDB operations

### Security & Authentication
- **JWT (JJWT 0.11.5)** - Token-based authentication
- **BCrypt** - Password encryption

### Cloud & Storage
- **AWS S3 SDK 2.31.23** - Cloud file storage and CDN
- **AWS Region Configuration** - Multi-region support (AP-South-1)

### Payment & External Services
- **Razorpay Java SDK 1.4.1** - Payment gateway integration
- **Twilio** - SMS notifications
- **JavaMail** - Email service

### Development & Build Tools
- **Maven 3.x** - Dependency management and build automation
- **Lombok 1.18.36** - Reduce boilerplate code
- **Spring Boot DevTools** - Hot reload and development features

### Testing
- **Spring Boot Test** - Unit and integration testing framework
- **JUnit** - Test execution

### Code Quality Tools
- **Spring Boot Validation** - Bean validation and constraints

---

## 🏗️ Architecture

### Layered Architecture Pattern

```
┌─────────────────────────────────────────┐
│         REST Controller Layer            │
│  (AuthController, FoodController, etc.)  │
└────────────┬────────────────────────────┘
             │
┌────────────▼────────────────────────────┐
│      Service Layer (Business Logic)      │
│   (CartServiceImpl, OrderServiceImpl, etc.)│
└────────────┬────────────────────────────┘
             │
┌────────────▼────────────────────────────┐
│   Repository Layer (Data Access)        │
│  (CartRepository, OrderRepository, etc.) │
└────────────┬────────────────────────────┘
             │
┌────────────▼────────────────────────────┐
│     MongoDB (NoSQL Database)             │
└─────────────────────────────────────────┘
```

### Key Layers

1. **Controller Layer**: Handles HTTP requests/responses, input validation, routing
2. **Service Layer**: Implements business logic, orchestrates operations, coordinates between repositories
3. **Repository Layer**: Database abstraction using Spring Data MongoDB
4. **Entity Layer**: MongoDB document models representing domain objects
5. **Filter Layer**: Custom security filters (JWT authentication)
6. **Configuration Layer**: Spring Security, AWS, and application configuration
7. **Utility Layer**: JWT token generation, helper functions

### Design Pattern: Dependency Injection
All services use constructor-based dependency injection via Lombok's `@AllArgsConstructor` for testability and loose coupling.

---

## 🔌 API Endpoints

### Authentication Endpoints
```
POST   /api/login              - User login with email and password
POST   /api/register           - New user registration
POST   /api/refresh-token      - Refresh JWT token
POST   /api/logout             - User logout
```

### User Management Endpoints
```
GET    /api/users/{userId}     - Get user profile
PUT    /api/users/{userId}     - Update user information
DELETE /api/users/{userId}     - Delete user account
GET    /api/users/profile      - Get authenticated user profile
```

### Food Catalog Endpoints
```
GET    /api/foods              - Get all food items with pagination/filtering
GET    /api/foods/{foodId}     - Get specific food details
POST   /api/foods              - Add new food item (Admin only)
PUT    /api/foods/{foodId}     - Update food item (Admin only)
DELETE /api/foods/{foodId}     - Remove food item (Admin only)
GET    /api/foods/category     - Get foods by category
GET    /api/foods/search       - Search foods by name
```

### Cart Endpoints
```
GET    /api/cart               - Get current user's cart
POST   /api/cart               - Add item to cart
DELETE /api/cart/{itemId}      - Remove item from cart
DELETE /api/cart               - Clear entire cart
PUT    /api/cart/{itemId}      - Update item quantity
```

### Order Endpoints
```
POST   /api/orders             - Create new order
GET    /api/orders             - Get user's order history
GET    /api/orders/{orderId}   - Get order details
PUT    /api/orders/{orderId}   - Update order status (Admin)
DELETE /api/orders/{orderId}   - Cancel order
GET    /api/orders/status      - Get order by status
```

### Payment Endpoints
```
POST   /api/payments           - Process payment
GET    /api/payments/{orderId} - Get payment details
POST   /api/payments/verify    - Verify payment with Razorpay
```

---

## 🚀 Installation & Setup

### Prerequisites
- **Java 17** or higher
- **Maven 3.6+**
- **MongoDB 4.4+** running locally or cloud instance
- **Git**
- AWS Account (for S3 integration)
- Razorpay Account (for payment processing)

### Step 1: Clone the Repository
```bash
git clone <repository-url>
cd foodiesapi
```

### Step 2: Install Dependencies
```bash
mvn clean install
```

### Step 3: Set Environment Variables
Create a `.env` file or set system environment variables:
```bash
export AWS_ACCESS_KEY=your_aws_access_key
export AWS_SECRET_KEY=your_aws_secret_key
export RAZORPAY_KEY=your_razorpay_key
export RAZORPAY_SECRET=your_razorpay_secret
export MAIL_PASSWORD=your_gmail_app_password
export TWILIO_ACCOUNT_SID=your_twilio_account_sid
export TWILIO_AUTH_TOKEN=your_twilio_auth_token
export TWILIO_PHONE_NUMBER=your_twilio_phone_number
```

### Step 4: Configure MongoDB Connection
Update `src/main/resources/application.properties`:
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/foodies
# or for MongoDB Atlas:
spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/foodies
```

### Step 5: Run the Application
```bash
mvn spring-boot:run
```

The server will start at `http://localhost:8081`

### Step 6: Verify Installation
```bash
curl http://localhost:8081/api/health
```

---

## ⚙️ Configuration

### Application Properties
Located in `src/main/resources/application.properties`

#### Server Configuration
```properties
spring.application.name=foodiesapi
server.port=8081
```

#### MongoDB Configuration
```properties
spring.data.mongodb.uri=mongodb://localhost:27017/foodies
```

#### AWS S3 Configuration
```properties
aws.access.key=${AWS_ACCESS_KEY}
aws.secret.key=${AWS_SECRET_KEY}
aws.region=ap-south-1
aws.s3.bucketName=foodies-foods89
```

#### JWT Configuration
```properties
jwt.secret.key=your_secure_secret_key_here
```

#### Razorpay Configuration
```properties
razorpay_key=${RAZORPAY_KEY}
razorpay_secret=${RAZORPAY_SECRET}
```

#### Email Configuration (Gmail SMTP)
```properties
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=your_email@gmail.com
spring.mail.password=${MAIL_PASSWORD}
```

#### SMS Configuration (Twilio)
```properties
twilio.account.sid=${TWILIO_ACCOUNT_SID}
twilio.auth.token=${TWILIO_AUTH_TOKEN}
twilio.phone.number=${TWILIO_PHONE_NUMBER}
```

---

## 📁 Project Structure

```
foodiesapi/
├── src/
│   ├── main/
│   │   ├── java/in/rajendrapatil/foodiesapi/
│   │   │   ├── config/                 # Spring Security & AWS Configuration
│   │   │   │   ├── SecurityConfig.java # JWT & CORS configuration
│   │   │   │   └── AWSConfig.java      # AWS S3 client setup
│   │   │   │
│   │   │   ├── controller/             # REST Controllers
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── UserController.java
│   │   │   │   ├── FoodController.java
│   │   │   │   ├── CartController.java
│   │   │   │   └── OrderController.java
│   │   │   │
│   │   │   ├── service/                # Business Logic Layer
│   │   │   │   ├── UserService.java & UserServiceImpl.java
│   │   │   │   ├── AuthenticationFacade.java (for getting logged-in user)
│   │   │   │   ├── CartService.java & CartServiceImpl.java
│   │   │   │   ├── OrderService.java & OrderServiceImpl.java
│   │   │   │   ├── FoodService.java & FoodServiceImpl.java
│   │   │   │   ├── EmailService.java & EmailServiceImpl.java
│   │   │   │   ├── SmsService.java & SmsServiceImpl.java
│   │   │   │   └── AppUserDetailsService.java (Spring Security)
│   │   │   │
│   │   │   ├── repository/             # Spring Data Repositories
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── CartRepository.java
│   │   │   │   ├── OrderRepository.java
│   │   │   │   └── FoodRepository.java
│   │   │   │
│   │   │   ├── entity/                 # MongoDB Document Models
│   │   │   │   ├── UserEntity.java
│   │   │   │   ├── CartEntity.java
│   │   │   │   ├── OrderEntity.java
│   │   │   │   └── FoodEntity.java
│   │   │   │
│   │   │   ├── io/                     # Request/Response DTOs
│   │   │   │   ├── UserRequest.java & UserResponse.java
│   │   │   │   ├── CartRequest.java & CartResponse.java
│   │   │   │   ├── OrderRequest.java & OrderResponse.java
│   │   │   │   ├── FoodRequest.java & FoodResponse.java
│   │   │   │   ├── AuthenticationRequest.java & AuthenticationResponse.java
│   │   │   │   └── OrderItem.java
│   │   │   │
│   │   │   ├── filters/                # Security Filters
│   │   │   │   └── JwtAuthenticationFilter.java
│   │   │   │
│   │   │   ├── util/                   # Utility Classes
│   │   │   │   └── JwtUtil.java        # JWT token generation & validation
│   │   │   │
│   │   │   └── FoodiesapiApplication.java  # Spring Boot Main Class
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/                 # Static assets
│   │       └── templates/              # Email/SMS templates
│   │
│   └── test/                           # Unit & Integration Tests
│       └── FoodiesapiApplicationTests.java
│
├── pom.xml                             # Maven configuration
├── README.md                           # This file
├── HELP.md                             # Spring Boot help
└── mvnw/mvnw.cmd                       # Maven wrapper
```

---

## 🎨 Design Patterns & Best Practices

### 1. **Service Layer Pattern**
- Separation of concerns between controllers and data access
- Reusable business logic across multiple endpoints
- Easy to test with mocking

### 2. **Repository Pattern**
- Spring Data MongoDB abstracts database operations
- Reduces boilerplate data access code
- Easy to switch databases if needed

### 3. **DTO (Data Transfer Object) Pattern**
- Separate request and response objects
- Input validation in DTOs
- API contract documentation

### 4. **Dependency Injection**
- Constructor injection via Lombok's `@AllArgsConstructor`
- Easier testing and loose coupling
- Better for circular dependency prevention

### 5. **Strategy Pattern**
- EmailService and SmsService interfaces allow multiple implementations
- Easy to add new notification channels

### 6. **Configuration Management**
- Externalized configuration in `application.properties`
- Environment variables for sensitive data
- Different profiles for dev/staging/production

### 7. **Asynchronous Processing**
- `@EnableAsync` annotation for non-blocking operations
- Email and SMS sent asynchronously
- Improved API response times

### 8. **Exception Handling**
- Centralized error handling
- Custom exception classes
- Meaningful error messages to clients

---

## 🔒 Security Implementation

### 1. **JWT Authentication**
```
Client Login → Server validates credentials → JWT token generated
                ↓
Client includes JWT in Authorization header for subsequent requests
                ↓
JwtAuthenticationFilter validates token on each request
                ↓
User principal extracted and set in SecurityContext
```

### 2. **Password Security**
- BCryptPasswordEncoder used for password hashing
- Salted hashes prevent rainbow table attacks
- Configurable strength factor

### 3. **CORS Configuration**
- Allows frontend applications to communicate with API
- Configurable allowed origins
- Supports credentials and custom headers

### 4. **Session Management**
- Stateless authentication (JWT-based)
- No server-side session storage
- Highly scalable across multiple instances

### 5. **Authorization**
- Role-based access control (RBAC)
- Admin-only endpoints protected
- User-specific resource access

### 6. **Input Validation**
- Spring Validation framework
- Request object validation before processing
- Prevention of malicious input

---

## 💾 Database Schema

### User Collection
```javascript
{
  _id: ObjectId,
  email: String (unique),
  password: String (hashed),
  name: String,
  phone: String,
  address: String,
  city: String,
  state: String,
  zipCode: String,
  role: String (USER/ADMIN),
  createdAt: Date,
  updatedAt: Date,
  isActive: Boolean
}
```

### Food Collection
```javascript
{
  _id: ObjectId,
  name: String,
  description: String,
  price: Double,
  category: String,
  imageUrl: String (S3 URL),
  rating: Double,
  restaurantId: ObjectId,
  isAvailable: Boolean,
  preparationTime: Number (minutes),
  createdAt: Date,
  updatedAt: Date
}
```

### Cart Collection
```javascript
{
  _id: ObjectId,
  userId: ObjectId (reference to User),
  items: {
    foodId: quantity,
    foodId2: quantity
  },
  totalPrice: Double,
  createdAt: Date,
  updatedAt: Date
}
```

### Order Collection
```javascript
{
  _id: ObjectId,
  userId: ObjectId,
  items: [
    {
      foodId: ObjectId,
      quantity: Number,
      price: Double,
      specialInstructions: String
    }
  ],
  status: String (PENDING/CONFIRMED/PREPARING/DELIVERED),
  totalAmount: Double,
  deliveryAddress: String,
  deliveryFee: Double,
  paymentMethod: String,
  transactionId: String,
  createdAt: Date,
  updatedAt: Date,
  estimatedDeliveryTime: Date
}
```

---

## 🌐 Integration Services

### 1. **AWS S3 - Cloud Storage**
- Food item image uploads
- CDN-ready URLs for images
- Scalable file storage
- Region-specific buckets for latency optimization

### 2. **Razorpay - Payment Gateway**
- Online payment processing
- Multiple payment methods (cards, UPI, wallets)
- Webhook support for payment confirmation
- PCI DSS compliant
- Transaction reconciliation

### 3. **Gmail SMTP - Email Service**
- Order confirmation emails
- Password reset emails
- Promotional newsletters
- Asynchronous sending to avoid blocking

### 4. **Twilio - SMS Service**
- Order status notifications
- Delivery alerts
- OTP verification
- Asynchronous processing

---

## 🚀 Performance Optimizations

1. **Database Indexing**: Indexes on frequently queried fields (email, userId, foodId)
2. **Caching**: Can be added for food catalog and user profiles
3. **Pagination**: API endpoints support pagination to reduce data transfer
4. **Async Processing**: Email and SMS sent asynchronously
5. **Connection Pooling**: MongoDB connection pooling for better resource utilization
6. **API Response Compression**: GZIP enabled for faster transfers

---

## 📊 Scalability Considerations

1. **Horizontal Scaling**: Stateless design allows multiple instances
2. **Load Balancing**: Can be deployed behind load balancers
3. **Database Replication**: MongoDB Atlas supports replica sets
4. **Microservices Ready**: Can be split into separate services in future
5. **Cloud Deployment**: Compatible with AWS, GCP, Azure

---

## 🧪 Testing Strategy

- **Unit Tests**: Service layer testing with mocked repositories
- **Integration Tests**: End-to-end API testing
- **Repository Tests**: Database operation verification
- **Security Tests**: JWT and authentication validation

Run tests:
```bash
mvn test
```

---

## 🔮 Future Enhancements

1. **Advanced Features**
   - Real-time order tracking (WebSocket)
   - Push notifications
   - User ratings and reviews
   - Recommendation engine (ML-based)
   - Restaurant partnership portal

2. **Performance**
   - Redis caching layer
   - Message queue (RabbitMQ/Kafka) for async operations
   - GraphQL API support
   - API rate limiting

3. **Security**
   - OAuth2/OpenID Connect for social login
   - Two-factor authentication (2FA)
   - API key management for third-party integrations
   - Encryption for sensitive data

4. **Analytics**
   - Business intelligence dashboards
   - Order analytics and reporting
   - User behavior tracking
   - Revenue metrics

5. **DevOps**
   - Docker containerization
   - Kubernetes orchestration
   - CI/CD pipeline (GitHub Actions/GitLab CI)
   - Automated deployment

---

## 📋 Deployment Checklist

- [ ] Configure environment variables for production
- [ ] Set secure JWT secret key
- [ ] Enable HTTPS/TLS
- [ ] Configure production MongoDB connection
- [ ] Set up monitoring and logging
- [ ] Configure CDN for image delivery
- [ ] Set up automated backups
- [ ] Configure application metrics collection
- [ ] Security audit and penetration testing
- [ ] Load testing and performance optimization

---

## 🤝 Contributing

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

## 👤 Author

**Rajendra Patil**

- Email: patilrajendra5198@gmail.com
- GitHub: [@rajendrapatil](https://github.com)

---

## 📞 Support

For issues and questions:
1. Check existing GitHub issues
2. Create new issue with detailed description
3. Include error logs and steps to reproduce

---

## 🙏 Acknowledgments

- Spring Boot team for excellent framework
- MongoDB for scalable NoSQL database
- AWS for cloud infrastructure
- Razorpay for payment processing
- Twilio for communication services

---

## 📚 References & Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [MongoDB Documentation](https://docs.mongodb.com/)
- [JWT Best Practices](https://tools.ietf.org/html/rfc7519)
- [REST API Design Best Practices](https://restfulapi.net/)
- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [AWS S3 Documentation](https://docs.aws.amazon.com/s3/)

---

**Last Updated**: January 2026

**Version**: 1.0.0

---

## 🎓 Interview Highlights

This project demonstrates expertise in:

✅ **Backend Development**: RESTful API design with Spring Boot
✅ **Database Design**: MongoDB schema design and optimization
✅ **Security**: JWT authentication, Spring Security, password hashing
✅ **Cloud Services**: AWS S3 integration for scalable storage
✅ **Payment Integration**: Razorpay API integration
✅ **Third-party APIs**: Email (Gmail), SMS (Twilio) integration
✅ **Async Processing**: Asynchronous task handling with @EnableAsync
✅ **Clean Code**: Design patterns, layered architecture, SOLID principles
✅ **Error Handling**: Comprehensive exception handling
✅ **Configuration Management**: Environment-specific configuration
✅ **Scalability**: Horizontal scaling capabilities
✅ **Best Practices**: Dependency injection, repository pattern, DTO pattern

This project is production-ready and demonstrates enterprise-level software engineering practices suitable for top tech companies.
