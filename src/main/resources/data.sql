-- ===================================================================
-- Sample Data for E-Commerce Shipping Charge Estimator
-- ===================================================================

-- Sellers (id, name, latitude, longitude)
INSERT INTO sellers (id, name, latitude, longitude) VALUES (1, 'Seller A', 28.7041, 77.1025);
INSERT INTO sellers (id, name, latitude, longitude) VALUES (2, 'Seller B', 19.0760, 72.8777);
INSERT INTO sellers (id, name, latitude, longitude) VALUES (3, 'Seller C', 13.0827, 80.2707);
INSERT INTO sellers (id, name, latitude, longitude) VALUES (4, 'Seller D', 22.5726, 88.3639);
INSERT INTO sellers (id, name, latitude, longitude) VALUES (5, 'Seller E', 12.9716, 77.5946);

-- Customers (id, name, phone_number, latitude, longitude)
INSERT INTO customers (id, name, phone_number, latitude, longitude) VALUES (1, 'Customer A', '9876543210', 26.9124, 75.7873);
INSERT INTO customers (id, name, phone_number, latitude, longitude) VALUES (2, 'Customer B', '9876543211', 17.3850, 78.4867);
INSERT INTO customers (id, name, phone_number, latitude, longitude) VALUES (3, 'Customer C', '9876543212', 23.0225, 72.5714);
INSERT INTO customers (id, name, phone_number, latitude, longitude) VALUES (4, 'Customer D', '9876543213', 11.0168, 76.9558);
INSERT INTO customers (id, name, phone_number, latitude, longitude) VALUES (5, 'Customer E', '9876543214', 25.5941, 85.1376);

-- Warehouses (id, name, latitude, longitude)
INSERT INTO warehouses (id, name, latitude, longitude) VALUES (1, 'Warehouse Delhi', 28.6139, 77.2090);
INSERT INTO warehouses (id, name, latitude, longitude) VALUES (2, 'Warehouse Mumbai', 19.0760, 72.8777);
INSERT INTO warehouses (id, name, latitude, longitude) VALUES (3, 'Warehouse Chennai', 13.0827, 80.2707);
INSERT INTO warehouses (id, name, latitude, longitude) VALUES (4, 'Warehouse Kolkata', 22.5726, 88.3639);
INSERT INTO warehouses (id, name, latitude, longitude) VALUES (5, 'Warehouse Bangalore', 12.9716, 77.5946);

-- Products (id, name, price, weight_in_kg, length, width, height, seller_id)
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (1, 'Laptop', 75000.00, 2.5, 40.0, 30.0, 5.0, 1);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (2, 'Smartphone', 25000.00, 0.3, 15.0, 7.0, 1.0, 1);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (3, 'Washing Machine', 35000.00, 30.0, 60.0, 60.0, 85.0, 2);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (4, 'Headphones', 3000.00, 0.2, 20.0, 18.0, 8.0, 2);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (5, 'Refrigerator', 45000.00, 50.0, 60.0, 65.0, 170.0, 3);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (6, 'Book', 500.00, 0.5, 25.0, 18.0, 2.0, 3);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (7, 'Television', 55000.00, 15.0, 120.0, 15.0, 70.0, 4);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (8, 'Microwave', 12000.00, 12.0, 50.0, 35.0, 30.0, 4);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (9, 'Shoes', 4000.00, 0.8, 35.0, 20.0, 15.0, 5);
INSERT INTO products (id, name, price, weight_in_kg, length, width, height, seller_id) VALUES (10, 'Watch', 15000.00, 0.1, 10.0, 8.0, 5.0, 5);
