package com.example.landingpage_demo.Service.Impl;

import com.example.landingpage_demo.Service.ProductService;
import com.example.landingpage_demo.dto.ProductDTO;
import com.example.landingpage_demo.entity.Product;
import com.example.landingpage_demo.entity.ProductImage; // Nhớ import cái này
import com.example.landingpage_demo.repositories.ProductRepo;
import com.example.landingpage_demo.repositories.ProductImageRepo; // Import repo mới
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private ProductImageRepo productImageRepo; // Thêm repo này để truy vấn ảnh

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Product convertDTO2Entity(ProductDTO productDTO, Product product) {
        modelMapper.map(productDTO, product);
        return product;
    }

    @Override
    public ProductDTO convertEntity2DTO(Product product, ProductDTO productDTO) {
        // 1. Ánh xạ các trường cơ bản
        modelMapper.map(product, productDTO);

        // 2. Ánh xạ thủ công các trường Spec
        if (product.getSpecification() != null) {
            productDTO.setBrand(product.getSpecification().getBrand());
            productDTO.setPower(product.getSpecification().getPower());
            productDTO.setNoiseLevel(product.getSpecification().getNoiseLevel());
            productDTO.setArea(product.getSpecification().getArea());
            productDTO.setWarranty(product.getSpecification().getWarranty());
            productDTO.setDimensions(product.getSpecification().getDimensions());
        }
        productDTO.setShortDescription(product.getShortDescription());

        // --- PHẦN SỬA MỚI: XỬ LÝ DANH SÁCH ẢNH ---
        if (product.getImages() != null && !product.getImages().isEmpty()) {
            // Lấy toàn bộ danh sách URL ảnh để ném vào Slider (imageUrls)
            List<String> allUrls = product.getImages().stream()
                    .map(ProductImage::getImageUrl)
                    .collect(Collectors.toList());
            productDTO.setImageUrls(allUrls);

            // Tìm ảnh chính (IsMain = true) để gán vào trường image đại diện
            String mainImageUrl = product.getImages().stream()
                    .filter(img -> img.getIsMain() != null && img.getIsMain())
                    .map(ProductImage::getImageUrl)
                    .findFirst()
                    .orElse(allUrls.get(0)); // Nếu không có cái nào là Main, lấy đại cái đầu tiên

            productDTO.setImage(mainImageUrl);
        }
        // ------------------------------------------

        return productDTO;
    }

    @Override
    public Page<ProductDTO> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productPage = productRepo.findAll(pageable);
        return productPage.map(product -> convertEntity2DTO(product, new ProductDTO()));
    }

    @Override
    @Transactional
    public ProductDTO save(ProductDTO productDTO) {
        Product product = convertDTO2Entity(productDTO, new Product());
        Product savedProduct = productRepo.save(product);
        return convertEntity2DTO(savedProduct, new ProductDTO());
    }

    @Override
    @Transactional
    public ProductDTO update(ProductDTO productDTO) {
        Optional<Product> optionalProduct = productRepo.findById(productDTO.getProductId());
        if (optionalProduct.isPresent()) {
            Product product = convertDTO2Entity(productDTO, optionalProduct.get());
            Product updatedProduct = productRepo.save(product);
            return convertEntity2DTO(updatedProduct, new ProductDTO());
        }
        return null;
    }

    @Override
    @Transactional
    public ProductDTO delete(Integer id) {
        Optional<Product> optionalProduct = productRepo.findById(id);
        if (optionalProduct.isPresent()) {
            Product product = optionalProduct.get();
            product.setStatus(0);
            productRepo.save(product);
            return convertEntity2DTO(product, new ProductDTO());
        }
        return null;
    }

    @Override
    public ProductDTO findById(Integer id) {
        // Sử dụng findById và map để đổ dữ liệu bao gồm cả list ảnh
        return productRepo.findById(id)
                .map(product -> convertEntity2DTO(product, new ProductDTO()))
                .orElse(null);
    }

    @Override
    public Page<ProductDTO> searchJob(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepo.searchProducts(keyword, pageable);
        return products.map(p -> convertEntity2DTO(p, new ProductDTO()));
    }
}