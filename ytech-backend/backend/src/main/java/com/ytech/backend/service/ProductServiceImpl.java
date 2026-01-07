package com.ytech.backend.service;

import com.ytech.backend.dto.request.ProductCreateRequest;
import com.ytech.backend.dto.request.ProductUpdateRequest;
import com.ytech.backend.dto.response.ProductResponse;
import com.ytech.backend.entity.Category;
import com.ytech.backend.entity.Product;
import com.ytech.backend.repository.CategoryRepository;
import com.ytech.backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse getById(Long id) {
        return mapToResponse(getProductEntityById(id));
    }

    @Override
    public Product getProductEntityById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @Override
    public List<ProductResponse> getByCategory(String categoryName) {
        List<Product> products;
        if (categoryName == null || categoryName.isBlank()) {
            products = productRepository.findAll();
        } else {
            products = productRepository.findByCategory_NameIgnoreCase(categoryName);
        }
        return products.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProductResponse create(ProductCreateRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setAvailable(true);
        product.setCreatedAt(LocalDateTime.now());

        if (request.getCategoryId() != null) {
            Category category = categoryRepository.findById(request.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        return mapToResponse(productRepository.save(product));
    }

    @Override
    public ProductResponse update(Long id, ProductUpdateRequest request) {
        Product existing = getProductEntityById(id);

        if (request.getName() != null) {
            existing.setName(request.getName());
        }
        if (request.getPrice() != null) {
            existing.setPrice(request.getPrice());
        }

        return mapToResponse(productRepository.save(existing));
    }

    @Override
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    private ProductResponse mapToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setId(product.getId());
        response.setName(product.getName());
        response.setPrice(product.getPrice());
        response.setAvailable(product.getAvailable());
        response.setDescription(product.getDescription());
        response.setImageUrl(product.getImageUrl());
        response.setRating(product.getRating());
        response.setCreatedAt(product.getCreatedAt());

        if (product.getCategory() != null) {
            response.setCategoryId(product.getCategory().getId());
            response.setCategoryName(product.getCategory().getName());
        }

        return response;
    }
}
