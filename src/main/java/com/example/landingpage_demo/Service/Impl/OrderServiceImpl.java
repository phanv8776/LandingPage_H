package com.example.landingpage_demo.Service.Impl;

import com.example.landingpage_demo.Service.OrderService;
import com.example.landingpage_demo.dto.OrderRequestDTO;
import com.example.landingpage_demo.entity.Customer;
import com.example.landingpage_demo.entity.Order;
import com.example.landingpage_demo.entity.OrderDetail;
import com.example.landingpage_demo.entity.Product;
import com.example.landingpage_demo.repositories.CustomerRepo;
import com.example.landingpage_demo.repositories.OrderDetailRepo;
import com.example.landingpage_demo.repositories.OrderRepo;
import com.example.landingpage_demo.repositories.ProductRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepo orderRepo;
    @Autowired
    private OrderDetailRepo orderDetailRepo;
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private CustomerRepo customerRepo;

    @Override
    @Transactional
    public OrderRequestDTO placeOrder(OrderRequestDTO dto) {
        // 1. Xử lý Customer (Tìm theo SĐT, nếu chưa có thì tạo mới)
        Customer customer = customerRepo.findByPhoneNumber(dto.getPhoneNumber())
                .orElseGet(() -> {
                    // Nếu chưa có thì tạo mới
                    Customer newCust = new Customer();
                    newCust.setFullName(dto.getFullName());
                    newCust.setPhoneNumber(dto.getPhoneNumber());
                    newCust.setAddress(dto.getShippingAddress());
                    return customerRepo.save(newCust);
                });

        // 2. Lấy thông tin sản phẩm
        Product product = productRepo.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        // 3. Tạo Order
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setShippingAddress(dto.getShippingAddress());
        order.setTotalAmount(product.getPrice() * dto.getQuantity());
        order.setNote(dto.getNote());
        order.setStatus(0); // 0: Chờ xác nhận
        Order savedOrder = orderRepo.save(order);

        // 4. Tạo OrderDetail
        OrderDetail detail = new OrderDetail();
        detail.setOrder(savedOrder);
        detail.setProduct(product);
        detail.setQuantity(dto.getQuantity());
        detail.setUnitPrice(product.getPrice());
        orderDetailRepo.save(detail);

        return dto;
    }

    @Override
    public Page<OrderRequestDTO> getAllOrders(int page, int size) {
        return null;
    }

    @Override
    public OrderRequestDTO findById(Integer id) {
        return null;
    }

    @Override
    public OrderRequestDTO updateStatus(Integer orderId, Integer status) {
        return null;
    }
}
