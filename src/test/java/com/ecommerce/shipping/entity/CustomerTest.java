package com.ecommerce.shipping.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Customer} entity.
 */
class CustomerTest {

    @Test
    void testBuilder() {
        // Arrange & Act
        Customer customer = Customer.builder()
                .id(1L)
                .name("Kirana Store 1")
                .phoneNumber("9876543210")
                .address("123 Main Street")
                .city("Delhi")
                .pincode("110001")
                .latitude(28.6139)
                .longitude(77.2090)
                .build();

        // Assert
        assertNotNull(customer, "Customer should be created");
        assertEquals(1L, customer.getId());
        assertEquals("Kirana Store 1", customer.getName());
        assertEquals("9876543210", customer.getPhoneNumber());
        assertEquals("123 Main Street", customer.getAddress());
        assertEquals("Delhi", customer.getCity());
        assertEquals("110001", customer.getPincode());
        assertEquals(28.6139, customer.getLatitude());
        assertEquals(77.2090, customer.getLongitude());
    }

    @Test
    void testNoArgsConstructor() {
        // Act
        Customer customer = new Customer();

        // Assert
        assertNotNull(customer, "Customer should be created with no-args constructor");
        assertNull(customer.getId());
        assertNull(customer.getName());
        assertNull(customer.getPhoneNumber());
        assertNull(customer.getAddress());
        assertNull(customer.getCity());
        assertNull(customer.getPincode());
        assertNull(customer.getLatitude());
        assertNull(customer.getLongitude());
    }

    @Test
    void testAllArgsConstructor() {
        // Act
        Customer customer = new Customer(
                1L,
                "Kirana Store 1",
                "9876543210",
                "123 Main Street",
                "Delhi",
                "110001",
                28.6139,
                77.2090
        );

        // Assert
        assertNotNull(customer);
        assertEquals(1L, customer.getId());
        assertEquals("Kirana Store 1", customer.getName());
        assertEquals("9876543210", customer.getPhoneNumber());
        assertEquals("123 Main Street", customer.getAddress());
        assertEquals("Delhi", customer.getCity());
        assertEquals("110001", customer.getPincode());
        assertEquals(28.6139, customer.getLatitude());
        assertEquals(77.2090, customer.getLongitude());
    }

    @Test
    void testSettersAndGetters() {
        // Arrange
        Customer customer = new Customer();

        // Act
        customer.setId(2L);
        customer.setName("Test Store");
        customer.setPhoneNumber("9123456789");
        customer.setAddress("456 Test Road");
        customer.setCity("Mumbai");
        customer.setPincode("400001");
        customer.setLatitude(19.0760);
        customer.setLongitude(72.8777);

        // Assert
        assertEquals(2L, customer.getId());
        assertEquals("Test Store", customer.getName());
        assertEquals("9123456789", customer.getPhoneNumber());
        assertEquals("456 Test Road", customer.getAddress());
        assertEquals("Mumbai", customer.getCity());
        assertEquals("400001", customer.getPincode());
        assertEquals(19.0760, customer.getLatitude());
        assertEquals(72.8777, customer.getLongitude());
    }

    @Test
    void testToString() {
        // Arrange
        Customer customer = Customer.builder()
                .id(1L)
                .name("Kirana Store 1")
                .phoneNumber("9876543210")
                .city("Delhi")
                .build();

        // Act
        String result = customer.toString();

        // Assert
        assertNotNull(result);
        assertTrue(result.contains("Customer"), "toString should contain class name");
        assertTrue(result.contains("id=1"), "toString should contain id");
        assertTrue(result.contains("Kirana Store 1"), "toString should contain name");
        assertTrue(result.contains("9876543210"), "toString should contain phone number");
    }

    @Test
    void testBuilderWithPartialData() {
        // Arrange & Act
        Customer customer = Customer.builder()
                .name("Partial Store")
                .city("Bangalore")
                .build();

        // Assert
        assertNotNull(customer);
        assertNull(customer.getId());
        assertEquals("Partial Store", customer.getName());
        assertEquals("Bangalore", customer.getCity());
        assertNull(customer.getPhoneNumber());
        assertNull(customer.getLatitude());
    }

    @Test
    void testBoundaryLatitude() {
        // Arrange & Act
        Customer customer1 = Customer.builder().latitude(90.0).build();
        Customer customer2 = Customer.builder().latitude(-90.0).build();

        // Assert
        assertEquals(90.0, customer1.getLatitude(), "Should accept max latitude");
        assertEquals(-90.0, customer2.getLatitude(), "Should accept min latitude");
    }

    @Test
    void testBoundaryLongitude() {
        // Arrange & Act
        Customer customer1 = Customer.builder().longitude(180.0).build();
        Customer customer2 = Customer.builder().longitude(-180.0).build();

        // Assert
        assertEquals(180.0, customer1.getLongitude(), "Should accept max longitude");
        assertEquals(-180.0, customer2.getLongitude(), "Should accept min longitude");
    }

    @Test
    void testValidIndianPhoneNumber() {
        // Arrange & Act
        Customer customer = Customer.builder()
                .phoneNumber("9876543210")
                .build();

        // Assert
        assertEquals("9876543210", customer.getPhoneNumber());
    }

    @Test
    void testValidPincode() {
        // Arrange & Act
        Customer customer = Customer.builder()
                .pincode("110001")
                .build();

        // Assert
        assertEquals("110001", customer.getPincode());
        assertEquals(6, customer.getPincode().length());
    }

    @Test
    void testLongAddress() {
        // Arrange
        String longAddress = "A".repeat(255);

        // Act
        Customer customer = Customer.builder()
                .address(longAddress)
                .build();

        // Assert
        assertEquals(255, customer.getAddress().length());
        assertEquals(longAddress, customer.getAddress());
    }

    @Test
    void testLongName() {
        // Arrange
        String longName = "B".repeat(100);

        // Act
        Customer customer = Customer.builder()
                .name(longName)
                .build();

        // Assert
        assertEquals(100, customer.getName().length());
        assertEquals(longName, customer.getName());
    }

    @Test
    void testNullableFields() {
        // Arrange & Act
        Customer customer = new Customer();
        customer.setName(null);
        customer.setPhoneNumber(null);

        // Assert - No exception should be thrown when setting to null
        assertNull(customer.getName());
        assertNull(customer.getPhoneNumber());
    }
}
