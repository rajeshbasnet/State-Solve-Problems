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
FROM events


------------------ DUPLICATE CHECK------------------------------------------------------------------------------------------------------------------------




