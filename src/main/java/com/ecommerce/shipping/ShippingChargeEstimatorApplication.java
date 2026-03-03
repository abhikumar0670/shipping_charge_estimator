package com.ecommerce.shipping;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * Main entry point for the E-Commerce Shipping Charge Estimator application.
 * <p>
 * This application simulates a B2B e-commerce marketplace that helps Kirana stores
 * discover and order the products they need to run their shops.
 * </p>
 */
@SpringBootApplication
@EnableCaching
public class ShippingChargeEstimatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShippingChargeEstimatorApplication.class, args);
    }
}
