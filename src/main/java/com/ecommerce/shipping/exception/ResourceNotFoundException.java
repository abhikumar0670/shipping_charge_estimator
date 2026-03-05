package com.ecommerce.shipping.exception;

/**
 * Thrown when a requested resource (Customer, Seller, Product, Warehouse)
 * is not found in the database.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
