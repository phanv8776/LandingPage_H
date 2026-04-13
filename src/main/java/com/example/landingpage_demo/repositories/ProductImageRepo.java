package com.example.landingpage_demo.repositories;

import com.example.landingpage_demo.entity.ProductImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductImageRepo extends JpaRepository<ProductImage,Integer> {
    List<ProductImage> findByProductProductId(Integer productId);
}
