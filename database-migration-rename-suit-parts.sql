USE clothing_store;

UPDATE suit_parts
SET part_type = 'KURTI'
WHERE part_type = 'SALWAR';

UPDATE suit_parts
SET part_type = 'SALWAR'
WHERE part_type = 'PAYZAMA';
