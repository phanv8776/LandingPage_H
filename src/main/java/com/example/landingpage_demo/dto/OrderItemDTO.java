package com.example.landingpage_demo.dto;



import lombok.Data;

@Data
public class OrderItemDTO {
    private Integer productId;
    private Integer quantity;
    private Double price;
    private String color;
}
