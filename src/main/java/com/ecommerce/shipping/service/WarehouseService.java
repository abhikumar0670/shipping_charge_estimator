package com.ecommerce.shipping.service;

import com.ecommerce.shipping.dto.LocationDto;
import com.ecommerce.shipping.dto.NearestWarehouseResponse;
import com.ecommerce.shipping.entity.Seller;
import com.ecommerce.shipping.entity.Warehouse;
import com.ecommerce.shipping.exception.NoWarehouseAvailableException;
import com.ecommerce.shipping.exception.ResourceNotFoundException;
import com.ecommerce.shipping.repository.SellerRepository;
import com.ecommerce.shipping.repository.WarehouseRepository;
import com.ecommerce.shipping.util.HaversineUtil;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
 * Service for warehouse-related operations.
 */
@Service
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final SellerRepository sellerRepository;

    public WarehouseService(WarehouseRepository warehouseRepository,
                            SellerRepository sellerRepository) {
        this.warehouseRepository = warehouseRepository;
        this.sellerRepository = sellerRepository;
    }

    /**
     * Finds the nearest warehouse to a given seller.
     * Results are cached by sellerId.
     *
     * @param sellerId the seller's ID
     * @return NearestWarehouseResponse with warehouse details and distance
     */
    @Cacheable(value = "nearestWarehouse", key = "#sellerId")
    public NearestWarehouseResponse findNearestWarehouse(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seller not found with id: " + sellerId));

        List<Warehouse> warehouses = warehouseRepository.findAll();
        if (warehouses.isEmpty()) {
            throw new NoWarehouseAvailableException("No warehouses available in the system");
        }

        Warehouse nearest = warehouses.stream()
                .min(Comparator.comparingDouble(w ->
                        HaversineUtil.calculateDistance(
                                seller.getLatitude(), seller.getLongitude(),
                                w.getLatitude(), w.getLongitude())))
                .orElseThrow(() -> new NoWarehouseAvailableException(
                        "No warehouses available in the system"));

        double distance = HaversineUtil.calculateDistance(
                seller.getLatitude(), seller.getLongitude(),
                nearest.getLatitude(), nearest.getLongitude());

        return NearestWarehouseResponse.builder()
                .warehouseId(nearest.getId())
                .warehouseName(nearest.getName())
                .warehouseLocation(new LocationDto(nearest.getLatitude(), nearest.getLongitude()))
                .distanceFromSellerKm(Math.round(distance * 100.0) / 100.0)
                .build();
    }
}
