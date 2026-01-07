# YTech E-Commerce Platform

A full-stack e-commerce application for selling electronics and technology products, built with React and Spring Boot.

## 🚀 Features

- **Product Catalog**: Browse and search through various tech products
- **Product Variants**: Select different storage options and configurations
- **Shopping Cart**: Add products to cart and manage quantities
- **Order Management**: Place orders and view order history
- **Admin Panel**: Manage products, categories, and inventory
- **Responsive Design**: Modern, premium UI with dark mode support

## 🛠️ Tech Stack

### Frontend
- **React** - UI framework
- **React Router** - Navigation
- **Axios** - HTTP client
- **CSS3** - Styling with modern design patterns

### Backend
- **Spring Boot** - Java framework
- **PostgreSQL** - Database
- **Spring Data JPA** - ORM
- **Maven** - Dependency management

## 📦 Project Structure

```
ytech-project/
├── ytech/              # React frontend
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   └── data/
│   └── public/
├── ytech-backend/      # Spring Boot backend
│   └── src/
│       └── main/
│           ├── java/
│           └── resources/
└── ytech.sql          # Database schema
```

## 🚦 Getting Started

### Prerequisites
- Node.js (v14 or higher)
- Java 17 or higher
- PostgreSQL
- Maven

### Frontend Setup

```bash
cd ytech
npm install
npm start
```

The frontend will run on `http://localhost:3000`

### Backend Setup

1. Create a PostgreSQL database named `ytech`
2. Update database credentials in `application.properties`
3. Run the backend:

```bash
cd ytech-backend
mvn spring-boot:run
```

The backend API will run on `http://localhost:8080`

### Database Setup

Import the database schema:
```bash
psql -U your_username -d ytech -f ytech.sql
```

## 🔧 Configuration

### Backend Configuration
Update `ytech-backend/src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/ytech
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Frontend Configuration
The frontend is configured to connect to the backend at `http://localhost:8080`. Update the API base URL in `src/services/api.js` if needed.

## 📱 Features Overview

### Customer Features
- Browse products by category
- Search and filter products
- View detailed product information
- Select product variants (storage, color, etc.)
- Add items to shopping cart
- Place orders
- View order history

### Admin Features
- Add, edit, and delete products
- Manage product categories
- View and manage orders
- Database management tools

## 🎨 Design

The application features a modern, premium design with:
- Dark mode UI
- Smooth animations and transitions
- Responsive layout for all devices
- Glassmorphism effects
- Rich color palette

## 📄 License

This project is private and proprietary.

## 👥 Author

YTech Development Team

---

**Note**: Make sure to configure your database connection and environment variables before running the application.
