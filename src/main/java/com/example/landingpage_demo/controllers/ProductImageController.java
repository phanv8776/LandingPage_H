package com.example.landingpage_demo.controllers;

import com.example.landingpage_demo.Service.ProductImageService;
import com.example.landingpage_demo.entity.ProductImage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/product-images")
public class ProductImageController {
    @Autowired
    private ProductImageService imageService;

    @GetMapping("/{productId}")
    public ResponseEntity<List<ProductImage>> getImages(@PathVariable Integer productId) {
        return ResponseEntity.ok(imageService.getImagesByProductId(productId));
    }

    // API để thêm ảnh mới cho sản phẩm
    @PostMapping("/add")
    public ResponseEntity<String> addImage(@RequestBody ProductImage image) {
        imageService.saveImage(image);
        return ResponseEntity.ok("Thêm ảnh thành công");
    }
}
