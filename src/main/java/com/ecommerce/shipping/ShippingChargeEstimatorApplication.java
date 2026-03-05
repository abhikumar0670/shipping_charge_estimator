package com.ecommerce.shipping;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * Entry point for the E-Commerce Shipping Charge Estimator application.
 *
 * Simulates a B2B e-commerce marketplace that helps Kirana stores
 * discover and order products, with intelligent shipping charge calculation.
 */
@SpringBootApplication
@EnableCaching
public class ShippingChargeEstimatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShippingChargeEstimatorApplication.class, args);
    }
}
