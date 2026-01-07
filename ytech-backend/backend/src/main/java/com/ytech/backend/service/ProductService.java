package com.ytech.backend.service;

import com.ytech.backend.dto.request.ProductCreateRequest;
import com.ytech.backend.dto.request.ProductUpdateRequest;
import com.ytech.backend.dto.response.ProductResponse;
import com.ytech.backend.entity.Product;
import java.util.List;

public interface ProductService {

    List<ProductResponse> getAll();

    ProductResponse getById(Long id);

    List<ProductResponse> getByCategory(String categoryName);

    ProductResponse create(ProductCreateRequest request);

    ProductResponse update(Long id, ProductUpdateRequest request);

    void delete(Long id);

    Product getProductEntityById(Long id);
}
