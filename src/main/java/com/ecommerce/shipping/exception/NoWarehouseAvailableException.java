package com.ecommerce.shipping.exception;

/**
 * Thrown when no warehouses are available in the system.
 */
public class NoWarehouseAvailableException extends RuntimeException {

    public NoWarehouseAvailableException(String message) {
        super(message);
    }
}
