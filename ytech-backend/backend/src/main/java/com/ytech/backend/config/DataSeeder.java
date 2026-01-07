package com.ytech.backend.config;

import com.ytech.backend.entity.Category;
import com.ytech.backend.entity.Product;
import com.ytech.backend.repository.CategoryRepository;
import com.ytech.backend.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataSeeder(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            seedData();
        }
    }

    private void seedData() {
        // Create Categories
        Category phones = createCategory("phones");
        Category laptops = createCategory("laptops");
        Category tablets = createCategory("tablets");
        Category monitors = createCategory("monitors");

        categoryRepository.saveAll(Arrays.asList(phones, laptops, tablets, monitors));

        // Create Products
        List<Product> products = Arrays.asList(
                createProduct("iPhone 14 Pro", new BigDecimal("999.00"), phones, "Latest Apple iPhone", "https://example.com/iphone.jpg"),
                createProduct("Samsung Galaxy S23", new BigDecimal("899.00"), phones, "Samsung Flagship", "https://example.com/samsung.jpg"),
                createProduct("MacBook Pro 14", new BigDecimal("1999.00"), laptops, "M2 Pro Chip", "https://example.com/macbook.jpg"),
                createProduct("Dell XPS 15", new BigDecimal("1899.00"), laptops, "High performance laptop", "https://example.com/dell.jpg"),
                createProduct("iPad Pro 12.9", new BigDecimal("1099.00"), tablets, "M2 Chip Tablet", "https://example.com/ipad.jpg"),
                createProduct("Samsung Galaxy Tab S9", new BigDecimal("999.00"), tablets, "Android Tablet", "https://example.com/tab.jpg"),
                createProduct("LG UltraGear 27", new BigDecimal("399.00"), monitors, "Gaming Monitor", "https://example.com/lg.jpg"),
                createProduct("Xiaomi Monitor 1C", new BigDecimal("150.00"), monitors, "Budget Monitor", "https://example.com/xiaomi.jpg")
        );

        productRepository.saveAll(products);
        System.out.println("Database seeded with sample products.");
    }

    private Category createCategory(String name) {
        Category category = new Category();
        category.setName(name);
        return category;
    }

    private Product createProduct(String name, BigDecimal price, Category category, String description, String imageUrl) {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setCategory(category);
        product.setDescription(description);
        product.setImageUrl(imageUrl);
        product.setAvailable(true);
        product.setRating(4.5); // Default rating
        product.setCreatedAt(LocalDateTime.now());
        return product;
    }
}
