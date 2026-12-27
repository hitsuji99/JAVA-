CREATE DATABASE IF NOT EXISTS ss14_transaction;
USE ss14_transaction;

DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;

CREATE TABLE products (
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(100) NOT NULL,
    stock INT NOT NULL
);

CREATE TABLE orders (
    id INT PRIMARY KEY AUTO_INCREMENT,
    customer_id INT NOT NULL,
    total_amount DECIMAL(15,2) NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    FOREIGN KEY (product_id) REFERENCES products(id)
);

DROP PROCEDURE IF EXISTS place_order;
DROP PROCEDURE IF EXISTS getProductById;
DROP PROCEDURE IF EXISTS saveStockProduct;

DELIMITER //

CREATE PROCEDURE place_order(
    IN in_customer_id INT,
    IN in_total_amount DECIMAL(15,2),
    IN in_product_id INT,
    IN in_quantity INT
)
BEGIN
    INSERT INTO orders (customer_id, total_amount, product_id, quantity)
    VALUES (in_customer_id, in_total_amount, in_product_id, in_quantity);
END //

CREATE PROCEDURE getProductById(
    IN in_id INT
)
BEGIN
    SELECT * FROM products
    WHERE id = in_id
    FOR UPDATE;
END //

CREATE PROCEDURE saveStockProduct(
    IN in_product_id INT,
    IN in_stock INT
)
BEGIN
    UPDATE products
    SET stock = in_stock
    WHERE id = in_product_id;
END //

DELIMITER ;

INSERT INTO products (product_name, stock) VALUES ('Laptop', 10), ('Điện thoại', 20);
