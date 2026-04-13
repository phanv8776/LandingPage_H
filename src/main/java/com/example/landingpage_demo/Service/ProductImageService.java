package com.example.landingpage_demo.Service;

import com.example.landingpage_demo.entity.ProductImage;

import java.util.List;

public interface ProductImageService {
    List<ProductImage> getImagesByProductId(Integer productId);
    void saveImage(ProductImage image);
}
