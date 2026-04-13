package com.example.landingpage_demo.Service.Impl;

import com.example.landingpage_demo.Service.ProductImageService;
import com.example.landingpage_demo.entity.ProductImage;
import com.example.landingpage_demo.repositories.ProductImageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductImageServiceImpl implements ProductImageService {

    @Autowired
    private ProductImageRepo imageRepo;

    @Override
    public List<ProductImage> getImagesByProductId(Integer productId) {
        return imageRepo.findByProductProductId(productId);
    }

    @Override
    public void saveImage(ProductImage image) {
        imageRepo.save(image);
    }
}
