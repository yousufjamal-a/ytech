package com.ytech.backend.dto.request;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductUpdateRequest {

    private String name;
    private BigDecimal price;
    private Boolean available;
    private Long categoryId;
    private String description;
    private String imageUrl;
    private Double rating;
}
