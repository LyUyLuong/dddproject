package com.example.dddproject.infrastructure.persistence;

import com.example.dddproject.infrastructure.persistence.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

interface ProductJpaRepository extends JpaRepository<ProductEntity, Long> {

}
