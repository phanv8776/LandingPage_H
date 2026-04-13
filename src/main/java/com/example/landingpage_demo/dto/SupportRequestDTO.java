package com.example.landingpage_demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class SupportRequestDTO {


    private String fullName;

    private String phoneNumber;

    private String reason;
}
