# Admin Panel Backend Setup

This guide will help you add admin authentication and management endpoints to your Spring Boot backend.

## 📋 Prerequisites

- Spring Boot 3.x
- PostgreSQL (or your database)
- Maven

## 🔧 Step 1: Add Dependencies to `pom.xml`

Add these dependencies to your `pom.xml`:

```xml
<!-- Spring Security -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-security</artifactId>
</dependency>

<!-- JWT -->
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-api</artifactId>
    <version>0.12.3</version>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-impl</artifactId>
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>
<dependency>
    <groupId>io.jsonwebtoken</groupId>
    <artifactId>jjwt-jackson</artifactId>
    <version>0.12.3</version>
    <scope>runtime</scope>
</dependency>
```

## 📁 Step 2: Project Structure

Add these files to your backend:

```
src/main/java/com/ytech/backend/
├── entity/
│   ├── User.java (NEW)
│   ├── Product.java (existing)
│   └── Category.java (existing)
├── repository/
│   ├── UserRepository.java (NEW)
│   ├── ProductRepository.java (existing)
│   └── CategoryRepository.java (existing)
├── service/
│   ├── AdminService.java (NEW)
│   ├── JwtService.java (NEW)
│   └── ProductService.java (existing)
├── controller/
│   ├── AdminController.java (NEW)
│   └── ProductController.java (existing - update)
├── config/
│   ├── SecurityConfig.java (NEW)
│   └── CorsConfig.java (existing - update)
├── dto/
│   ├── LoginRequest.java (NEW)
│   ├── LoginResponse.java (NEW)
│   └── AdminProductRequest.java (NEW)
└── filter/
    └── JwtAuthenticationFilter.java (NEW)
```

## 📝 Step 3: Copy the Code Files

Copy all the Java files from the `backend-code/` directory to your Spring Boot project.

## 🗄️ Step 4: Update Database Schema

Run this SQL to create the `users` table:

```sql
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create default admin user (password: admin123)
INSERT INTO users (username, email, password, role) 
VALUES ('admin', 'admin@ytech.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iwK8pJ/2', 'ADMIN');
```

**Note:** The password hash above is for "admin123". To generate a new hash, use BCrypt.

## ⚙️ Step 5: Update `application.properties`

Add JWT secret key:

```properties
# JWT Configuration
jwt.secret=your-secret-key-change-this-in-production-min-256-bits
jwt.expiration=86400000
```

## 🔐 Step 6: Update CORS Configuration

Update your `CorsConfig.java` to allow admin routes:

```java
config.addAllowedOrigin("http://localhost:3000");
config.addAllowedMethod("*");
config.addAllowedHeader("*");
config.setAllowCredentials(true);
```

## ✅ Step 7: Test the Setup

1. Start your Spring Boot application
2. Test admin login:
   ```bash
   curl -X POST http://localhost:8080/api/admin/login \
     -H "Content-Type: application/json" \
     -d '{"username":"admin","password":"admin123"}'
   ```
3. You should receive a JWT token
4. Use the token to access admin endpoints

## 🚀 Step 8: Frontend Integration

The frontend is already set up! Just:
1. Make sure your backend is running on `http://localhost:8080`
2. Navigate to `http://localhost:3000/admin/login`
3. Login with: `admin` / `admin123`

## 📚 API Endpoints

### Public Endpoints (No Auth Required)
- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/categories` - Get all categories

### Admin Endpoints (Require JWT Token)
- `POST /api/admin/login` - Admin login
- `GET /api/admin/products` - Get all products (admin)
- `POST /api/admin/products` - Create product
- `PUT /api/admin/products/{id}` - Update product
- `DELETE /api/admin/products/{id}` - Delete product
- `GET /api/admin/categories` - Get all categories (admin)
- `POST /api/admin/categories` - Create category
- `PUT /api/admin/categories/{id}` - Update category
- `DELETE /api/admin/categories/{id}` - Delete category

## 🔒 Security Notes

1. **Change the JWT secret** in production
2. **Use HTTPS** in production
3. **Change default admin password** after first login
4. **Implement password reset** functionality
5. **Add rate limiting** for login endpoints
6. **Log admin actions** for audit trail

## 🐛 Troubleshooting

### "Cannot load driver class: org.postgresql.Driver"
- Make sure PostgreSQL dependency is in `pom.xml`
- Check `application.properties` database configuration

### "401 Unauthorized" on admin endpoints
- Check if JWT token is being sent in Authorization header
- Verify token hasn't expired
- Check JWT secret matches in backend

### CORS errors
- Verify `CorsConfig` allows your frontend origin
- Check if credentials are allowed

## 📖 Next Steps

- Add user management (list, edit, delete users)
- Add order management
- Add analytics dashboard
- Add file upload for product images
- Add email notifications

