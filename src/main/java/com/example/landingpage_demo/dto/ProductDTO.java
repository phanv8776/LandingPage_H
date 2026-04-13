package com.example.landingpage_demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
public class ProductDTO {

        private Integer productId;

        @NotBlank(message = "Mã sản phẩm không được trống")
        private String productCode;

        @NotBlank(message = "Tên sản phẩm không được trống")
        private String productName;

        private String size;
        private String color;

        @Min(value = 0, message = "Giá không được âm")
        private Double price;
        private String image; // Ảnh chính
        private List<String> imageUrls;
        private Integer status; // 1: Active, 0: Inactive...
        private Integer categoryId;
        private String categoryName;

        private String brand;
        private String power;
        private String noiseLevel;
        private String area;
        private String warranty;
        private String dimensions;
        private String shortDescription;

}
