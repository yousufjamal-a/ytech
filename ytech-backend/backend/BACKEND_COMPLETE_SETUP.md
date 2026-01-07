# ✅ Spring Boot + PostgreSQL Backend - Complete Setup Guide

## 📋 Overview

Your Spring Boot backend is **fully configured** and ready to use with PostgreSQL. This guide will help you run and test it.

## 🗄️ Database Setup

### Step 1: Create PostgreSQL Database

1. Open PostgreSQL (pgAdmin or psql command line)
2. Create the database:

```sql
CREATE DATABASE ytech_db;
```

3. Run the schema script (optional - if tables don't exist):

```sql
-- Open DATABASE_SCHEMA.sql and run it in pgAdmin or psql
```

Or manually create tables using the SQL in `DATABASE_SCHEMA.sql`

### Step 2: Verify Database Connection

The application is configured to connect to:
- **Database:** `ytech_db`
- **Host:** `localhost`
- **Port:** `5432`
- **Username:** `postgres`
- **Password:** `ytech534`

**To change these settings**, edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ytech_db
spring.datasource.username=postgres
spring.datasource.password=ytech534
```

## 🚀 Running the Backend

### Option 1: Using IntelliJ IDEA (Recommended)

1. Open the project in IntelliJ IDEA
2. Right-click on `YtechBackendApplication.java`
3. Select **Run 'YtechBackendApplication'**
4. Wait for "Started YtechBackendApplication" message

### Option 2: Using Maven Command Line

```bash
cd c:/Users/L/ytech-backend/backend
./mvnw spring-boot:run
```

Or on Windows:
```bash
cd c:\Users\L\ytech-backend\backend
mvnw.cmd spring-boot:run
```

### Option 3: Build and Run JAR

```bash
./mvnw clean package
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

## ✅ Verify Backend is Running

Once started, you should see:
```
Started YtechBackendApplication in X.XXX seconds
```

Test the API:
- Open browser: `http://localhost:8080/api/products`
- Should return JSON array (empty if no data, or products if data exists)

## 📡 API Endpoints

### 1. Get All Products
```
GET http://localhost:8080/api/products
```

### 2. Get Product by ID
```
GET http://localhost:8080/api/products/{id}
```

### 3. Get Products by Category
```
GET http://localhost:8080/api/products/category/{categoryName}
```
Examples:
- `/api/products/category/phone`
- `/api/products/category/tablets`
- `/api/products/category/laptop`
- `/api/products/category/monitor`

### 4. Get Product Specifications
```
GET http://localhost:8080/api/products/{id}/specs
```

## 🔧 Project Structure

```
backend/
├── src/
│   ├── main/
│   │   ├── java/com/ytech/backend/
│   │   │   ├── YtechBackendApplication.java    # Main application
│   │   │   ├── controller/
│   │   │   │   └── ProductController.java      # REST API endpoints
│   │   │   ├── entity/
│   │   │   │   ├── Product.java                # Product entity
│   │   │   │   ├── Category.java                # Category entity
│   │   │   │   └── ProductSpec.java             # ProductSpec entity
│   │   │   └── repository/
│   │   │       ├── ProductRepository.java       # Product repository
│   │   │       ├── CategoryRepository.java     # Category repository
│   │   │       └── ProductSpecRepository.java   # ProductSpec repository
│   │   └── resources/
│   │       └── application.properties           # Configuration
│   └── test/
├── pom.xml                                       # Maven dependencies
└── DATABASE_SCHEMA.sql                           # Database schema
```

## 📊 Database Tables

### 1. `categories`
- `id` (SERIAL PRIMARY KEY)
- `name` (VARCHAR, UNIQUE)

### 2. `products`
- `id` (SERIAL PRIMARY KEY)
- `name` (VARCHAR)
- `price` (DECIMAL)
- `category_id` (INTEGER, FK to categories)
- `description` (TEXT)
- `image` (VARCHAR)
- `in_stock` (BOOLEAN)
- `rating` (DECIMAL)

### 3. `product_specs`
- `id` (SERIAL PRIMARY KEY)
- `product_id` (INTEGER, FK to products)
- `spec_key` (VARCHAR)
- `spec_value` (TEXT)

## 🔄 Connecting Frontend to Backend

Your frontend is already configured to use the backend:

1. **Frontend API URL:** `http://localhost:8080/api`
2. **CORS:** Already configured in `ProductController.java` for:
   - `http://localhost:3000` (React default)
   - `http://localhost:5173` (Vite default)

3. **Frontend will automatically:**
   - Try to fetch from backend first
   - Fall back to mock data if backend is unavailable

## 🐛 Troubleshooting

### Error: "Cannot load driver class: org.postgresql.Driver"
- **Solution:** PostgreSQL driver is already in `pom.xml`. Reload Maven project in IntelliJ.

### Error: "Connection refused" or "Connection to localhost:5432 refused"
- **Solution:** 
  1. Make sure PostgreSQL is running
  2. Check if database `ytech_db` exists
  3. Verify username/password in `application.properties`

### Error: "Table does not exist"
- **Solution:** Run the SQL script in `DATABASE_SCHEMA.sql` to create tables

### Port 8080 already in use
- **Solution:** Change port in `application.properties`:
  ```properties
  server.port=8081
  ```
  Then update frontend API URL accordingly.

## 📝 Next Steps

1. ✅ Backend is ready
2. ✅ Database schema is defined
3. ⏭️ **Add sample data** to PostgreSQL (optional)
4. ⏭️ **Test API endpoints** using Postman or browser
5. ⏭️ **Frontend will automatically connect** when backend is running

## 🎉 You're All Set!

Your Spring Boot + PostgreSQL backend is complete and ready to use. The frontend will automatically connect to it when it's running.

