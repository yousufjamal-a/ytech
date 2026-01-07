package com.ytech.backend.dto.request;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductCreateRequest {

    private String name;
    private BigDecimal price;
    private Long categoryId;
    private String description;
    private String imageUrl;
}
