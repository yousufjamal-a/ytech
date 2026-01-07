# Frontend Improvements - Implementation Examples

This document shows how to implement the improvements in your existing codebase.

## 1. Using Loading Skeletons

### Before (Home.jsx):
```jsx
{loading ? (
  <CircularProgress />
) : error ? (
  <Alert severity="error">{error}</Alert>
) : (
  // products...
)}
```

### After (Home.jsx):
```jsx
import { ProductGridSkeleton } from '../components/common/LoadingSkeleton';

{loading ? (
  <Box sx={{ display: 'flex', gap: 2, overflowX: 'auto', pb: 2 }}>
    <ProductGridSkeleton count={6} />
  </Box>
) : error ? (
  <ErrorMessage message={error} onRetry={loadProducts} showRetry />
) : (
  // products...
)}
```

---

## 2. Adding Error Boundary

### Update App.jsx:
```jsx
import ErrorBoundary from './components/ErrorBoundary';

function App() {
  return (
    <Router>
      <ErrorBoundary>
        <Box sx={{ ... }}>
          <Navigation />
          <Routes>
            {/* routes */}
          </Routes>
        </Box>
      </ErrorBoundary>
    </Router>
  );
}
```

---

## 3. Debounced Search

### Update Navigation.jsx:
```jsx
import { useDebounce } from '../hooks/useDebounce';

const Navigation = () => {
  const [searchQuery, setSearchQuery] = useState("");
  const debouncedSearch = useDebounce(searchQuery, 300);
  const navigate = useNavigate();

  useEffect(() => {
    if (debouncedSearch.trim()) {
      navigate(`/search?q=${encodeURIComponent(debouncedSearch.trim())}`);
    }
  }, [debouncedSearch, navigate]);

  const handleSearch = (e) => {
    e.preventDefault();
    if (!searchQuery.trim()) return;
    navigate(`/search?q=${encodeURIComponent(searchQuery.trim())}`);
    setSearchQuery("");
  };

  // ... rest of component
};
```

---

## 4. Using useProducts Hook

### Update Home.jsx:
```jsx
import { useProducts } from '../hooks/useProducts';
import { ProductGridSkeleton } from '../components/common/LoadingSkeleton';
import ErrorMessage from '../components/common/ErrorMessage';

const Home = () => {
  const { products, loading, error, refetch } = useProducts();
  const featuredProducts = products.slice(0, 6);

  return (
    <Container maxWidth="lg" sx={{ mt: 4, mb: 6 }}>
      <NewArrivals />
      <Offers />

      <Box sx={{ mt: 6 }}>
        <Typography variant="h5" fontWeight={600} mb={2}>
          Featured Products
        </Typography>

        {loading ? (
          <Box sx={{ display: 'flex', gap: 2, overflowX: 'auto', pb: 2 }}>
            <ProductGridSkeleton count={6} />
          </Box>
        ) : error ? (
          <ErrorMessage message={error} onRetry={refetch} showRetry />
        ) : (
          <Box sx={{ display: 'flex', gap: 2, overflowX: 'auto', pb: 2 }}>
            {featuredProducts.map((product) => (
              <Box key={product.id} sx={{ minWidth: 280, flexShrink: 0 }}>
                <ProductCard product={product} />
              </Box>
            ))}
          </Box>
        )}
      </Box>
    </Container>
  );
};
```

---

## 5. Memoizing ProductCard

### Update ProductCard.jsx:
```jsx
import React, { useState, useCallback, memo } from "react";

const ProductCard = memo(({ product }) => {
  const { addToCart } = useCart();
  const { addToWishlist, removeFromWishlist, isInWishlist } = useWishlist();

  const [snackbarOpen, setSnackbarOpen] = useState(false);
  const liked = isInWishlist(product.id);

  const handleAddToCart = useCallback(() => {
    addToCart(product);
    setSnackbarOpen(true);
  }, [product, addToCart]);

  const handleWishlist = useCallback(() => {
    if (liked) {
      removeFromWishlist(product.id);
    } else {
      addToWishlist(product);
    }
  }, [liked, product.id, addToWishlist, removeFromWishlist]);

  // ... rest of component
});

ProductCard.displayName = 'ProductCard';

export default ProductCard;
```

---

## 6. Optimizing Category Page with useMemo

### Update Category.jsx:
```jsx
import { useMemo } from 'react';

const Category = () => {
  // ... existing state

  // Memoize filtered products
  const displayedProducts = useMemo(() => {
    let filtered = allProducts.filter(
      (p) => p.price >= filters.price[0] && p.price <= filters.price[1]
    );

    if (filters.company !== "All Companies") {
      filtered = filtered.filter(
        (p) => getCompanyFromProductName(p.name) === filters.company
      );
    }

    return filtered;
  }, [allProducts, filters.price, filters.company]);

  // Memoize sorted products
  const sortedProducts = useMemo(() => {
    return [...displayedProducts].sort((a, b) => {
      switch (filters.sort) {
        case "priceLow":
          return a.price - b.price;
        case "priceHigh":
          return b.price - a.price;
        case "name":
          return a.name.localeCompare(b.name);
        default:
          return b.id - a.id;
      }
    });
  }, [displayedProducts, filters.sort]);

  // ... rest of component
};
```

---

## 7. Lazy Loading Routes

### Update App.jsx:
```jsx
import React, { lazy, Suspense } from 'react';
import { ProductGridSkeleton } from './components/common/LoadingSkeleton';

// Lazy load pages
const Home = lazy(() => import('./pages/Home'));
const ProductDetail = lazy(() => import('./pages/ProductDetail'));
const Cart = lazy(() => import('./pages/Cart'));
const Category = lazy(() => import('./pages/Category'));
const SearchResults = lazy(() => import('./pages/SearchResults'));
const WishlistPage = lazy(() => import('./pages/WishlistPage'));
const ProductList = lazy(() => import('./pages/ProductList'));
const Login = lazy(() => import('./pages/Login'));
const Signup = lazy(() => import('./pages/Signup'));

function App() {
  return (
    <Router>
      <ErrorBoundary>
        <Box sx={{ ... }}>
          <Navigation />
          <Suspense fallback={<ProductGridSkeleton count={6} />}>
            <Routes>
              <Route
                path="/"
                element={
                  <>
                    <HeroSection />
                    <Home />
                  </>
                }
              />
              <Route path="/login" element={<Login />} />
              <Route path="/signup" element={<Signup />} />
              <Route path="/products" element={<ProductList />} />
              <Route path="/product/:id" element={<ProductDetail />} />
              <Route path="/category/:category" element={<Category />} />
              <Route path="/search" element={<SearchResults />} />
              <Route path="/cart" element={<Cart />} />
              <Route path="/wishlist" element={<WishlistPage />} />
            </Routes>
          </Suspense>
        </Box>
      </ErrorBoundary>
    </Router>
  );
}
```

---

## 8. Image Lazy Loading

### Update ProductCard.jsx:
```jsx
<CardMedia
  component="img"
  image={product.image}
  alt={product.name}
  loading="lazy"  // Add this
  sx={{
    height: 220,
    width: "100%",
    objectFit: "cover",
    transition: "transform 0.4s ease",
    "&:hover": {
      transform: "scale(1.08)",
    },
  }}
/>
```

---

## 9. Using EmptyState Component

### Update Cart.jsx:
```jsx
import EmptyState from '../components/common/EmptyState';
import ShoppingCartIcon from '@mui/icons-material/ShoppingCart';

const Cart = () => {
  // ... existing code

  if (cartItems.length === 0) {
    return (
      <Container maxWidth="lg" sx={{ mt: 8, mb: 4 }}>
        <EmptyState
          icon={<ShoppingCartIcon />}
          title="Your cart is empty"
          message="Add some products to your cart to get started"
          actionLabel="Continue Shopping"
          actionLink="/"
        />
      </Container>
    );
  }

  // ... rest of component
};
```

---

## 10. Mobile Menu Implementation

### Create MobileMenu.jsx:
```jsx
import React, { useState } from 'react';
import {
  Drawer,
  List,
  ListItem,
  ListItemButton,
  ListItemText,
  IconButton,
  Box,
} from '@mui/material';
import MenuIcon from '@mui/icons-material/Menu';
import { Link, useNavigate } from 'react-router-dom';
import { useAuth } from '../context/AuthContext';

const MobileMenu = () => {
  const [open, setOpen] = useState(false);
  const { currentUser, logout } = useAuth();
  const navigate = useNavigate();

  const menuItems = [
    { label: 'Shop', path: '/' },
    { label: 'Phone', path: '/category/phone' },
    { label: 'Tablets', path: '/category/tablets' },
    { label: 'Laptop', path: '/category/laptop' },
    { label: 'Monitor', path: '/category/monitor' },
  ];

  return (
    <>
      <IconButton
        onClick={() => setOpen(true)}
        sx={{ display: { xs: 'block', md: 'none' } }}
        aria-label="menu"
      >
        <MenuIcon />
      </IconButton>
      <Drawer
        anchor="left"
        open={open}
        onClose={() => setOpen(false)}
      >
        <Box sx={{ width: 250, pt: 2 }}>
          <List>
            {menuItems.map((item) => (
              <ListItem key={item.path} disablePadding>
                <ListItemButton
                  component={Link}
                  to={item.path}
                  onClick={() => setOpen(false)}
                >
                  <ListItemText primary={item.label} />
                </ListItemButton>
              </ListItem>
            ))}
            {currentUser ? (
              <ListItem disablePadding>
                <ListItemButton onClick={() => { logout(); setOpen(false); }}>
                  <ListItemText primary="Logout" />
                </ListItemButton>
              </ListItem>
            ) : (
              <>
                <ListItem disablePadding>
                  <ListItemButton
                    component={Link}
                    to="/login"
                    onClick={() => setOpen(false)}
                  >
                    <ListItemText primary="Login" />
                  </ListItemButton>
                </ListItem>
                <ListItem disablePadding>
                  <ListItemButton
                    component={Link}
                    to="/signup"
                    onClick={() => setOpen(false)}
                  >
                    <ListItemText primary="Sign Up" />
                  </ListItemButton>
                </ListItem>
              </>
            )}
          </List>
        </Box>
      </Drawer>
    </>
  );
};

export default MobileMenu;
```

### Update Navigation.jsx:
```jsx
import MobileMenu from './MobileMenu';

const Navigation = () => {
  // ... existing code

  return (
    <nav className="flex items-center justify-between px-16 py-4">
      {/* Mobile Menu */}
      <MobileMenu />

      {/* Desktop Menu - hide on mobile */}
      <ul className="hidden md:flex gap-14">
        {/* ... existing menu items */}
      </ul>

      {/* ... rest of navigation */}
    </nav>
  );
};
```

---

## 11. Breadcrumbs Component

### Create Breadcrumbs.jsx:
```jsx
import React from 'react';
import { Breadcrumbs, Link, Typography } from '@mui/material';
import { useLocation, Link as RouterLink } from 'react-router-dom';
import HomeIcon from '@mui/icons-material/Home';

const CustomBreadcrumbs = () => {
  const location = useLocation();
  const pathnames = location.pathname.split('/').filter((x) => x);

  return (
    <Breadcrumbs aria-label="breadcrumb" sx={{ mb: 2 }}>
      <Link
        component={RouterLink}
        to="/"
        sx={{ display: 'flex', alignItems: 'center', textDecoration: 'none' }}
      >
        <HomeIcon sx={{ mr: 0.5 }} fontSize="inherit" />
        Home
      </Link>
      {pathnames.map((name, index) => {
        const routeTo = `/${pathnames.slice(0, index + 1).join('/')}`;
        const isLast = index === pathnames.length - 1;

        return isLast ? (
          <Typography key={name} color="text.primary">
            {name.charAt(0).toUpperCase() + name.slice(1)}
          </Typography>
        ) : (
          <Link
            key={name}
            component={RouterLink}
            to={routeTo}
            sx={{ textDecoration: 'none' }}
          >
            {name.charAt(0).toUpperCase() + name.slice(1)}
          </Link>
        );
      })}
    </Breadcrumbs>
  );
};

export default CustomBreadcrumbs;
```

---

## Quick Implementation Checklist

- [ ] Add ErrorBoundary to App.jsx
- [ ] Replace CircularProgress with LoadingSkeleton
- [ ] Add useDebounce to search
- [ ] Memoize ProductCard component
- [ ] Use useMemo in Category page
- [ ] Add lazy loading to routes
- [ ] Add loading="lazy" to images
- [ ] Use EmptyState component
- [ ] Add mobile menu
- [ ] Add breadcrumbs

---

## Testing Your Improvements

1. **Performance**: Use React DevTools Profiler to measure render times
2. **Bundle Size**: Run `npm run build` and check bundle size
3. **Lighthouse**: Run Lighthouse audit in Chrome DevTools
4. **Network**: Check Network tab for lazy-loaded chunks

---

## Next Steps

After implementing these improvements:

1. Measure the impact (before/after metrics)
2. Test on different devices and browsers
3. Get user feedback
4. Continue with medium-priority improvements

