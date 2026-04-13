-- Initialize database with sample data

-- Insert Default Admin User (password: admin123)
-- BCrypt hash for 'admin123'
INSERT INTO users (username, email, password, full_name, role, is_active) 
VALUES ('admin', 'admin@sales.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'System Administrator', 'ADMIN', true)
ON CONFLICT (username) DO NOTHING;

-- Insert Sample Manager
INSERT INTO users (username, email, password, full_name, role, is_active) 
VALUES ('manager', 'manager@sales.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'Store Manager', 'MANAGER', true)
ON CONFLICT (username) DO NOTHING;

-- Insert Sample Cashier
INSERT INTO users (username, email, password, full_name, role, is_active) 
VALUES ('cashier', 'cashier@sales.com', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'John Cashier', 'CASHIER', true)
ON CONFLICT (username) DO NOTHING;

-- Insert Sample Categories
INSERT INTO categories (name, description) VALUES 
('Electronics', 'Electronic devices and accessories'),
('Clothing', 'Apparel and fashion items'),
('Food & Beverages', 'Food and drink products'),
('Home & Garden', 'Home improvement and garden supplies'),
('Books', 'Books and publications'),
('Sports', 'Sports equipment and accessories'),
('Toys', 'Toys and games for children'),
('Health & Beauty', 'Health and beauty products')
ON CONFLICT (name) DO NOTHING;

-- Insert Sample Suppliers
INSERT INTO suppliers (name, phone, email, address) VALUES 
('Tech Supplies Inc', '+1234567890', 'contact@techsupplies.com', '123 Tech Street, Silicon Valley, CA'),
('Fashion Wholesale', '+0987654321', 'info@fashionwholesale.com', '456 Fashion Ave, New York, NY'),
('Food Distributors Ltd', '+1122334455', 'sales@fooddist.com', '789 Market Road, Chicago, IL'),
('Home Depot Wholesale', '+2233445566', 'orders@homedepot.com', '321 Garden Lane, Austin, TX'),
('Book Publishers Co', '+3344556677', 'info@bookpub.com', '654 Library Street, Boston, MA');

-- Insert Sample Products
INSERT INTO products (name, description, price, quantity, barcode, category_id, supplier_id, low_stock_threshold) VALUES 
('Laptop Dell XPS 15', 'High-performance laptop with 16GB RAM', 1299.99, 25, 'LAP001', 1, 1, 5),
('iPhone 15 Pro', 'Latest Apple smartphone', 999.99, 50, 'PHN001', 1, 1, 10),
('Samsung 4K TV 55"', 'Smart TV with 4K resolution', 799.99, 15, 'TV001', 1, 1, 3),
('Wireless Mouse', 'Ergonomic wireless mouse', 29.99, 100, 'MOU001', 1, 1, 20),
('Mechanical Keyboard', 'RGB mechanical gaming keyboard', 89.99, 45, 'KEY001', 1, 1, 15),
('Men T-Shirt', 'Cotton casual t-shirt', 19.99, 200, 'TSH001', 2, 2, 30),
('Women Jeans', 'Slim fit denim jeans', 49.99, 80, 'JEN001', 2, 2, 20),
('Running Shoes', 'Professional running shoes', 79.99, 60, 'SHO001', 2, 2, 15),
('Coffee Beans 1kg', 'Premium arabica coffee beans', 24.99, 150, 'COF001', 3, 3, 40),
('Organic Green Tea', 'Box of 100 tea bags', 12.99, 200, 'TEA001', 3, 3, 50),
('Garden Hose 50ft', 'Flexible garden hose', 34.99, 40, 'HOS001', 4, 4, 10),
('Power Drill', 'Cordless power drill with battery', 129.99, 30, 'DRL001', 4, 4, 8),
('Programming Book', 'Clean Code by Robert Martin', 39.99, 75, 'BOK001', 5, 5, 15),
('Fiction Novel', 'Bestselling fiction novel', 14.99, 120, 'BOK002', 5, 5, 25);
