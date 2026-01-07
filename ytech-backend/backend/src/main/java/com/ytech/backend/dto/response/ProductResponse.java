package com.ytech.backend.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponse {

    private Long id;
    private String name;
    private BigDecimal price;

    private Boolean available;
    private String description;
    private String imageUrl;
    private Double rating;
    private LocalDateTime createdAt;

    private Long categoryId;
    private String categoryName;
}
