SELECT * FROM bookings;
SELECT * FROM tickets;

UPDATE tickets
SET booking_id = NULL
WHERE seat_number = 'A5'
RETURNING seat_number, booking_id;

delete from bookings;

SELECT pg_backend_pid();
