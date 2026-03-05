package com.ecommerce.shipping.repository;

import com.ecommerce.shipping.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Warehouse entity operations.
 */
@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
}
