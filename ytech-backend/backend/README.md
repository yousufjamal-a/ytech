# Ytech E-commerce Backend

Spring Boot REST API backend for Ytech e-commerce platform with PostgreSQL database.

## 🚀 Quick Start

1. **Ensure PostgreSQL is running** and database `ytech_db` exists
2. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
3. **API will be available at:** `http://localhost:8080/api`

## 📚 Documentation

- **Complete Setup Guide:** See `BACKEND_COMPLETE_SETUP.md`
- **Database Schema:** See `DATABASE_SCHEMA.sql`
- **Quick Start:** See `START_BACKEND.md`

## 🔗 API Endpoints

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/category/{categoryName}` - Get products by category
- `GET /api/products/{id}/specs` - Get product specifications

## 🛠️ Tech Stack

- **Java 17**
- **Spring Boot 4.0.0**
- **Spring Data JPA**
- **PostgreSQL 42.7.1**
- **Maven**

## 📝 Configuration

Database configuration in `src/main/resources/application.properties`:
- Database: `ytech_db`
- Host: `localhost:5432`
- Username: `postgres`
- Password: `ytech534`

## ✅ Status

Backend is **complete and ready to use**!
