-- Initialize database schema and default data
-- This script runs automatically when PostgreSQL container starts

-- Create extensions if needed
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Insert default roles
INSERT INTO roles (name) VALUES ('buyer') ON CONFLICT DO NOTHING;
INSERT INTO roles (name) VALUES ('seller') ON CONFLICT DO NOTHING;
INSERT INTO roles (name) VALUES ('admin') ON CONFLICT DO NOTHING;

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
CREATE INDEX IF NOT EXISTS idx_users_is_active ON users(is_active);
CREATE INDEX IF NOT EXISTS idx_products_store_id ON products(store_id);
CREATE INDEX IF NOT EXISTS idx_products_type ON products(type);
CREATE INDEX IF NOT EXISTS idx_orders_store_id ON orders(store_id);
CREATE INDEX IF NOT EXISTS idx_orders_product_id ON orders(product_id);
CREATE INDEX IF NOT EXISTS idx_orders_status ON orders(status);
CREATE INDEX IF NOT EXISTS idx_reviews_product_id ON reviews(product_id);
CREATE INDEX IF NOT EXISTS idx_reviews_user_id ON reviews(user_id);
CREATE INDEX IF NOT EXISTS idx_carts_user_id ON carts(user_id);
CREATE INDEX IF NOT EXISTS idx_carts_is_active ON carts(is_active);
CREATE INDEX IF NOT EXISTS idx_inventory_product_id ON inventories(product_id);

-- Add comments to tables for documentation
COMMENT ON TABLE users IS 'Stores user account information';
COMMENT ON TABLE roles IS 'User role definitions (buyer, seller, admin)';
COMMENT ON TABLE admins IS 'Admin-specific user information';
COMMENT ON TABLE sellers IS 'Seller-specific user information';
COMMENT ON TABLE stores IS 'Store information owned by sellers';
COMMENT ON TABLE products IS 'Products listed in stores';
COMMENT ON TABLE inventories IS 'Product inventory tracking';
COMMENT ON TABLE carts IS 'User shopping carts';
COMMENT ON TABLE orders IS 'Order transactions';
COMMENT ON TABLE payments IS 'Payment method information';
COMMENT ON TABLE reviews IS 'Product reviews by users';
