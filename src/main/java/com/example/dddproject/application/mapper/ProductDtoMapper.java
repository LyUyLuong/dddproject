package com.example.dddproject.application.mapper;

import com.example.dddproject.application.dto.ProductResponse;
import com.example.dddproject.domain.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductDtoMapper {

    public ProductResponse toResponse(Product product) {
        if (product == null) {
            return null;
        }
        return new ProductResponse(product.getId(), product.getName());
    }

}
