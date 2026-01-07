# Admin Panel - Quick Start Guide

## ✅ Frontend is Ready!

The admin panel frontend is fully implemented and ready to use. Here's what's included:

### Features
- ✅ Admin login page (`/admin/login`)
- ✅ Admin dashboard with statistics
- ✅ Product management (Create, Read, Update, Delete)
- ✅ Category management (Create, Read, Update, Delete)
- ✅ Protected routes (requires authentication)
- ✅ JWT token-based authentication
- ✅ Responsive Material UI design

### Default Credentials
- **Username:** `admin`
- **Password:** `admin123`

## 🚀 Quick Start

### Option 1: Test Frontend Only (Mock Mode)
1. Start your frontend:
   ```bash
   npm start
   ```
2. Navigate to: `http://localhost:3000/admin/login`
3. Login with: `admin` / `admin123`
4. The frontend will work in mock mode (no backend required)

### Option 2: Full Setup (Frontend + Backend)

#### Step 1: Set Up Backend
1. Follow the instructions in `BACKEND_ADMIN_SETUP.md`
2. Copy all files from `backend-code/` to your Spring Boot project
3. Run the SQL script: `backend-code/CREATE_ADMIN_USER.sql`
4. Start your Spring Boot backend on port 8080

#### Step 2: Start Frontend
1. Start your frontend:
   ```bash
   npm start
   ```
2. Navigate to: `http://localhost:3000/admin/login`
3. Login with: `admin` / `admin123`

## 📁 Files Created

### Frontend Files
- `src/context/AdminContext.jsx` - Admin authentication context
- `src/pages/AdminLogin.jsx` - Admin login page
- `src/pages/AdminDashboard.jsx` - Main admin dashboard
- `src/components/admin/AdminProducts.jsx` - Product management
- `src/components/admin/AdminCategories.jsx` - Category management
- `src/components/admin/ProtectedRoute.jsx` - Route protection

### Backend Files (in `backend-code/` folder)
- `User.java` - User entity
- `UserRepository.java` - User repository
- `AdminController.java` - Admin API endpoints
- `AdminService.java` - Admin business logic
- `JwtService.java` - JWT token service
- `SecurityConfig.java` - Spring Security configuration
- `JwtAuthenticationFilter.java` - JWT authentication filter
- `LoginRequest.java` - Login DTO
- `LoginResponse.java` - Login response DTO
- `CREATE_ADMIN_USER.sql` - Database setup script

## 🎯 Admin Panel Routes

- `/admin/login` - Admin login page
- `/admin/dashboard` - Admin dashboard (protected)
- `/admin/dashboard` → Products tab - Manage products
- `/admin/dashboard` → Categories tab - Manage categories

## 🔧 Configuration

### Environment Variables (Optional)
Create a `.env` file in your frontend root:
```env
REACT_APP_API_URL=http://localhost:8080/api
```

If not set, it defaults to `http://localhost:8080/api`.

## 📝 Next Steps

1. **Set up backend** - Follow `BACKEND_ADMIN_SETUP.md`
2. **Change default password** - Create a password reset feature
3. **Add more features:**
   - User management
   - Order management
   - Analytics dashboard
   - Image upload for products
   - Bulk operations

## 🐛 Troubleshooting

### "Cannot connect to backend"
- Make sure Spring Boot is running on port 8080
- Check CORS configuration in backend
- Verify `REACT_APP_API_URL` in frontend

### "401 Unauthorized"
- Check if JWT token is being sent
- Verify token hasn't expired
- Check backend security configuration

### "Admin login fails"
- Verify admin user exists in database
- Check password hash matches
- Run `CREATE_ADMIN_USER.sql` again

## 📚 Documentation

- `BACKEND_ADMIN_SETUP.md` - Complete backend setup guide
- `backend-code/` - All backend Java files
- Frontend code is in `src/pages/` and `src/components/admin/`

Enjoy your new admin panel! 🎉

