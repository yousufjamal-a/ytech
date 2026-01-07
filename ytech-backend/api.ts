import axios, { AxiosInstance } from 'axios';

// Base URL for the backend API
const API_BASE_URL = 'http://localhost:8080/api';

// Product response type matching the backend ProductResponse
export interface Product {
  id: number;
  name: string;
  price: number;
  category: string | null;
  description: string | null;
  image: string | null;
  inStock: boolean;
  rating: number | null;
}

// Product specification type
export interface ProductSpec {
  id?: number;
  productId?: number;
  specKey: string;
  specValue: string;
}

// Create axios instance with default config
const apiClient: AxiosInstance = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// API Service for Products
export const productAPI = {
  /**
   * Get all products
   * @returns {Promise<Product[]>} Array of products
   */
  getAllProducts: async (): Promise<Product[]> => {
    try {
      const response = await apiClient.get<Product[]>('/products');
      return response.data;
    } catch (error) {
      console.error('Error fetching all products:', error);
      throw error;
    }
  },

  /**
   * Get a single product by ID
   * @param {number} id - Product ID
   * @returns {Promise<Product>} Product object
   */
  getProductById: async (id: number): Promise<Product> => {
    try {
      const response = await apiClient.get<Product>(`/products/${id}`);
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
   * @returns {Promise<Product[]>} Array of products in the category
   */
  getProductsByCategory: async (categoryName: string): Promise<Product[]> => {
    try {
      const response = await apiClient.get<Product[]>(`/products/category/${categoryName}`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching products for category ${categoryName}:`, error);
      throw error;
    }
  },

  /**
   * Get product specifications
   * @param {number} id - Product ID
   * @returns {Promise<ProductSpec[]>} Array of product specifications
   */
  getProductSpecs: async (id: number): Promise<ProductSpec[]> => {
    try {
      const response = await apiClient.get<ProductSpec[]>(`/products/${id}/specs`);
      return response.data;
    } catch (error) {
      console.error(`Error fetching specs for product ${id}:`, error);
      throw error;
    }
  },
};

// Export the axios instance for custom requests
export default apiClient;

