import axios from 'axios';

// Base URL for the backend API
const API_BASE_URL = 'http://localhost:8080/api';

// Create axios instance with default config
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// API Service for Products
export const productAPI = {
  /**
   * Get all products
   * @returns {Promise<Array>} Array of products
   * Each product has: id, name, price, category, description, image, inStock, rating
   */
  getAllProducts: async () => {
    try {
      const response = await apiClient.get('/products');
      return response.data;
    } catch (error) {
      console.error('Error fetching all products:', error);
      throw error;
    }
  },

  /**
   * Get a single product by ID
   * @param {number} id - Product ID
   * @returns {Promise<Object>} Product object
   */
  getProductById: async (id) => {
    try {
      const response = await apiClient.get(`/products/${id}`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching product ${id}:`, error);
      throw error;
    }
  },

  /**
   * Get products by category name
   * Supported categories: "phone", "laptop", "ipad", "tablet", "monitor", "pc"
   * @param {string} categoryName - Category name
   * @returns {Promise<Array>} Array of products in the category
   */
  getProductsByCategory: async (categoryName) => {
    try {
      const response = await apiClient.get(`/products/category/${categoryName}`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching products for category ${categoryName}:`, error);
      throw error;
    }
  },

  /**
   * Get product specifications
   * @param {number} id - Product ID
   * @returns {Promise<Array>} Array of product specifications
   * Each spec has: id, productId, specKey, specValue
   */
  getProductSpecs: async (id) => {
    try {
      const response = await apiClient.get(`/products/${id}/specs`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching specs for product ${id}:`, error);
      throw error;
    }
  },
};

// Export the axios instance for custom requests
export default apiClient;

