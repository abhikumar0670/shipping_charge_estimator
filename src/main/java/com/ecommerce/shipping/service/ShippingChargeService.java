package com.ecommerce.shipping.service;

import com.ecommerce.shipping.dto.*;
import com.ecommerce.shipping.entity.Customer;
import com.ecommerce.shipping.entity.Product;
import com.ecommerce.shipping.entity.Seller;
import com.ecommerce.shipping.enums.DeliverySpeed;
import com.ecommerce.shipping.enums.TransportMode;
import com.ecommerce.shipping.exception.ResourceNotFoundException;
import com.ecommerce.shipping.repository.CustomerRepository;
import com.ecommerce.shipping.repository.ProductRepository;
import com.ecommerce.shipping.repository.SellerRepository;
import com.ecommerce.shipping.strategy.TransportPricingStrategy;
import com.ecommerce.shipping.strategy.TransportPricingStrategyFactory;
import com.ecommerce.shipping.util.HaversineUtil;
import org.springframework.stereotype.Service;

/**
 * Service for shipping charge calculations.
 */
@Service
public class ShippingChargeService {

    private final SellerRepository sellerRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final TransportPricingStrategyFactory strategyFactory;
    private final WarehouseService warehouseService;

    public ShippingChargeService(SellerRepository sellerRepository,
                                 CustomerRepository customerRepository,
                                 ProductRepository productRepository,
                                 TransportPricingStrategyFactory strategyFactory,
                                 WarehouseService warehouseService) {
        this.sellerRepository = sellerRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.strategyFactory = strategyFactory;
        this.warehouseService = warehouseService;
    }

    /**
     * Calculates shipping charge for a given seller-customer pair and product.
     *
     * Formula:
     *   shippingCharge = distance × weightInKg × rate
     *   Standard total = ₹10 (base) + shippingCharge
     *   Express  total = ₹10 (base) + (₹1.2 × weightInKg) + shippingCharge
     *
     * @param sellerId      the seller's ID
     * @param customerId    the customer's ID
     * @param productId     the product's ID
     * @param deliverySpeed "STANDARD" or "EXPRESS"
     * @return ShippingChargeResponse with charge breakdown
     */
    public ShippingChargeResponse calculateShippingCharge(Long sellerId, Long customerId,
                                                          Long productId, String deliverySpeed) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seller not found with id: " + sellerId));

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + customerId));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id: " + productId));

        double distanceKm = HaversineUtil.calculateDistance(
                seller.getLatitude(), seller.getLongitude(),
                customer.getLatitude(), customer.getLongitude());

        DeliverySpeed speed = DeliverySpeed.fromString(deliverySpeed);
        TransportMode mode = TransportMode.fromDistance(distanceKm);
        TransportPricingStrategy strategy = strategyFactory.getStrategy(distanceKm);

        double shippingCharge = strategy.calculateShippingCharge(distanceKm, product.getWeightInKg());
        double totalCharge = speed.getBaseCharge() + speed.getExtraChargePerKg() * product.getWeightInKg() + shippingCharge;

        return ShippingChargeResponse.builder()
                .shippingCharge(Math.round(totalCharge * 100.0) / 100.0)
                .transportMode(mode.getDisplayName())
                .deliverySpeed(speed.name())
                .distanceKm(Math.round(distanceKm * 100.0) / 100.0)
                .build();
    }

    /**
     * Calculates shipping charge using the nearest warehouse to the seller.
     * Distance is measured from warehouse to customer.
     *
     * @param request the ShippingChargeCalculateRequest
     * @return ShippingChargeCalculateResponse with charge and nearest warehouse info
     */
    public ShippingChargeCalculateResponse calculateShippingChargeWithNearestWarehouse(
            ShippingChargeCalculateRequest request) {

        Seller seller = sellerRepository.findById(request.getSellerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Seller not found with id: " + request.getSellerId()));

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Customer not found with id: " + request.getCustomerId()));

        // Find nearest warehouse to the seller
        NearestWarehouseResponse nearestWarehouse =
                warehouseService.findNearestWarehouse(request.getSellerId());

        // Distance from warehouse to customer
        double distanceKm = HaversineUtil.calculateDistance(
                nearestWarehouse.getWarehouseLocation().getLatitude(),
                nearestWarehouse.getWarehouseLocation().getLongitude(),
                customer.getLatitude(), customer.getLongitude());

        // Get products for seller and compute average weight
        var products = productRepository.findBySellerId(request.getSellerId());
        if (products.isEmpty()) {
            throw new ResourceNotFoundException(
                    "No products found for seller with id: " + request.getSellerId());
        }
        double avgWeight = products.stream()
                .mapToDouble(Product::getWeightInKg)
                .average()
                .orElse(0.0);

        DeliverySpeed speed = DeliverySpeed.fromString(request.getDeliverySpeed());
        TransportMode mode = TransportMode.fromDistance(distanceKm);
        TransportPricingStrategy strategy = strategyFactory.getStrategy(distanceKm);

        double shippingCharge = strategy.calculateShippingCharge(distanceKm, avgWeight);
        double totalCharge = speed.getBaseCharge() + speed.getExtraChargePerKg() * avgWeight + shippingCharge;

        return ShippingChargeCalculateResponse.builder()
                .shippingCharge(Math.round(totalCharge * 100.0) / 100.0)
                .transportMode(mode.getDisplayName())
                .deliverySpeed(speed.name())
                .distanceKm(Math.round(distanceKm * 100.0) / 100.0)
                .nearestWarehouse(nearestWarehouse)
                .build();
    }
}
