CREATE DATABASE IF NOT EXISTS food_ordering;
USE food_ordering;

CREATE TABLE IF NOT EXISTS users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'CUSTOMER'
);

CREATE TABLE IF NOT EXISTS food_items (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(120) NOT NULL,
  description VARCHAR(500),
  category VARCHAR(60),
  price DECIMAL(10,2) NOT NULL,
  image_url VARCHAR(1000),
  available BOOLEAN NOT NULL DEFAULT TRUE
);

-- Sample menu rows. The backend also inserts sample foods if the table is empty.
INSERT INTO food_items (name, description, category, price, image_url, available)
SELECT 'Classic Veg Burger', 'Crispy veggie patty with lettuce and house sauce.', 'Burgers', 149.00,
'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=800', TRUE
WHERE NOT EXISTS (SELECT 1 FROM food_items WHERE name = 'Classic Veg Burger');

INSERT INTO food_items (name, description, category, price, image_url, available)
SELECT 'Margherita Pizza', 'Tomato, mozzarella and fresh basil.', 'Pizza', 249.00,
'https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=800', TRUE
WHERE NOT EXISTS (SELECT 1 FROM food_items WHERE name = 'Margherita Pizza');

INSERT INTO food_items (name, description, category, price, image_url, available)
SELECT 'Paneer Tikka Bowl', 'Smoky paneer, rice and mint yogurt dressing.', 'Bowls', 219.00,
'https://images.unsplash.com/photo-1512058564366-18510be2db19?w=800', TRUE
WHERE NOT EXISTS (SELECT 1 FROM food_items WHERE name = 'Paneer Tikka Bowl');

INSERT INTO food_items (name, description, category, price, image_url, available)
SELECT 'Chocolate Brownie', 'Warm chocolate brownie dessert.', 'Desserts', 99.00,
'https://images.unsplash.com/photo-1606313564200-e75d5e30476c?w=800', TRUE
WHERE NOT EXISTS (SELECT 1 FROM food_items WHERE name = 'Chocolate Brownie');
