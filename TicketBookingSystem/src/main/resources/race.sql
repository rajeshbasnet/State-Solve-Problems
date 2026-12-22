-- BOB
BEGIN;
WITH b_id AS (
    INSERT
        INTO bookings (booking_id, created_at, status, updated_at, event_id, user_id)
            VALUES (gen_random_uuid(),
                    (now() AT TIME ZONE 'Asia/Kathmandu'),
                    'PENDING',
                    (now() AT TIME ZONE 'Asia/Kathmandu'),
                    (SELECT events.id FROM events WHERE name = 'John and The Locals'),
                    (SELECT users.user_id FROM users WHERE username = 'alice'))
            RETURNING booking_id)

UPDATE tickets
SET booking_id = (SELECT booking_id FROM b_id)
WHERE ticket_id = (SELECT ticket_id FROM tickets WHERE seat_number = 'A5') AND
      booking_id IS NULL;

commit;

ROLLBACK;

SELECT users.username, tickets.booking_id, tickets.seat_number
FROM tickets
         JOIN public.bookings ON tickets.booking_id = bookings.booking_id
         JOIN public.users ON bookings.user_id = users.user_id;


SELECT pg_backend_pid();