-- Users
INSERT INTO users (user_id, username, email, address, phone_number, created_at, updated_at)
VALUES (gen_random_uuid(), 'alice', 'alice@example.com', 'Kathmandu', '9800000001',
        (now() AT TIME ZONE 'Asia/Kathmandu'), (now() AT TIME ZONE 'Asia/Kathmandu')),
       (gen_random_uuid(), 'bob', 'bob@example.com', 'Lalitpur', '9800000002', (now() AT TIME ZONE 'Asia/Kathmandu'),
        (now() AT TIME ZONE 'Asia/Kathmandu'));

SELECT *
FROM users;
------------------------------------------------------------------------------------------------------------------------------------------------------------------------


------------------------------------------------------------------------------------------------------------------------------------------------------------------------
-- Events
WITH ev AS (
    INSERT INTO events (id, address, created_at, date_time, name, updated_at)
        VALUES (gen_random_uuid(), 'Kathmandu', (now() AT TIME ZONE 'Asia/Kathmandu'),
                (now() AT TIME ZONE 'Asia/Kathmandu')::date + interval '1 day' + TIME '12:00 PM', 'John and The Locals',
                now())
        RETURNING id)

--Tickets
INSERT
INTO tickets(ticket_id, created_at, seat_number, updated_at, booking_id, event_id)
VALUES (gen_random_uuid(), (now() AT TIME ZONE 'Asia/Kathmandu'), 'A5', (now() AT TIME ZONE 'Asia/Kathmandu'), null,
        (SELECT id FROM ev));
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------

SELECT *
FROM tickets;
SELECT *
FROM events;

SELECT events.id
FROM events
WHERE name == 'John and The Locals';


------------------ DUPLICATE CHECK------------------------------------------------------------------------------------------------------------------------
----ALICE
BEGIN;
WITH b_id AS (
    INSERT
        INTO bookings (booking_id, created_at, status, updated_at, event_id, user_id)
            VALUES (gen_random_uuid(),
                    (now() AT TIME ZONE 'Asia/Kathmandu'),
                    'PENDING',
                    (now() AT TIME ZONE 'Asia/Kathmandu'),
                    (SELECT events.id FROM events WHERE name = 'John and The Locals'),
                    (SELECT users.user_id FROM users WHERE username = 'bob'))
            RETURNING booking_id)

UPDATE tickets
SET booking_id = (SELECT booking_id FROM b_id)
WHERE ticket_id = (SELECT ticket_id FROM tickets WHERE seat_number = 'A5')
  AND booking_id IS NULL;

COMMIT;

ROLLBACK;

SELECT users.username, tickets.booking_id, tickets.seat_number
FROM tickets
         JOIN public.bookings ON tickets.booking_id = bookings.booking_id
         JOIN public.users ON bookings.user_id = users.user_id


SELECT username, bookings.booking_id, seat_number
FROM users
         CROSS JOIN bookings
         CROSS JOIN tickets
WHERE users.username = 'bob';


--------------------------
SELECT pid AS waiting_pid,
       pg_blocking_pids(pid) AS blocking_pids
FROM pg_stat_activity
WHERE datname = current_database()
  AND state = 'active'
  AND pid <> pg_backend_pid()
  AND query ILIKE '%UPDATE%tickets%A5%';