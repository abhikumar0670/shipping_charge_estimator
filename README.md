# E-Commerce Shipping Charge Estimator

A **Spring Boot** backend application that estimates shipping charges for an e-commerce platform based on distance (Haversine formula), product weight, transport mode, and delivery speed.

---

## Tech Stack

| Layer         | Technology                          |
|---------------|-------------------------------------|
| Language      | Java 17                             |
| Framework     | Spring Boot 3.2.3                   |
| Database      | H2 (in-memory)                      |
| ORM           | Spring Data JPA + Hibernate         |
| Validation    | Jakarta Bean Validation             |
| Caching       | Spring Cache (ConcurrentMap)        |
| API Docs      | SpringDoc OpenAPI (Swagger UI)      |
| Build Tool    | Maven                               |
| Testing       | JUnit 5 + Mockito                   |

---

## Project Structure

```
src/main/java/com/ecommerce/shipping/
├── ShippingChargeEstimatorApplication.java   # Main entry point
├── config/
│   ├── CacheConfig.java                      # Cache configuration
│   └── SwaggerConfig.java                    # OpenAPI / Swagger configuration
├── controller/
│   ├── ShippingChargeController.java         # Shipping charge endpoints
│   └── WarehouseController.java              # Warehouse endpoints
├── dto/
│   ├── LocationDto.java                      # Lat/Lng wrapper
│   ├── NearestWarehouseResponse.java         # Nearest warehouse response
│   ├── ShippingChargeCalculateRequest.java   # POST request body
│   ├── ShippingChargeCalculateResponse.java  # POST response
│   └── ShippingChargeResponse.java           # GET response
├── entity/
│   ├── Customer.java                         # id, name, phoneNumber, lat, lng
│   ├── Product.java                          # id, name, price, weight, dimensions, sellerId
│   ├── Seller.java                           # id, name, lat, lng
│   └── Warehouse.java                        # id, name, lat, lng
├── enums/
│   ├── DeliverySpeed.java                    # STANDARD / EXPRESS
│   └── TransportMode.java                    # MINI_VAN / TRUCK / AEROPLANE
├── exception/
│   ├── ErrorResponse.java                    # Standard error body
│   ├── GlobalExceptionHandler.java           # @RestControllerAdvice
│   ├── NoWarehouseAvailableException.java
│   └── ResourceNotFoundException.java
├── repository/
│   ├── CustomerRepository.java
│   ├── ProductRepository.java
│   ├── SellerRepository.java
│   └── WarehouseRepository.java
├── service/
│   ├── ShippingChargeService.java            # Core charge calculation logic
│   └── WarehouseService.java                 # Nearest warehouse logic
├── strategy/
│   ├── AeroplanePricingStrategy.java         # ₹1/km/kg (500+ km)
│   ├── MiniVanPricingStrategy.java           # ₹3/km/kg (0–100 km)
│   ├── TransportPricingStrategy.java         # Strategy interface
│   ├── TransportPricingStrategyFactory.java  # Factory resolver
│   └── TruckPricingStrategy.java             # ₹2/km/kg (100–500 km)
└── util/
    └── HaversineUtil.java                    # Haversine distance calculator
```

---

## Entities

| Entity    | Fields                                                  |
|-----------|---------------------------------------------------------|
| Customer  | id, name, phoneNumber, latitude, longitude              |
| Seller    | id, name, latitude, longitude                           |
| Product   | id, name, price, weightInKg, length, width, height, sellerId |
| Warehouse | id, name, latitude, longitude                           |

---

## Business Logic

### Transport Mode (by distance)

| Distance         | Mode      | Rate (₹/km/kg) |
|------------------|-----------|-----------------|
| 0 – 100 km       | Mini Van  | ₹3              |
| 100 – 500 km     | Truck     | ₹2              |
| 500+ km           | Aeroplane | ₹1              |

### Delivery Speed

| Speed    | Base Fee | Extra Fee        |
|----------|----------|------------------|
| STANDARD | ₹10      | —                |
| EXPRESS  | ₹10      | + ₹1.2 per kg   |

### Shipping Charge Formula

```
shippingCharge = distance × weightInKg × rate
totalCharge (STANDARD) = ₹10 + shippingCharge
totalCharge (EXPRESS)  = ₹10 + (₹1.2 × weightInKg) + shippingCharge
```

---

## API Endpoints

### 1. Find Nearest Warehouse

```
GET /api/v1/warehouse/nearest?sellerId={id}
```

**Response:**
```json
{
  "warehouseId": 1,
  "warehouseName": "Warehouse Delhi",
  "warehouseLocation": { "latitude": 28.6139, "longitude": 77.2090 },
  "distanceFromSellerKm": 12.35
}
```

### 2. Calculate Shipping Charge (by product)

```
GET /api/v1/shipping-charge?sellerId=1&customerId=1&productId=1&deliverySpeed=STANDARD
```

**Response:**
```json
{
  "shippingCharge": 1195.0,
  "transportMode": "Truck",
  "deliverySpeed": "STANDARD",
  "distanceKm": 238.96
}
```

### 3. Calculate Shipping Charge (via nearest warehouse)

```
POST /api/v1/shipping-charge/calculate
Content-Type: application/json

{
  "sellerId": 1,
  "customerId": 1,
  "deliverySpeed": "EXPRESS"
}
```

**Response:**
```json
{
  "shippingCharge": 1200.0,
  "transportMode": "Truck",
  "deliverySpeed": "EXPRESS",
  "distanceKm": 230.0,
  "nearestWarehouse": {
    "warehouseId": 1,
    "warehouseName": "Warehouse Delhi",
    "warehouseLocation": { "latitude": 28.6139, "longitude": 77.2090 },
    "distanceFromSellerKm": 12.35
  }
}
```

---

## How to Run

### Prerequisites
- Java 17+ (JDK)
- Maven 3.8+

### Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

The application starts at **http://localhost:8080**.

### Swagger UI

Open **http://localhost:8080/swagger-ui.html** to explore and test APIs.

### H2 Console

Open **http://localhost:8080/h2-console** with:
- JDBC URL: `jdbc:h2:mem:shippingdb`
- Username: `sa`
- Password: *(empty)*

### Run Tests

```bash
mvn test
```

---

## Design Patterns Used

- **Strategy Pattern** — Transport pricing strategies (MiniVan, Truck, Aeroplane) are interchangeable implementations resolved by a factory based on distance.
- **Factory Pattern** — `TransportPricingStrategyFactory` resolves the correct strategy at runtime.
- **DTO Pattern** — Request/Response objects decouple API contracts from entities.
- **Repository Pattern** — Spring Data JPA repositories for data access.

---

## Caching

The nearest warehouse lookup is cached per seller ID using Spring's `@Cacheable` annotation with an in-memory `ConcurrentMapCacheManager`.

---

## Exception Handling

A `@RestControllerAdvice` global exception handler returns consistent `ErrorResponse` objects:

| Exception                      | HTTP Status |
|-------------------------------|-------------|
| ResourceNotFoundException      | 404         |
| NoWarehouseAvailableException  | 404         |
| IllegalArgumentException       | 400         |
| MethodArgumentNotValidException| 400         |
| General Exception              | 500         |
