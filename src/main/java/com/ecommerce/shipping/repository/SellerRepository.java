package com.ecommerce.shipping.repository;

import com.ecommerce.shipping.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Seller entity operations.
 */
@Repository
public interface SellerRepository extends JpaRepository<Seller, Long> {
}
