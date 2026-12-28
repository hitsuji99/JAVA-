-- TAO DATABASE va BANG 
CREATE DATABASE IF NOT EXISTS db_clinic_booking;
USE db_clinic_booking;

DROP TABLE IF EXISTS clinic_appointments;
CREATE TABLE clinic_appointments ( 
	appointment_id 				INT PRIMARY KEY AUTO_INCREMENT,
    patient_name 				VARCHAR(100) NOT NULL,
    doctor_name					VARCHAR(100) NOT NULL,
    appointment_time 			DATETIME NOT NULL,
    booking_date				DATETIME NOT NULL,
    duration_minutes 			INT NOT NULL,
    status 						VARCHAR(30) NOT NULL );
DELIMITER //
-- 1 lay danh sach lich hen --
CREATE PROCEDURE get_all_appointments()
BEGIN 
	SELECT * FROM clinic_appointments ORDER BY appointment_id;
END //
-- 2 them moi mot lich hen kham --
CREATE PROCEDURE add_appointment (
	IN in_patient_name 			VARCHAR(100),
    IN in_doctor_name			VARCHAR(100),
    IN in_appointment_time		DATETIME,
    IN in_booking_date			DATETIME,
    IN in_duration_minutes		INT,
    IN in_status				VARCHAR(30)
)
BEGIN 
	INSERT INTO clinic_appointments (patient_name, doctor_name, appointment_time, booking_date, duration_minutes, status) VALUES 
    ( in_patient_name, in_doctor_name, in_appointment_time, in_booking_date, in_duration_minutes, in_status);
    END //
    -- 3 lay danh sach theo lich hen kham --
    CREATE PROCEDURE search_appointments_by_patient_name(
		IN in_patient_name 		VARCHAR(100)
	)
    BEGIN 
		SELECT * FROM
clinicclinic_appointments WHERE LOWER(patient_name) LIKE CONCAT('%', LOWER(in_patient_name), '%')
	ORDER BY appointments_id;
    END //
    -- 4 cap nhat lich hen kham theo appointments_id -- 
    CREATE PROCEDURE update_appointment (
	IN in_appointment_id 		INT,
    IN in_patient_name 			VARCHAR(100),
    IN in_doctor_name			VARCHAR(100),
    IN in_appointment_time		DATETIME,
    IN in_booking_date			DATETIME,
    IN in_duration_minutes		INT,
    IN in_status				VARCHAR(30)
)
BEGIN 
	UPDATE clinic_appointments SET
    patient_name   		=  in_patient_name,
    doctor_name	  	 	=  in_doctor_name,
    appointment_time	=  in_appointment_time,
    booking_date		=  in_booking_date,
    duration_minutes	=  in_duration_minutes,
    status				=  in_status  WHERE appointment_id = in_appointment_id;
END //
    -- 5 xoa lich hen kham theo  appointments_id --
    CREATE PROCEDURE delete_appointment(
    IN in_appointment_id		INT
    )
BEGIN 
	DELETE FROM clinic_appointments WHERE appointment_id = in_appointment_id;
END //
-- 6 tim kiem theo ten bac si -- 
	CREATE PROCEDURE search_appointments_by_doctor_name(
    IN in_doctor_name 			VARCHAR(100)
	)
    BEGIN 
		SELECT * FROM clinic_appointments
        WHERE LOWER(doctor_name) LIKE CONCAT('%', LOWER(in_doctor_name), '%')
		ORDER BY appointment_id;
        END //

DELIMITER ;
                                    
    