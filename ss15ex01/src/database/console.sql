CREATE DATABASE IF NOT EXISTS ProductManagement;
USE ProductManagement;

DROP TABLE IF EXISTS Product;
CREATE TABLE Product (
    Product_Id INT PRIMARY KEY AUTO_INCREMENT,
    Product_Name VARCHAR(100) NOT NULL UNIQUE,
    Product_Price FLOAT NOT NULL CHECK (Product_Price > 0),
    Product_Title VARCHAR(200) NOT NULL,
    Product_created DATE NOT NULL,
    Product_catalog VARCHAR(100) NOT NULL,
    Product_Status BIT DEFAULT 1
);

DROP PROCEDURE IF EXISTS get_all_products;
DROP PROCEDURE IF EXISTS check_catalog_exists;
DROP PROCEDURE IF EXISTS check_product_name_exists;
DROP PROCEDURE IF EXISTS add_product;
DROP PROCEDURE IF EXISTS update_product;
DROP PROCEDURE IF EXISTS delete_product;
DROP PROCEDURE IF EXISTS find_product_by_id;
DROP PROCEDURE IF EXISTS search_product_by_name;
DROP PROCEDURE IF EXISTS count_product_by_catalog;

DELIMITER //

CREATE PROCEDURE get_all_products()
BEGIN
    SELECT Product_Id, Product_Name, CAST(Product_Price AS DOUBLE) AS Product_Price,
           Product_Title, Product_created, Product_catalog, Product_Status
    FROM Product;
END //

CREATE PROCEDURE check_catalog_exists(
    IN in_catalog VARCHAR(100),
    OUT out_exists BIT
)
BEGIN
    SELECT COUNT(*) > 0 INTO out_exists
    FROM Product
    WHERE Product_catalog = in_catalog;
END //

CREATE PROCEDURE check_product_name_exists(
    IN in_name VARCHAR(100),
    IN in_id INT,
    OUT out_exists BIT
)
BEGIN
    SELECT COUNT(*) > 0 INTO out_exists
    FROM Product
    WHERE Product_Name = in_name AND Product_Id <> in_id;
END //

CREATE PROCEDURE add_product(
    IN in_name VARCHAR(100),
    IN in_price FLOAT,
    IN in_title VARCHAR(200),
    IN in_created DATE,
    IN in_catalog VARCHAR(100),
    IN in_status BIT
)
BEGIN
    INSERT INTO Product (Product_Name, Product_Price, Product_Title, Product_created, Product_catalog, Product_Status)
    VALUES (in_name, in_price, in_title, in_created, in_catalog, in_status);
END //

CREATE PROCEDURE update_product(
    IN in_id INT,
    IN in_name VARCHAR(100),
    IN in_price FLOAT,
    IN in_title VARCHAR(200),
    IN in_created DATE,
    IN in_catalog VARCHAR(100),
    IN in_status BIT
)
BEGIN
    UPDATE Product
    SET Product_Name = in_name,
        Product_Price = in_price,
        Product_Title = in_title,
        Product_created = in_created,
        Product_catalog = in_catalog,
        Product_Status = in_status
    WHERE Product_Id = in_id;
END //

CREATE PROCEDURE delete_product(
    IN in_id INT
)
BEGIN
    DELETE FROM Product
    WHERE Product_Id = in_id;
END //

CREATE PROCEDURE find_product_by_id(
    IN in_id INT
)
BEGIN
    SELECT Product_Id, Product_Name, CAST(Product_Price AS DOUBLE) AS Product_Price,
           Product_Title, Product_created, Product_catalog, Product_Status
    FROM Product
    WHERE Product_Id = in_id;
END //

CREATE PROCEDURE search_product_by_name(
    IN in_name VARCHAR(100)
)
BEGIN
    SELECT Product_Id, Product_Name, CAST(Product_Price AS DOUBLE) AS Product_Price,
           Product_Title, Product_created, Product_catalog, Product_Status
    FROM Product
    WHERE Product_Name LIKE CONCAT('%', in_name, '%');
END //

CREATE PROCEDURE count_product_by_catalog()
BEGIN
    SELECT Product_catalog, COUNT(*) AS Product_count
    FROM Product
    GROUP BY Product_catalog;
END //

DELIMITER ;

CALL add_product('iPhone 15', 19990000, 'Điện thoại Apple iPhone 15 128GB', '2024-01-15', 'Điện thoại', 1);
CALL add_product('Samsung Galaxy S24', 17500000, 'Điện thoại Samsung Galaxy S24', '2024-02-20', 'Điện thoại', 1);
CALL add_product('Dell Inspiron 15', 15500000, 'Laptop Dell Inspiron 15 inch', '2024-03-10', 'Laptop', 1);
CALL add_product('Chuột Logitech M331', 350000, 'Chuột không dây Logitech M331', '2024-04-05', 'Phụ kiện', 0);
CALL get_all_products();
