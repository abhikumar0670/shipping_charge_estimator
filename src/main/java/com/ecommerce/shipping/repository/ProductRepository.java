package com.ecommerce.shipping.repository;

import com.ecommerce.shipping.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Product entity operations.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /** Find all products listed by a specific seller. */
    List<Product> findBySellerId(Long sellerId);
}
