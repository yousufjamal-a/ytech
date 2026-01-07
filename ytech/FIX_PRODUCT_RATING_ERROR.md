# Fix: Product Rating Null Error

## Problem
Your backend is crashing with this error:
```
Can not set float field com.ytech.backend.entity.Product.rating to null value
```

## Cause
The `rating` field in your `Product` entity is defined as a primitive `float`, but your database has `NULL` values for some products. Java primitives cannot be `null`.

## Solution
Change the `rating` field from `float` to `Float` (wrapper class) in your Product entity.

## Steps to Fix

### 1. Open Your Product Entity
Location: `C:\Users\L\ytech-backend\backend\src\main\java\com\ytech\backend\entity\Product.java`

### 2. Find the rating field
It probably looks like this:
```java
private float rating;  // ❌ WRONG - primitive type
```

### 3. Change it to:
```java
private Float rating;  // ✅ CORRECT - wrapper class (can be null)
```

### 4. Also check other numeric fields
Make sure all fields that can be null use wrapper types:
- `price` should be `Double` (not `double`)
- `rating` should be `Float` (not `float`)
- `stock` should be `Integer` (not `int`)

## Complete Product Entity Example

```java
package com.ytech.backend.entity;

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
    private String category;
    
    @Column(nullable = false)
    private Double price;  // ✅ Double (wrapper) - can be null
    
    @Column(length = 1000)
    private String description;
    
    @Column(name = "image_url", length = 500)
    private String image;
    
    @Column(name = "in_stock", nullable = false)
    private Boolean inStock = true;
    
    @Column
    private Float rating;  // ✅ Float (wrapper) - can be null
    
    // If you have stock field:
    @Column
    private Integer stock;  // ✅ Integer (wrapper) - can be null
}
```

## After Fixing

1. **Rebuild your project** in IntelliJ:
   - Right-click on project → Maven → Reload Project
   - Or: Build → Rebuild Project

2. **Restart your Spring Boot application**

3. **Test the endpoint**:
   - Go to: `http://localhost:8080/api/products`
   - Should work without errors now!

## Why This Happens

- **Primitive types** (`int`, `float`, `double`, `boolean`) cannot be `null`
- **Wrapper types** (`Integer`, `Float`, `Double`, `Boolean`) can be `null`
- When Hibernate tries to map a `NULL` database value to a primitive field, it throws this error
- Using wrapper types allows `null` values, which is what you need for optional fields

## Quick Checklist

- [ ] Open `Product.java` in your backend project
- [ ] Change `private float rating;` to `private Float rating;`
- [ ] Check `price` is `Double` (not `double`)
- [ ] Rebuild project
- [ ] Restart Spring Boot
- [ ] Test `/api/products` endpoint

That's it! Your backend should work now. 🎉

