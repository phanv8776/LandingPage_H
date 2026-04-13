package com.example.landingpage_demo.Service;

import com.example.landingpage_demo.dto.OrderRequestDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;


public interface OrderService {
    // Vì Order thường đi kèm List Items, DTO của nó sẽ chứa List<OrderItemDTO>
    OrderRequestDTO placeOrder(OrderRequestDTO orderRequestDTO);

    Page<OrderRequestDTO> getAllOrders(int page, int size);
    OrderRequestDTO findById(Integer id);
    OrderRequestDTO updateStatus(Integer orderId, Integer status);
}
