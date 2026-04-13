package com.example.landingpage_demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CustomerDTO {
    private Integer customerId;

    @NotBlank(message = "Tên khách hàng là bắt buộc")
    private String fullName;

    @Pattern(regexp = "^[0-9]{10,11}$", message = "Số điện thoại không hợp lệ")
    private String phoneNumber;

    @Email(message = "Email không đúng định dạng")
    private String email;

    private String address;
}
