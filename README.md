# Sales & Inventory Management System

A complete, production-ready REST API for Sales and Inventory Management built with Spring Boot, PostgreSQL, and JWT Authentication.

## Features

### Core Modules
- **Authentication & Authorization** - JWT-based authentication with role-based access control (ADMIN, MANAGER, CASHIER)
- **Product Management** - Complete CRUD operations with search, filtering, and low stock alerts
- **Category Management** - Organize products into categories
- **Supplier Management** - Track product suppliers
- **Sales Management** - Create sales with automatic stock reduction and total calculation
- **Dashboard & Reports** - Daily/monthly sales, best-selling products, low stock alerts

### Technical Features
- Clean architecture (Controller → Service → Repository → Entity)
- DTO pattern for data transfer
- Global exception handling
- Input validation with custom error messages
- JWT token-based security
- PostgreSQL with optimized indexes
- Pagination and sorting
- Swagger/OpenAPI documentation
- Transaction management
- Automatic timestamp tracking

## Tech Stack

- **Java 17+**
- **Spring Boot 3.x**
- **Spring Security** with JWT
- **Spring Data JPA**
- **PostgreSQL**
- **Lombok**
- **Maven**
- **Swagger/OpenAPI 3**
- **BCrypt** password encryption

## Prerequisites

- Java 17 or higher
- PostgreSQL 12 or higher
- Maven 3.6+

## Installation & Setup

### Option 1: Using Docker (Recommended)

The easiest way to run the application is using Docker Compose:

```bash
# Start the application and database
docker-compose up -d

# View logs
docker-compose logs -f

# Stop the application
docker-compose down
```

The application will be available at `http://localhost:8080`

For detailed Docker instructions, see [DOCKER_SETUP.md](DOCKER_SETUP.md)

### Option 2: Manual Setup

#### 1. Clone the Repository
```bash
git clone <repository-url>
cd sales_mgmt
```

#### 2. Setup PostgreSQL Database

Create a new database:
```sql
CREATE DATABASE sales_mgmt_db;
```

Run the schema file to create tables:
```bash
psql -U postgres -d sales_mgmt_db -f schema.sql
```

Run the init script to insert sample data:
```bash
psql -U postgres -d sales_mgmt_db -f init-db.sql
```

#### 3. Configure Application

Update `src/main/resources/application.properties` with your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/sales_mgmt_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

#### 4. Build the Project

```bash
./mvnw clean install
```

#### 5. Run the Application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## API Documentation

### Swagger UI
Access interactive API documentation at:
```
http://localhost:8080/swagger-ui.html
```

### Complete API Guide
See [API_DOCUMENTATION.md](API_DOCUMENTATION.md) for detailed endpoint documentation.

## Quick Start

### 1. Login with Default Admin
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "username": "admin",
  "role": "ADMIN"
}
```

### 2. Create a Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "name": "Laptop",
    "description": "High-performance laptop",
    "price": 999.99,
    "quantity": 50,
    "barcode": "LAP001",
    "categoryId": 1,
    "supplierId": 1,
    "lowStockThreshold": 10
  }'
```

### 3. Create a Sale
```bash
curl -X POST http://localhost:8080/api/sales \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer YOUR_TOKEN" \
  -d '{
    "customerName": "John Doe",
    "paymentMethod": "CASH",
    "items": [
      {
        "productId": 1,
        "quantity": 2
      }
    ]
  }'
```

### 4. View Dashboard
```bash
curl -X GET http://localhost:8080/api/dashboard \
  -H "Authorization: Bearer YOUR_TOKEN"
```

## Project Structure

```
src/main/java/com/nziza/sales_mgmt/
├── config/              # Configuration classes
│   └── OpenApiConfig.java
├── controller/          # REST Controllers
│   ├── AuthController.java
│   ├── CategoryController.java
│   ├── DashboardController.java
│   ├── ProductController.java
│   ├── SaleController.java
│   └── SupplierController.java
├── dto/                 # Data Transfer Objects
│   ├── AuthRequest.java
│   ├── AuthResponse.java
│   ├── CategoryDTO.java
│   ├── DashboardResponse.java
│   ├── ProductDTO.java
│   ├── ProductSalesDTO.java
│   ├── RegisterRequest.java
│   ├── SaleItemRequest.java
│   ├── SaleItemResponse.java
│   ├── SaleRequest.java
│   ├── SaleResponse.java
│   └── SupplierDTO.java
├── entity/              # JPA Entities
│   ├── Category.java
│   ├── Product.java
│   ├── Sale.java
│   ├── SaleItem.java
│   ├── Supplier.java
│   └── User.java
├── exception/           # Exception Handling
│   ├── DuplicateResourceException.java
│   ├── ErrorResponse.java
│   ├── GlobalExceptionHandler.java
│   ├── InsufficientStockException.java
│   └── ResourceNotFoundException.java
├── repository/          # JPA Repositories
│   ├── CategoryRepository.java
│   ├── ProductRepository.java
│   ├── SaleItemRepository.java
│   ├── SaleRepository.java
│   ├── SupplierRepository.java
│   └── UserRepository.java
├── security/            # Security Configuration
│   ├── CustomUserDetailsService.java
│   ├── JwtAuthenticationFilter.java
│   ├── JwtUtil.java
│   └── SecurityConfig.java
├── service/             # Business Logic
│   ├── AuthService.java
│   ├── CategoryService.java
│   ├── DashboardService.java
│   ├── ProductService.java
│   ├── SaleService.java
│   └── SupplierService.java
└── SalesMgmtApplication.java
```

## Database Schema

### Tables
- **users** - System users with roles
- **categories** - Product categories
- **suppliers** - Product suppliers
- **products** - Product inventory
- **sales** - Sales transactions
- **sale_items** - Individual items in each sale
- **audit_logs** - System audit trail (optional)

### Key Relationships
- Product → Category (Many-to-One)
- Product → Supplier (Many-to-One)
- Sale → User/Cashier (Many-to-One)
- Sale → SaleItems (One-to-Many)
- SaleItem → Product (Many-to-One)

## Security

### Role-Based Access Control

| Role | Permissions |
|------|-------------|
| **ADMIN** | Full access to all endpoints |
| **MANAGER** | View reports, manage products, categories, suppliers |
| **CASHIER** | Create sales, view products |

### Password Security
- Passwords encrypted using BCrypt
- JWT tokens for stateless authentication
- Token expiration: 24 hours (configurable)

## Business Rules

1. **Stock Management**
   - Stock automatically reduced on sale creation
   - Sales blocked if insufficient stock
   - Low stock alerts when quantity ≤ threshold

2. **Sale Processing**
   - Automatic total calculation
   - Unit price captured from current product price
   - Transactional integrity (all-or-nothing)

3. **Data Validation**
   - Required field validation
   - Format validation (email, etc.)
   - Business rule validation (non-negative prices, etc.)

## Testing

Run tests with:
```bash
./mvnw test
```

## Configuration

Key configuration properties in `application.properties`:

```properties
# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/sales_mgmt_db
spring.datasource.username=postgres
spring.datasource.password=postgres

# JWT
jwt.secret=your-secret-key
jwt.expiration=86400000

# Server
server.port=8080
```

## Default Users

The system comes with three default users:

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| manager | admin123 | MANAGER |
| cashier | admin123 | CASHIER |

**Important:** Change these passwords in production!

## API Endpoints Summary

### Authentication
- `POST /api/auth/register` - Register new user
- `POST /api/auth/login` - Login user

### Products
- `GET /api/products` - List products (paginated)
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/search` - Search products
- `GET /api/products/category/{id}` - Filter by category
- `GET /api/products/low-stock` - Get low stock products
- `POST /api/products` - Create product
- `PUT /api/products/{id}` - Update product
- `DELETE /api/products/{id}` - Delete product

### Categories
- `GET /api/categories` - List all categories
- `GET /api/categories/{id}` - Get category by ID
- `POST /api/categories` - Create category
- `PUT /api/categories/{id}` - Update category
- `DELETE /api/categories/{id}` - Delete category

### Suppliers
- `GET /api/suppliers` - List all suppliers
- `GET /api/suppliers/{id}` - Get supplier by ID
- `POST /api/suppliers` - Create supplier
- `PUT /api/suppliers/{id}` - Update supplier
- `DELETE /api/suppliers/{id}` - Delete supplier

### Sales
- `GET /api/sales` - List sales (paginated)
- `GET /api/sales/{id}` - Get sale by ID
- `POST /api/sales` - Create sale

### Dashboard
- `GET /api/dashboard` - Get dashboard with reports

## Troubleshooting

### Database Connection Issues
- Verify PostgreSQL is running
- Check database credentials in application.properties
- Ensure database exists

### JWT Token Issues
- Token expires after 24 hours - login again
- Ensure Bearer token is included in Authorization header
- Check token format: `Bearer <token>`

### Build Issues
- Ensure Java 17+ is installed
- Run `./mvnw clean install` to rebuild
- Check Maven dependencies

## Future Enhancements

- PDF receipt generation
- Excel export for sales reports
- Email notifications for low stock
- Audit logging
- Multi-currency support
- Barcode scanning integration
- Real-time inventory updates

## License

This project is licensed under the MIT License.

## Support

For issues and questions, please create an issue in the repository.
