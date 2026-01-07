# Spring Boot Backend Setup Guide

This guide will help you create a Spring Boot backend for your Ytech e-commerce frontend.

## Prerequisites

- Java 17 or higher
- Maven 3.6+ or Gradle 7+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## Step 1: Create Spring Boot Project

### Option A: Using Spring Initializr (Recommended)

1. Go to [https://start.spring.io/](https://start.spring.io/)
2. Configure:
   - **Project**: Maven or Gradle
   - **Language**: Java
   - **Spring Boot**: 3.2.0 or higher
   - **Group**: `com.ytech`
   - **Artifact**: `ytech-backend`
   - **Packaging**: Jar
   - **Java**: 17 or higher

3. Add Dependencies:
   - **Spring Web** (for REST API)
   - **Spring Data JPA** (for database)
   - **H2 Database** (for in-memory database) OR **PostgreSQL Driver** (for production)
   - **Lombok** (optional, for cleaner code)

4. Click "Generate" and download the project

### Option B: Using Command Line

```bash
curl https://start.spring.io/starter.zip \
  -d dependencies=web,data-jpa,h2 \
  -d type=maven-project \
  -d groupId=com.ytech \
  -d artifactId=ytech-backend \
  -d name=ytech-backend \
  -d description="Ytech E-commerce Backend" \
  -d packageName=com.ytech.backend \
  -d packaging=jar \
  -d javaVersion=17 \
  -o ytech-backend.zip
```

## Step 2: Project Structure

After extracting, your project should look like:

```
ytech-backend/
├── src/
│   ├── main/
│   │   ├── java/com/ytech/backend/
│   │   │   ├── YtechBackendApplication.java
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java
│   │   │   ├── model/
│   │   │   │   └── Product.java
│   │   │   ├── repository/
│   │   │   │   └── ProductRepository.java
│   │   │   └── service/
│   │   │       └── ProductService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql (optional)
│   └── test/
└── pom.xml (or build.gradle)
```

## Step 3: Create Product Model

Create `src/main/java/com/ytech/backend/model/Product.java`:

```java
package com.ytech.backend.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String category; // Phone, iPad, Laptop
    
    @Column(nullable = false)
    private Double price;
    
    @Column(length = 1000)
    private String description;
    
    @Column(length = 500)
    private String image;
    
    @Column(nullable = false)
    private Boolean inStock = true;
    
    @Column
    private Double rating;
}
```

## Step 4: Create Product Repository

Create `src/main/java/com/ytech/backend/repository/ProductRepository.java`:

```java
package com.ytech.backend.repository;

import com.ytech.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
    List<Product> findByNameContainingIgnoreCase(String name);
}
```

## Step 5: Create Product Service (Optional but Recommended)

Create `src/main/java/com/ytech/backend/service/ProductService.java`:

```java
package com.ytech.backend.service;

import com.ytech.backend.model.Product;
import com.ytech.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }
    
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }
    
    public List<Product> getProductsByCategory(String category) {
        return productRepository.findByCategory(category);
    }
    
    public List<Product> searchProducts(String query) {
        return productRepository.findByNameContainingIgnoreCase(query);
    }
}
```

## Step 6: Create Product Controller

Create `src/main/java/com/ytech/backend/controller/ProductController.java`:

```java
package com.ytech.backend.controller;

import com.ytech.backend.model.Product;
import com.ytech.backend.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000") // Allow React app to access
public class ProductController {
    
    @Autowired
    private ProductService productService;
    
    // GET /api/products - Get all products
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }
    
    // GET /api/products/{id} - Get product by ID
    @GetMapping("/products/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        return product.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    // GET /api/products/category/{category} - Get products by category
    @GetMapping("/products/category/{category}")
    public ResponseEntity<List<Product>> getProductsByCategory(@PathVariable String category) {
        List<Product> products = productService.getProductsByCategory(category);
        return ResponseEntity.ok(products);
    }
    
    // GET /api/products/search?q={query} - Search products
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String q) {
        List<Product> products = productService.searchProducts(q);
        return ResponseEntity.ok(products);
    }
}
```

## Step 7: Configure Application Properties

Update `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080

# Database Configuration (H2 - In-Memory)
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# JPA Configuration
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# H2 Console (for testing)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# CORS Configuration (if needed globally)
# spring.web.cors.allowed-origins=http://localhost:3000
```

## Step 8: Add Sample Data (Optional)

Create `src/main/resources/data.sql` to populate database on startup:

```sql
INSERT INTO products (name, category, price, description, image, in_stock, rating) VALUES
('Galaxy S25', 'Phone', 899.99, 'Flagship smartphone with advanced features', '/images/galaxy-s25.jpg', true, 4.8),
('Galaxy S25+', 'Phone', 999.99, 'Premium smartphone with enhanced display', '/images/galaxy-s25-plus.jpg', true, 4.9),
('Galaxy S25 Ultra', 'Phone', 1199.99, 'Ultra-premium smartphone with S Pen', '/images/galaxy-s25-ultra.jpg', true, 4.9),
('iPad Pro 11" M4', 'iPad', 1099.99, 'Professional tablet with M4 chip', '/images/ipad-pro.jpg', true, 4.9),
('HUAWEI MatePad 11.5"', 'iPad', 399.99, '11.5-inch tablet for productivity', '/images/matepad.jpg', true, 4.6),
('HP OmniBook 5', 'Laptop', 899.99, 'Versatile all-in-one laptop', '/images/omnibook-5.jpg', true, 4.6),
('HUAWEI MateBook 14 2023', 'Laptop', 999.99, '14-inch professional laptop', '/images/matebook-14.jpg', true, 4.7);
```

## Step 9: Update pom.xml (Maven) or build.gradle

### For Maven (pom.xml):

```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <optional>true</optional>
    </dependency>
</dependencies>
```

### For Gradle (build.gradle):

```gradle
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-web'
    implementation 'org.springframework.boot:spring-boot-starter-data-jpa'
    runtimeOnly 'com.h2database:h2'
    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'
}
```

## Step 10: Run the Backend

### Using Maven:
```bash
cd ytech-backend
./mvnw spring-boot:run
```

### Using Gradle:
```bash
cd ytech-backend
./gradlew bootRun
```

### Using IDE:
- Right-click on `YtechBackendApplication.java`
- Select "Run" or "Debug"

The backend will start on `http://localhost:8080`

## Step 11: Test the API

### Using Browser:
- Open `http://localhost:8080/api/products`
- You should see JSON response with products

### Using curl:
```bash
curl http://localhost:8080/api/products
```

### Using Postman:
- Create GET request to `http://localhost:8080/api/products`

## Step 12: Connect Frontend to Backend

1. **Update `.env` file** in your React project:
```env
REACT_APP_API_URL=http://localhost:8080/api
```

2. **Restart React app**:
```bash
npm start
```

3. **Verify Connection**:
   - Open browser console
   - Check Network tab
   - Products should load from backend instead of mock data

## Step 13: CORS Configuration (If Needed)

If you encounter CORS errors, add this configuration class:

Create `src/main/java/com/ytech/backend/config/CorsConfig.java`:

```java
package com.ytech.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {
    
    @Bean
    public CorsFilter corsFilter() {
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        CorsConfiguration config = new CorsConfiguration();
        
        config.setAllowCredentials(true);
        config.addAllowedOrigin("http://localhost:3000");
        config.addAllowedHeader("*");
        config.addAllowedMethod("*");
        
        source.registerCorsConfiguration("/**", config);
        return new CorsFilter(source);
    }
}
```

## Production Database Setup (PostgreSQL)

For production, replace H2 with PostgreSQL:

### 1. Update `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ytech_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### 2. Add PostgreSQL dependency:
```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
    <scope>runtime</scope>
</dependency>
```

## Additional Endpoints (Optional)

You can add more endpoints for:
- Creating products (POST)
- Updating products (PUT)
- Deleting products (DELETE)
- User authentication
- Order management
- Cart management

## Troubleshooting

### CORS Errors:
- Make sure `@CrossOrigin` is on controller
- Check CORS configuration
- Verify frontend URL matches allowed origin

### Database Connection:
- Check H2 console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:testdb`
- Username: `sa`
- Password: (empty)

### Port Conflicts:
- Change port in `application.properties`: `server.port=8081`
- Update frontend `.env` accordingly

## Next Steps

1. ✅ Backend is running
2. ✅ Frontend connects to backend
3. ✅ Products load from database
4. 🔄 Add authentication endpoints
5. 🔄 Add cart/order management
6. 🔄 Add user management

Your backend is now ready! 🎉




