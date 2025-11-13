package com.example.dddproject.infrastructure.persistence.mapper;

import com.example.dddproject.domain.model.Product;
import com.example.dddproject.infrastructure.persistence.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductEntity toEntity(Product domain) {
        if (domain == null) {
            return null;
        }
        return new ProductEntity(domain.getId(), domain.getName());
    }

    public Product toDomain(ProductEntity entity) {
        if (entity == null) {
            return null;
        }
        return new Product(entity.getId(), entity.getName());
    }

}
