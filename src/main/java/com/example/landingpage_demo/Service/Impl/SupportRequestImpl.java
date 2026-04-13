package com.example.landingpage_demo.Service.Impl;

import com.example.landingpage_demo.Service.SupportRequestService;
import com.example.landingpage_demo.config.ModelMapperConfig;
import com.example.landingpage_demo.dto.SupportRequestDTO;
import com.example.landingpage_demo.entity.SupportRequest;
import com.example.landingpage_demo.repositories.SupportRequestRepo;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SupportRequestImpl implements SupportRequestService {

    @Autowired
    private SupportRequestRepo supportRequestRepo;

    @Autowired
    private ModelMapper modelMapper; // Tiêm trực tiếp ModelMapper chứ không phải file Config

    @Override
    public void sendSupportRequest(SupportRequestDTO supportDTO) {


            // 1. Chuyển đổi dữ liệu từ DTO sang Entity
            SupportRequest entity = modelMapper.map(supportDTO, SupportRequest.class);

            // 2. Thiết lập các giá trị mặc định nếu cần
            entity.setCreatedAt(LocalDateTime.now());
            entity.setIsProcessed(false);

            // 3. Lưu vào database
            supportRequestRepo.save(entity);
        }

}
