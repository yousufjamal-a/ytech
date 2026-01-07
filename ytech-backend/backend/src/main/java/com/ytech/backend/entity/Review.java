package com.ytech.backend.entity;

import javax.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
public class Review {

    @Id
    @GeneratedValue
    private Long id;

    private int rating;
    private String comment;

    @ManyToOne
    private Product product;
}
