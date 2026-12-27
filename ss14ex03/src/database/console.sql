USE ss14_transaction;

DROP PROCEDURE IF EXISTS delete_students_by_age;

DELIMITER //

CREATE PROCEDURE delete_students_by_age(
    IN in_age INT
)
BEGIN
    DELETE FROM students
    WHERE age < in_age;
END //

DELIMITER ;
