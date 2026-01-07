# Quick Start: Spring Boot Backend

## 1. Create Project at https://start.spring.io/

**Dependencies to add:**
- Spring Web
- Spring Data JPA
- H2 Database
- Lombok (optional)

## 2. Essential Files

### Product.java (Model)
```java
package com.ytech.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String category;
    private Double price;
    private String description;
    private String image;
    private Boolean inStock = true;
    private Double rating;
}
```

### ProductRepository.java
```java
package com.ytech.backend.repository;

import com.ytech.backend.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategory(String category);
}
```

### ProductController.java
```java
package com.ytech.backend.controller;

import com.ytech.backend.model.Product;
import com.ytech.backend.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {
    
    @Autowired
    private ProductRepository repository;
    
    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return repository.findAll();
    }
    
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }
}
```

### application.properties
```properties
server.port=8080
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=update
spring.h2.console.enabled=true
```

### data.sql (Optional - for sample data)
```sql
INSERT INTO products (name, category, price, description, image, in_stock, rating) VALUES
('Galaxy S25', 'Phone', 899.99, 'Flagship smartphone', '/images/galaxy-s25.jpg', true, 4.8),
('iPad Pro', 'iPad', 1099.99, 'Professional tablet', '/images/ipad-pro.jpg', true, 4.9),
('HP OmniBook', 'Laptop', 899.99, 'Versatile laptop', '/images/omnibook.jpg', true, 4.6);
```

## 3. Run Backend

```bash
./mvnw spring-boot:run
```

## 4. Test

Open: http://localhost:8080/api/products

## 5. Connect Frontend

Update `.env` in React project:
```
REACT_APP_API_URL=http://localhost:8080/api
```

Restart React app: `npm start`

Done! ✅




