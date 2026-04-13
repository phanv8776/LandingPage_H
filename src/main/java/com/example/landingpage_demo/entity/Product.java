package com.example.landingpage_demo.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Products")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(nullable = false, unique = true, length = 100)
    private String productCode;

    @Column(nullable = false, length = 255)
    private String productName;

    @Column(name = "Image")
    private String image;

    private String size;
    private String color;

    @Column(nullable = false)
    private Double price;

    private LocalDateTime importDate = LocalDateTime.now();

    @Column(name = "Status")
    private Integer status = 1; // 1: Đang bán, 0: Ngừng bán, 2: Hết hàng

    @Column(name = "ShortDescription")
    private String shortDescription;

    @ManyToOne
    @JoinColumn(name = "CategoryId")
    private Category category;

    @ManyToOne
    @JoinColumn(name = "SpecId") // Tên cột bạn vừa thêm trong DB
    private ProductSpecification specification;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ProductImage> images;
}
