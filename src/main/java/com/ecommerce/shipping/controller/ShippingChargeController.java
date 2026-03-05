package com.ecommerce.shipping.controller;

import com.ecommerce.shipping.dto.ShippingChargeCalculateRequest;
import com.ecommerce.shipping.dto.ShippingChargeCalculateResponse;
import com.ecommerce.shipping.dto.ShippingChargeResponse;
import com.ecommerce.shipping.service.ShippingChargeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for shipping charge endpoints.
 */
@RestController
@RequestMapping("/api/v1/shipping-charge")
@Tag(name = "Shipping Charge", description = "Shipping charge calculation operations")
public class ShippingChargeController {

    private final ShippingChargeService shippingChargeService;

    public ShippingChargeController(ShippingChargeService shippingChargeService) {
        this.shippingChargeService = shippingChargeService;
    }

    /**
     * GET /api/v1/shipping-charge?sellerId={}&customerId={}&productId={}&deliverySpeed={}
     *
     * Calculates shipping charge based on seller-customer distance and product weight.
     */
    @GetMapping
    @Operation(summary = "Calculate shipping charge for a specific product")
    public ResponseEntity<ShippingChargeResponse> calculateShippingCharge(
            @RequestParam Long sellerId,
            @RequestParam Long customerId,
            @RequestParam Long productId,
            @RequestParam String deliverySpeed) {
        ShippingChargeResponse response = shippingChargeService
                .calculateShippingCharge(sellerId, customerId, productId, deliverySpeed);
        return ResponseEntity.ok(response);
    }

    /**
     * POST /api/v1/shipping-charge/calculate
     *
     * Calculates shipping charge using the nearest warehouse to the seller.
     * Distance is measured from warehouse to customer.
     */
    @PostMapping("/calculate")
    @Operation(summary = "Calculate shipping charge via nearest warehouse")
    public ResponseEntity<ShippingChargeCalculateResponse> calculateWithNearestWarehouse(
            @Valid @RequestBody ShippingChargeCalculateRequest request) {
        ShippingChargeCalculateResponse response = shippingChargeService
                .calculateShippingChargeWithNearestWarehouse(request);
        return ResponseEntity.ok(response);
    }
}
