package com.example.landingpage_demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@Table(name = "ProductSpecifications")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductSpecification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer specId;

    private String brand;         // Thương hiệu
    private String power;         // Công suất
    private String noiseLevel;    // Độ ồn
    private String area;          // Diện tích sử dụng
    private String warranty;      // Bảo hành
    private String dimensions;    // Kích thước
}