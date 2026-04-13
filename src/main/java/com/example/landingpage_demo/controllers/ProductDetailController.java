package com.example.landingpage_demo.controllers;

import com.example.landingpage_demo.Service.ProductService;
import com.example.landingpage_demo.dto.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProductDetailController {
    @Autowired
    private ProductService productService;

    @GetMapping("/product/{id}")
    public String viewProductDetail(@PathVariable("id") Integer id, Model model) {
        // 1. Gọi Service lấy DTO đã bao gồm các trường Spec
        ProductDTO productDTO = productService.findById(id);

        if (productDTO == null) {
            return "redirect:/home/index"; // Nếu không thấy sản phẩm thì về trang chủ
        }

        // 2. Đưa dữ liệu sang trang HTML
        model.addAttribute("product", productDTO);

        // 3. Trả về đúng tên file HTML chi tiết của bạn
        return "Home/Product/product_detail";
    }
}
