package com.ecommerce.shipping.controller;

import com.ecommerce.shipping.dto.NearestWarehouseResponse;
import com.ecommerce.shipping.service.WarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for warehouse-related endpoints.
 */
@RestController
@RequestMapping("/api/v1/warehouse")
@Tag(name = "Warehouse", description = "Warehouse operations")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    /**
     * GET /api/v1/warehouse/nearest?sellerId={id}
     *
     * Finds the nearest warehouse to a given seller using the Haversine formula.
     *
     * @param sellerId the seller's ID
     * @return NearestWarehouseResponse
     */
    @GetMapping("/nearest")
    @Operation(summary = "Find nearest warehouse to a seller")
    public ResponseEntity<NearestWarehouseResponse> findNearestWarehouse(
            @RequestParam Long sellerId) {
        NearestWarehouseResponse response = warehouseService.findNearestWarehouse(sellerId);
        return ResponseEntity.ok(response);
    }
}
