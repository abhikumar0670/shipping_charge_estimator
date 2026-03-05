package com.ecommerce.shipping.service;

import com.ecommerce.shipping.dto.NearestWarehouseResponse;
import com.ecommerce.shipping.entity.Seller;
import com.ecommerce.shipping.entity.Warehouse;
import com.ecommerce.shipping.exception.NoWarehouseAvailableException;
import com.ecommerce.shipping.exception.ResourceNotFoundException;
import com.ecommerce.shipping.repository.SellerRepository;
import com.ecommerce.shipping.repository.WarehouseRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link WarehouseService}.
 */
@ExtendWith(MockitoExtension.class)
class WarehouseServiceTest {

    @Mock
    private WarehouseRepository warehouseRepository;
    @Mock
    private SellerRepository sellerRepository;

    @InjectMocks
    private WarehouseService warehouseService;

    @Test
    void testFindNearestWarehouse() {
        Seller seller = new Seller();
        seller.setId(1L);
        seller.setName("Seller A");
        seller.setLatitude(28.7041);
        seller.setLongitude(77.1025);

        Warehouse w1 = new Warehouse();
        w1.setId(1L);
        w1.setName("Warehouse Delhi");
        w1.setLatitude(28.6139);
        w1.setLongitude(77.2090);

        Warehouse w2 = new Warehouse();
        w2.setId(2L);
        w2.setName("Warehouse Mumbai");
        w2.setLatitude(19.0760);
        w2.setLongitude(72.8777);

        when(sellerRepository.findById(1L)).thenReturn(Optional.of(seller));
        when(warehouseRepository.findAll()).thenReturn(List.of(w1, w2));

        NearestWarehouseResponse response = warehouseService.findNearestWarehouse(1L);

        assertNotNull(response);
        assertEquals(1L, response.getWarehouseId());
        assertEquals("Warehouse Delhi", response.getWarehouseName());
        assertTrue(response.getDistanceFromSellerKm() < 20,
                "Delhi warehouse should be very close to Delhi seller");

        verify(sellerRepository).findById(1L);
        verify(warehouseRepository).findAll();
    }

    @Test
    void testFindNearestWarehouseSellerNotFound() {
        when(sellerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> warehouseService.findNearestWarehouse(99L));
    }

    @Test
    void testFindNearestWarehouseNoWarehouses() {
        Seller seller = new Seller();
        seller.setId(1L);
        seller.setLatitude(28.7041);
        seller.setLongitude(77.1025);

        when(sellerRepository.findById(1L)).thenReturn(Optional.of(seller));
        when(warehouseRepository.findAll()).thenReturn(Collections.emptyList());

        assertThrows(NoWarehouseAvailableException.class,
                () -> warehouseService.findNearestWarehouse(1L));
    }
}
