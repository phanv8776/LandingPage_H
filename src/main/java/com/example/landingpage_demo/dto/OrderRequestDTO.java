package com.example.landingpage_demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequestDTO {
        private Integer productId;
        @NotBlank(message = "Vui lòng nhập họ tên")
        private String fullName;

        @NotBlank(message = "Vui lòng nhập số điện thoại")
        @Pattern(regexp = "^[0-9]{10,11}$", message = "Số điện thoại phải là chữ số và có từ 10-11 ký tự")
        private String phoneNumber;


        @NotBlank(message = "Vui lòng nhập địa chỉ giao hàng")
        private String shippingAddress;

        private String note;


        private Integer quantity;

}
