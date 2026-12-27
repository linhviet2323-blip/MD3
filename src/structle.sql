CREATE DATABASE db_hotel_managents;

USE db_hotel_managents;

CREATE TABLE room_bookings(
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100) NOT NULL ,
    room_type VARCHAR(100) NOT NULL CHECK ( room_type IN ('Standard','Deluxe','Suite')),
    check_in_date DATETIME NOT NULL ,
    check_out_date DATETIME NOT NULL ,
    total_price DOUBLE NOT NULL ,
    status VARCHAR(30) NOT NULL CHECK ( status IN ('Pending','CheckedIn','CheckedOut','Cancelled'))
);
-- Thu tuc lay danh sach
DELIMITER //
CREATE PROCEDURE proc_get_all_booking()
BEGIN
    SELECT * FROM room_bookings;
end //

CREATE PROCEDURE proc_add_booking(
    p_customer_name VARCHAR(100),
    p_room_type VARCHAR(100),
    p_check_in DATETIME,
    p_check_out DATETIME,
    p_total_price DOUBLE
)
BEGIN
    INSERT INTO room_bookings(customer_name, room_type, check_in_date, check_out_date, total_price, status)
    VALUES (p_customer_name,p_room_type,p_check_in,p_check_out,p_total_price,'Pending');
end //

CREATE PROCEDURE proc_get_booking_by_room_type(
    p_room_type VARCHAR(100)
)
BEGIN
    SELECT * FROM room_bookings WHERE room_type LIKE p_room_type;
end //


CREATE PROCEDURE proc_update_booking(
    p_booking_id INT,
    p_customer_name VARCHAR(100),
    p_room_type VARCHAR(100),
    p_check_in DATETIME,
    p_check_out DATETIME,
    p_total_price DOUBLE
)
BEGIN
    UPDATE room_bookings
    SET customer_name = p_customer_name,
        room_type = p_room_type,
        check_in_date = p_check_in,
        check_out_date = p_check_out,
        total_price = p_total_price
    WHERE booking_id = p_booking_id;
end //

CREATE PROCEDURE proc_delete_booking(
    p_booking_id INT
)
BEGIN
    DELETE FROM room_bookings WHERE booking_id = p_booking_id;
end //


CREATE PROCEDURE  proc_search_by_customer_name(
    p_search VARCHAR(100)
)

BEGIN
    SELECT *FROM room_bookings WHERE customer_name LIKE concat('%',p_search,'%');
end //