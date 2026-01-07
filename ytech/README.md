# Ytech - E-Commerce Platform

A modern e-commerce platform built with React and Material UI, connected to a Spring Boot backend.

## Features

✅ **Home Page** - Displays featured products fetched from Spring Boot backend  
✅ **Firebase Authentication** - User login and signup with email/password  
✅ **Material UI Components** - Modern, responsive UI using Material UI library  
✅ **React Best Practices** - Efficient component structure, hooks, and state management  
✅ **Responsive Design** - Mobile-first approach with breakpoints  
✅ **API Integration** - Service layer for backend communication  

## Technologies

- **Frontend Framework**: React 19.2.1
- **UI Library**: Material UI (MUI)
- **Authentication**: Firebase Authentication
- **Routing**: React Router DOM
- **Backend**: Spring Boot (separate repository)
- **Styling**: Material UI Theme System

## Project Structure

```
src/
├── components/
│   ├── Navigation.jsx      # Material UI navigation bar with auth buttons
│   └── ProductCard.jsx      # Product card component
├── pages/
│   ├── Home.jsx            # Home page with product listing
│   ├── Login.jsx           # Login page
│   └── Signup.jsx          # Signup page
├── context/
│   ├── AuthContext.jsx     # Firebase authentication context
│   └── WishlistContext.jsx # Wishlist state management
├── firebase/
│   └── config.js           # Firebase configuration
├── services/
│   └── api.js              # API service for backend communication
├── App.jsx                 # Main app component with routing and theme
└── index.js                # Entry point
```

## Getting Started

### Prerequisites

- Node.js (v14 or higher)
- npm or yarn
- Spring Boot backend running (optional - mock data available)

### Installation

1. Clone the repository
2. Install dependencies:
   ```bash
   npm install
   ```

3. Configure Firebase Authentication:
   - Go to [Firebase Console](https://console.firebase.google.com/)
   - Create a new project or select an existing one
   - Enable Authentication > Sign-in method > Email/Password
   - Get your Firebase config from Project Settings > General > Your apps
   - Create a `.env` file in the root directory:
     ```
     REACT_APP_FIREBASE_API_KEY=your-api-key-here
     REACT_APP_FIREBASE_AUTH_DOMAIN=your-project-id.firebaseapp.com
     REACT_APP_FIREBASE_PROJECT_ID=your-project-id
     REACT_APP_FIREBASE_STORAGE_BUCKET=your-project-id.appspot.com
     REACT_APP_FIREBASE_MESSAGING_SENDER_ID=your-messaging-sender-id
     REACT_APP_FIREBASE_APP_ID=your-app-id
     ```

4. Configure API URL (optional):
   - Update `REACT_APP_API_URL` in `.env` with your Spring Boot backend URL
   - Default: `http://localhost:8080/api`

5. Start the development server:
   ```bash
   npm start
   ```

5. Open [http://localhost:3000](http://localhost:3000) in your browser

## API Integration

The application expects a Spring Boot backend with the following endpoint:

- **GET** `/api/products` - Returns array of product objects

### Product Object Structure

```json
{
  "id": 1,
  "name": "Product Name",
  "category": "Phone|iPad|Laptop",
  "price": 999.99,
  "description": "Product description",
  "image": "https://example.com/image.jpg",
  "inStock": true,
  "rating": 4.5
}
```

If the backend is not available, the app will use mock data for development.

## Design Principles Applied

1. **Responsive Design** - Mobile-first approach with Material UI breakpoints
2. **Component Reusability** - Modular components (ProductCard, Navigation)
3. **Separation of Concerns** - API service layer separated from components
4. **Error Handling** - Loading states, error messages, and fallbacks
5. **Accessibility** - ARIA labels and semantic HTML
6. **Performance** - Efficient rendering with React hooks
7. **User Experience** - Loading indicators, hover effects, smooth transitions

## Material UI Usage

The project extensively uses Material UI components:

- **Layout**: Container, Grid, Box, Paper
- **Navigation**: AppBar, Toolbar, Button, Menu
- **Content**: Card, CardContent, CardMedia, Typography
- **Feedback**: CircularProgress, Alert, Chip
- **Icons**: Material Icons library
- **Theme**: Custom theme with brand colors

## Available Scripts

- `npm start` - Start development server
- `npm build` - Build for production
- `npm test` - Run tests
- `npm eject` - Eject from Create React App (irreversible)

## Development Notes

- Mock data is available when backend is not connected
- All components use functional components with hooks
- Material UI theme is customized in `App.js`
- API service includes error handling and fallbacks

## Authentication

The app includes Firebase Authentication with the following features:

- **Sign Up**: Create new accounts with email/password
- **Login**: Sign in with existing credentials
- **Logout**: Sign out from the current session
- **Protected Routes**: User state is managed globally via AuthContext
- **Navigation**: Shows login/signup buttons when logged out, user info when logged in

### Authentication Routes

- `/login` - Login page
- `/signup` - Signup page

## Future Enhancements

- [ ] Shopping cart functionality
- [ ] Wishlist persistence
- [ ] Product detail pages
- [ ] Protected routes for authenticated users
- [ ] Search functionality
- [ ] Category filtering
- [ ] Pagination

## License

This project is for educational purposes.
