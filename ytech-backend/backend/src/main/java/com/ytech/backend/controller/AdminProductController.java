package com.ytech.backend.controller;

import com.ytech.backend.dto.request.ProductCreateRequest;
import com.ytech.backend.dto.request.ProductUpdateRequest;
import com.ytech.backend.dto.response.ProductResponse;
import com.ytech.backend.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
@CrossOrigin(origins = "http://localhost:3000")
public class AdminProductController {

    private final ProductService productService;

    public AdminProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/categories")
    public List<String> getCategories() {
        return List.of("phones", "laptops", "tablets", "monitors");
    }

    @PostMapping
    public ProductResponse create(@RequestBody ProductCreateRequest request) {
        return productService.create(request);
    }

    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable Long id, @RequestBody ProductUpdateRequest request) {
        return productService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }

    @GetMapping
    public List<ProductResponse> getAll() {
        return productService.getAll();
    }
}
