CREATE DATABASE IF NOT EXISTS ss14_transaction;
USE ss14_transaction;

DROP TABLE IF EXISTS accounts;
CREATE TABLE accounts (
    id INT PRIMARY KEY AUTO_INCREMENT,
    balance DECIMAL(15,2) NOT NULL
);

DROP PROCEDURE IF EXISTS transfer_funds;

DELIMITER //

CREATE PROCEDURE transfer_funds(
    IN in_from_id INT,
    IN in_to_id INT,
    IN in_amount DECIMAL(15,2),
    OUT out_result VARCHAR(255)
)
BEGIN
    DECLARE balance_from DECIMAL(15,2);
    DECLARE balance_to DECIMAL(15,2);

    SELECT balance INTO balance_from FROM accounts WHERE id = in_from_id FOR UPDATE;
    SELECT balance INTO balance_to FROM accounts WHERE id = in_to_id FOR UPDATE;

    IF balance_from IS NULL THEN
        SET out_result = 'Không tìm thấy người gửi !';
    ELSEIF balance_to IS NULL THEN
        SET out_result = 'Không tìm thấy người nhận !';
    ELSEIF in_from_id = in_to_id THEN
        SET out_result = 'Người gửi và người nhận phải khác nhau !';
    ELSEIF in_amount <= 0 THEN
        SET out_result = 'Số tiền chuyển phải lớn hơn 0 !';
    ELSEIF balance_from < in_amount THEN
        SET out_result = 'Người gửi không đủ tiền !';
    ELSE
        UPDATE accounts SET balance = balance - in_amount WHERE id = in_from_id;
        UPDATE accounts SET balance = balance + in_amount WHERE id = in_to_id;
        SET out_result = 'Chuyển tiền thành công !';
    END IF;
END //

DELIMITER ;

INSERT INTO accounts (balance) VALUES (10000), (10000);
