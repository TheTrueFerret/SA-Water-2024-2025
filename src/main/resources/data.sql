CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
COMMIT;

-- Voeg 7 schepen toe
INSERT INTO Ship (ship_id, name,arrival_time)
VALUES (gen_random_uuid(), 'Ship 1', now()),
       (gen_random_uuid(), 'Ship 2', now()),
       (gen_random_uuid(), 'Ship 3', now()),
       (gen_random_uuid(), 'Ship 4', now()),
       (gen_random_uuid(), 'Ship 5', now()),
       (gen_random_uuid(), 'Ship 6', now()),
       (gen_random_uuid(), 'Ship 7', now());

-- Voeg 7 BunkerOperations toe
INSERT INTO bunker_operation (bunker_operation_id, ship_ship_id)
VALUES (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 1')),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 2')),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 3')),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 4')),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 5')),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 6')),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 7'));


-- Voeg 7 InspectionOperations toe
INSERT INTO inspection_operation (inspection_operation_id, ship_ship_id, inspection_date)
VALUES (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 1'), now()),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 2'), now()),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 3'), now()),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 4'), now()),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 5'), now()),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 6'), now()),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 7'), now());

DROP EXTENSION IF EXISTS "uuid-ossp";