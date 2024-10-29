CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
COMMIT;

-- Voeg 7 schepen toe
INSERT INTO ship (ship_id, name,arrival_time,is_order_completed)
VALUES (gen_random_uuid(), 'Ship 1', now(),false),
       (gen_random_uuid(), 'Ship 2', now(),false),
       (gen_random_uuid(), 'Ship 3', now(),false),
       (gen_random_uuid(), 'Ship 4', now(),false),
       (gen_random_uuid(), 'Ship 5', now(),false),
       (gen_random_uuid(), 'Ship 6', now(),false),
       (gen_random_uuid(), 'Ship 7', now(),false);

-- Voeg 7 BunkerOperations toe
INSERT INTO bunker_operation (bunker_operation_id, ship_ship_id,is_completed)
VALUES (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 1'),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 2'),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 3'),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 4'),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 5'),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 6'),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 7'),false);


-- Voeg 7 InspectionOperations toe
INSERT INTO inspection_operation (inspection_operation_id, ship_ship_id, inspection_date,is_completed)
VALUES (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 1'), now(),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 2'), now(),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 3'), now(),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 4'), now(),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 5'), now(),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 6'), now(),false),
       (gen_random_uuid(), (SELECT ship_id FROM Ship WHERE name = 'Ship 7'), now(),false);

DROP EXTENSION IF EXISTS "uuid-ossp";