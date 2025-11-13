package com.example.dddproject.application.service;

import com.example.dddproject.application.dto.ProductRequest;
import com.example.dddproject.application.dto.ProductResponse;
import com.example.dddproject.application.mapper.ProductDtoMapper;
import com.example.dddproject.domain.model.Product;
import com.example.dddproject.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductDtoMapper dtoMapper;

    public ProductResponse createProduct(ProductRequest request) {
        // Use domain factory method
        Product product = Product.create(request.getName());
        
        Product savedProduct = productRepository.save(product);
        return dtoMapper.toResponse(savedProduct);
    }

    @Transactional(readOnly = true)
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        return dtoMapper.toResponse(product);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll().stream()
                .map(dtoMapper::toResponse)
                .collect(Collectors.toList());
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
        
        // Use domain behavior method
        product.changeName(request.getName());
        
        Product updatedProduct = productRepository.save(product);
        return dtoMapper.toResponse(updatedProduct);
    }

    public void deleteProduct(Long id) {
        if (!productRepository.findById(id).isPresent()) {
            throw new RuntimeException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

}
