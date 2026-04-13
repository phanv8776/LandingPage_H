package com.example.landingpage_demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name = "Orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer orderId;

    @ManyToOne
    @JoinColumn(name = "CustomerId")
    private Customer customer;

    private LocalDateTime orderDate = LocalDateTime.now();
    private Double totalAmount;

    @Column(nullable = false, length = 500)
    private String shippingAddress;

    private String note;
    private String fullName;
    private String phoneNumber;

    @Column(name = "Status")
    private Integer status = 0; // 0: Chờ xác nhận, 1: Đã xác nhận, 2: Đang giao...

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderDetail> orderDetails;
}
