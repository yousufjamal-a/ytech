import { useState, useEffect } from 'react';
import { productAPI } from './api'; // Adjust path as needed

/**
 * Custom React hook for fetching all products
 * @returns {Object} { products, loading, error, refetch }
 */
export const useProducts = () => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const fetchProducts = async () => {
    try {
      setLoading(true);
      setError(null);
      const data = await productAPI.getAllProducts();
      setProducts(data);
    } catch (err) {
      setError(err.message || 'Failed to fetch products');
      console.error('Error fetching products:', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchProducts();
  }, []);

  return { products, loading, error, refetch: fetchProducts };
};

/**
 * Custom React hook for fetching a single product
 * @param {number} productId - The product ID
 * @returns {Object} { product, loading, error, refetch }
 */
export const useProduct = (productId) => {
  const [product, setProduct] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const fetchProduct = async () => {
    if (!productId) {
      setLoading(false);
      return;
    }

    try {
      setLoading(true);
      setError(null);
      const data = await productAPI.getProductById(productId);
      setProduct(data);
    } catch (err) {
      setError(err.message || 'Failed to fetch product');
      console.error('Error fetching product:', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchProduct();
  }, [productId]);

  return { product, loading, error, refetch: fetchProduct };
};

/**
 * Custom React hook for fetching products by category
 * @param {string} categoryName - The category name (e.g., "phone", "laptop", "ipad", "monitor")
 * @returns {Object} { products, loading, error, refetch }
 */
export const useProductsByCategory = (categoryName) => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const fetchProducts = async () => {
    if (!categoryName) {
      setLoading(false);
      return;
    }

    try {
      setLoading(true);
      setError(null);
      const data = await productAPI.getProductsByCategory(categoryName);
      setProducts(data);
    } catch (err) {
      setError(err.message || 'Failed to fetch products');
      console.error('Error fetching products by category:', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchProducts();
  }, [categoryName]);

  return { products, loading, error, refetch: fetchProducts };
};

/**
 * Custom React hook for fetching product specifications
 * @param {number} productId - The product ID
 * @returns {Object} { specs, loading, error, refetch }
 */
export const useProductSpecs = (productId) => {
  const [specs, setSpecs] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const fetchSpecs = async () => {
    if (!productId) {
      setLoading(false);
      return;
    }

    try {
      setLoading(true);
      setError(null);
      const data = await productAPI.getProductSpecs(productId);
      setSpecs(data);
    } catch (err) {
      setError(err.message || 'Failed to fetch product specs');
      console.error('Error fetching product specs:', err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchSpecs();
  }, [productId]);

  return { specs, loading, error, refetch: fetchSpecs };
};

