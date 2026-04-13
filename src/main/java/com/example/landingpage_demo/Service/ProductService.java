package com.example.landingpage_demo.Service;

import com.example.landingpage_demo.dto.ProductDTO;
import com.example.landingpage_demo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

public interface ProductService {
    Product convertDTO2Entity(ProductDTO productDTO, Product product);
    ProductDTO convertEntity2DTO(Product product, ProductDTO productDTO);
    Page<ProductDTO> getAll(int page, int size);
    ProductDTO save(ProductDTO productDTO);
    ProductDTO update(ProductDTO productDTO);
    ProductDTO delete(Integer id);
    ProductDTO findById(Integer id);
    Page<ProductDTO> searchJob(String keyword, int page, int size);
}
