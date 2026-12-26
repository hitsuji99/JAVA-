CREATE DATABASE IF NOT EXISTS ss16_student_management;
USE ss16_student_management;

DROP TABLE IF EXISTS Students;
CREATE TABLE Students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    date_of_birth DATE NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

DROP PROCEDURE IF EXISTS get_all_students;
DROP PROCEDURE IF EXISTS add_student;
DROP PROCEDURE IF EXISTS update_student;
DROP PROCEDURE IF EXISTS find_student_by_id;
DROP PROCEDURE IF EXISTS delete_student;

DELIMITER //

CREATE PROCEDURE get_all_students()
BEGIN
    SELECT * FROM Students;
END //

CREATE PROCEDURE add_student(
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
    INSERT INTO Students (full_name, date_of_birth, email)
    VALUES (in_full_name, in_date_of_birth, in_email);
END //

CREATE PROCEDURE update_student(
    IN in_id INT,
    IN in_full_name VARCHAR(100),
    IN in_date_of_birth DATE,
    IN in_email VARCHAR(100)
)
BEGIN
    UPDATE Students
    SET full_name = in_full_name,
        date_of_birth = in_date_of_birth,
        email = in_email
    WHERE student_id = in_id;
END //

CREATE PROCEDURE find_student_by_id(
    IN in_id INT
)
BEGIN
    SELECT * FROM Students
    WHERE student_id = in_id;
END //

CREATE PROCEDURE delete_student(
    IN in_id INT
)
BEGIN
    DELETE FROM Students
    WHERE student_id = in_id;
END //

DELIMITER ;

CALL add_student('Nguyễn Văn An', '2003-05-12', 'an@gmail.com');
CALL add_student('Trần Thị Bình', '2002-11-20', 'binh@gmail.com');
CALL add_student('Lê Văn Cường', '2004-01-08', 'cuong@gmail.com');
CALL get_all_students();

CALL update_student(2, 'Trần Thanh Bình', '2002-11-21', 'thanhbinh@gmail.com');
CALL find_student_by_id(2);

CALL delete_student(3);
CALL get_all_students();
