package com.ecommerce.shipping.service;

import com.ecommerce.shipping.dto.ShippingChargeResponse;
import com.ecommerce.shipping.entity.Customer;
import com.ecommerce.shipping.entity.Product;
import com.ecommerce.shipping.entity.Seller;
import com.ecommerce.shipping.exception.ResourceNotFoundException;
import com.ecommerce.shipping.repository.CustomerRepository;
import com.ecommerce.shipping.repository.ProductRepository;
import com.ecommerce.shipping.repository.SellerRepository;
import com.ecommerce.shipping.strategy.AeroplanePricingStrategy;
import com.ecommerce.shipping.strategy.MiniVanPricingStrategy;
import com.ecommerce.shipping.strategy.TransportPricingStrategyFactory;
import com.ecommerce.shipping.strategy.TruckPricingStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ShippingChargeService}.
 */
@ExtendWith(MockitoExtension.class)
class ShippingChargeServiceTest {

    @Mock
    private SellerRepository sellerRepository;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private WarehouseService warehouseService;

    private TransportPricingStrategyFactory strategyFactory;

    private ShippingChargeService shippingChargeService;

    @BeforeEach
    void setUp() {
        strategyFactory = new TransportPricingStrategyFactory(List.of(
                new MiniVanPricingStrategy(),
                new TruckPricingStrategy(),
                new AeroplanePricingStrategy()
        ));
        shippingChargeService = new ShippingChargeService(
                sellerRepository, customerRepository, productRepository,
                strategyFactory, warehouseService);
    }

    @Test
    void testCalculateShippingChargeStandard() {
        // Delhi seller -> Jaipur customer ≈ 237 km (TRUCK zone, rate ₹2)
        Seller seller = new Seller();
        seller.setId(1L);
        seller.setName("Seller A");
        seller.setLatitude(28.7041);
        seller.setLongitude(77.1025);

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setName("Customer A");
        customer.setPhoneNumber("9876543210");
        customer.setLatitude(26.9124);
        customer.setLongitude(75.7873);

        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(75000.0);
        product.setWeightInKg(2.5);
        product.setLength(40.0);
        product.setWidth(30.0);
        product.setHeight(5.0);
        product.setSeller(seller);

        when(sellerRepository.findById(1L)).thenReturn(Optional.of(seller));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        ShippingChargeResponse response = shippingChargeService
                .calculateShippingCharge(1L, 1L, 1L, "STANDARD");

        assertNotNull(response);
        assertEquals("Truck", response.getTransportMode());
        assertEquals("STANDARD", response.getDeliverySpeed());
        assertTrue(response.getDistanceKm() > 220 && response.getDistanceKm() < 260);
        // STANDARD: ₹10 + (distance * 2.5 * 2)
        assertTrue(response.getShippingCharge() > 0);

        verify(sellerRepository).findById(1L);
        verify(customerRepository).findById(1L);
        verify(productRepository).findById(1L);
    }

    @Test
    void testCalculateShippingChargeExpress() {
        Seller seller = new Seller();
        seller.setId(1L);
        seller.setLatitude(28.7041);
        seller.setLongitude(77.1025);

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setLatitude(26.9124);
        customer.setLongitude(75.7873);

        Product product = new Product();
        product.setId(1L);
        product.setWeightInKg(2.5);
        product.setSeller(seller);

        when(sellerRepository.findById(1L)).thenReturn(Optional.of(seller));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        ShippingChargeResponse response = shippingChargeService
                .calculateShippingCharge(1L, 1L, 1L, "EXPRESS");

        assertNotNull(response);
        assertEquals("EXPRESS", response.getDeliverySpeed());
        // EXPRESS: ₹10 + ₹1.2*2.5 + (distance * 2.5 * 2)
        // Express charge should be higher than standard
        assertTrue(response.getShippingCharge() > 0);
    }

    @Test
    void testCalculateShippingChargeSellerNotFound() {
        when(sellerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> shippingChargeService.calculateShippingCharge(99L, 1L, 1L, "STANDARD"));
    }

    @Test
    void testCalculateShippingChargeCustomerNotFound() {
        Seller seller = new Seller();
        seller.setId(1L);
        when(sellerRepository.findById(1L)).thenReturn(Optional.of(seller));
        when(customerRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> shippingChargeService.calculateShippingCharge(1L, 99L, 1L, "STANDARD"));
    }

    @Test
    void testCalculateShippingChargeProductNotFound() {
        Seller seller = new Seller();
        seller.setId(1L);
        Customer customer = new Customer();
        customer.setId(1L);
        when(sellerRepository.findById(1L)).thenReturn(Optional.of(seller));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> shippingChargeService.calculateShippingCharge(1L, 1L, 99L, "STANDARD"));
    }

    @Test
    void testCalculateShippingChargeInvalidDeliverySpeed() {
        Seller seller = new Seller();
        seller.setId(1L);
        seller.setLatitude(28.7041);
        seller.setLongitude(77.1025);

        Customer customer = new Customer();
        customer.setId(1L);
        customer.setLatitude(26.9124);
        customer.setLongitude(75.7873);

        Product product = new Product();
        product.setId(1L);
        product.setWeightInKg(2.5);
        product.setSeller(seller);

        when(sellerRepository.findById(1L)).thenReturn(Optional.of(seller));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        assertThrows(IllegalArgumentException.class,
                () -> shippingChargeService.calculateShippingCharge(1L, 1L, 1L, "FAST"));
    }
}
