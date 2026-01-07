# React Integration Guide for Ytech Backend

This guide will help you connect your React website to the Ytech Spring Boot backend.

## 📋 Backend Information

- **Base URL**: `http://localhost:8080/api`
- **Port**: 8080
- **CORS**: Enabled for `http://localhost:3000` and `http://localhost:5173`

## 🔗 Available API Endpoints

1. **GET /api/products** - Get all products
2. **GET /api/products/{id}** - Get product by ID
3. **GET /api/products/category/{categoryName}** - Get products by category
4. **GET /api/products/{id}/specs** - Get product specifications

## 📦 Product Data Structure

The backend returns products with this structure:
```typescript
{
  id: number;
  name: string;
  price: number;
  category: string | null;
  description: string | null;
  image: string | null;
  inStock: boolean;
  rating: number | null;
}
```

## 🚀 Quick Setup

### Step 1: Install Axios
```bash
npm install axios
```

### Step 2: Copy Integration Files
Copy the following files to your React project:
- `api.js` or `api.ts` (depending on your project type)
- `useProducts.js` or `useProducts.ts` (optional, but recommended)

### Step 3: Use in Your Components

**Option A: Using Custom Hooks (Easiest)**
```jsx
import { useProducts } from './hooks/useProducts';

const ProductsPage = () => {
  const { products, loading, error } = useProducts();
  
  if (loading) return <div>Loading...</div>;
  if (error) return <div>Error: {error}</div>;
  
  return (
    <div>
      {products.map(product => (
        <div key={product.id}>
          <h3>{product.name}</h3>
          <p>${product.price}</p>
        </div>
      ))}
    </div>
  );
};
```

**Option B: Using API Service Directly**
```jsx
import { productAPI } from './services/api';
import { useState, useEffect } from 'react';

const ProductsPage = () => {
  const [products, setProducts] = useState([]);
  
  useEffect(() => {
    productAPI.getAllProducts()
      .then(data => setProducts(data))
      .catch(error => console.error(error));
  }, []);
  
  // ... rest of component
};
```

## 🎯 Available Hooks

- `useProducts()` - Get all products
- `useProduct(productId)` - Get single product
- `useProductsByCategory(categoryName)` - Get products by category
- `useProductSpecs(productId)` - Get product specifications

## 🏃 Starting the Backend

Before using the API, make sure your backend is running:

```bash
cd backend
./mvnw spring-boot:run
```

Or on Windows:
```bash
cd backend
.\mvnw.cmd spring-boot:run
```

The backend will start on `http://localhost:8080`

## 🐛 Troubleshooting

### CORS Issues
- Make sure your React app is running on `localhost:3000` or `localhost:5173`
- If using a different port, update CORS in `ProductController.java`

### Connection Refused
- Ensure backend is running on port 8080
- Check that PostgreSQL is running
- Verify database `ytech_db` exists

### No Data Returned
- Check if database has products
- Verify database connection in backend logs
- Test API directly: `http://localhost:8080/api/products`

