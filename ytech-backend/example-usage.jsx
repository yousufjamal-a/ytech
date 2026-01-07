import React from 'react';
import { useProducts, useProduct, useProductsByCategory, useProductSpecs } from './hooks/useProducts';

/**
 * Example: Display all products
 */
const ProductsPage = () => {
  const { products, loading, error, refetch } = useProducts();

  if (loading) return <div>Loading products...</div>;
  if (error) return <div>Error: {error} <button onClick={refetch}>Retry</button></div>;

  return (
    <div>
      <h1>All Products</h1>
      <button onClick={refetch}>Refresh</button>
      <div className="product-grid">
        {products.map((product) => (
          <div key={product.id} className="product-card">
            {product.image && (
              <img src={product.image} alt={product.name} />
            )}
            <h3>{product.name}</h3>
            <p>${product.price}</p>
            <p>Category: {product.category}</p>
            <p>In Stock: {product.inStock ? 'Yes' : 'No'}</p>
            {product.rating && <p>Rating: {product.rating} ⭐</p>}
          </div>
        ))}
      </div>
    </div>
  );
};

/**
 * Example: Display products by category
 */
const CategoryPage = ({ category }) => {
  const { products, loading, error } = useProductsByCategory(category);

  if (loading) return <div>Loading...</div>;
  if (error) return <div>Error: {error}</div>;

  return (
    <div>
      <h2>{category} Products</h2>
      {products.length === 0 ? (
        <p>No products found in this category</p>
      ) : (
        products.map((product) => (
          <div key={product.id}>
            <h3>{product.name}</h3>
            <p>${product.price}</p>
          </div>
        ))
      )}
    </div>
  );
};

/**
 * Example: Product detail page with specs
 */
const ProductDetailPage = ({ productId }) => {
  const { product, loading: productLoading, error: productError } = useProduct(productId);
  const { specs, loading: specsLoading } = useProductSpecs(productId);

  if (productLoading) return <div>Loading product...</div>;
  if (productError) return <div>Error: {productError}</div>;
  if (!product) return <div>Product not found</div>;

  return (
    <div>
      <h1>{product.name}</h1>
      <p>${product.price}</p>
      {product.image && <img src={product.image} alt={product.name} />}
      <p>{product.description}</p>
      <p>Category: {product.category}</p>
      <p>In Stock: {product.inStock ? 'Yes' : 'No'}</p>
      {product.rating && <p>Rating: {product.rating} ⭐</p>}
      
      <h2>Specifications</h2>
      {specsLoading ? (
        <div>Loading specs...</div>
      ) : (
        <ul>
          {specs.map((spec, index) => (
            <li key={index}>
              <strong>{spec.specKey}:</strong> {spec.specValue}
            </li>
          ))}
        </ul>
      )}
    </div>
  );
};

export { ProductsPage, CategoryPage, ProductDetailPage };

