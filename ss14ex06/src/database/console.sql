CREATE DATABASE IF NOT EXISTS ss14_transaction;
USE ss14_transaction;

DROP TABLE IF EXISTS employee_projects;
DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS projects;

CREATE TABLE employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL
);

CREATE TABLE projects (
    id INT PRIMARY KEY AUTO_INCREMENT,
    project_name VARCHAR(100) NOT NULL
);

CREATE TABLE employee_projects (
    employee_id INT,
    project_id INT,
    PRIMARY KEY (employee_id, project_id),
    FOREIGN KEY (employee_id) REFERENCES employees(id),
    FOREIGN KEY (project_id) REFERENCES projects(id)
);

DROP PROCEDURE IF EXISTS assign_employee_to_project;

DELIMITER //

CREATE PROCEDURE assign_employee_to_project(
    IN in_employee_id INT,
    IN in_project_id INT,
    OUT out_result VARCHAR(255)
)
BEGIN
    IF NOT EXISTS (SELECT 1 FROM employees WHERE id = in_employee_id) THEN
        SET out_result = 'Nhân viên không tồn tại !';
    ELSEIF NOT EXISTS (SELECT 1 FROM projects WHERE id = in_project_id) THEN
        SET out_result = 'Dự án không tồn tại !';
    ELSEIF EXISTS (SELECT 1 FROM employee_projects WHERE employee_id = in_employee_id AND project_id = in_project_id) THEN
        SET out_result = 'Nhân viên đã có trong dự án !';
    ELSE
        INSERT INTO employee_projects (employee_id, project_id)
        VALUES (in_employee_id, in_project_id);
        SET out_result = 'Gán nhân viên vào dự án thành công !';
    END IF;
END //

DELIMITER ;

INSERT INTO employees (name) VALUES ('Nguyễn Văn An'), ('Trần Thị Bình');
INSERT INTO projects (project_name) VALUES ('Website bán hàng'), ('Ứng dụng di động');
