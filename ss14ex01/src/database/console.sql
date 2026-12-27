CREATE DATABASE IF NOT EXISTS ss14_transaction;
USE ss14_transaction;

DROP TABLE IF EXISTS students;
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL
);

DROP PROCEDURE IF EXISTS add_students;

DELIMITER //

CREATE PROCEDURE add_students(
    IN in_name VARCHAR(100),
    IN in_age INT
)
BEGIN
    INSERT INTO students (name, age)
    VALUES (in_name, in_age);
END //

DELIMITER ;
