package com.ecommerce.dto;

import java.util.Date;

import lombok.Data;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private double price;
    private String description;
    private Date updateAt;
}