USE clothing_store;

-- Parent product_number values must be unique; matching tables may repeat them.
ALTER TABLE suits ADD UNIQUE KEY uk_suits_product_number (product_number);
ALTER TABLE panties ADD UNIQUE KEY uk_panties_product_number (product_number);
ALTER TABLE bras ADD UNIQUE KEY uk_bras_product_number (product_number);
ALTER TABLE dupattas ADD UNIQUE KEY uk_dupattas_product_number (product_number);

ALTER TABLE matchingSuits ADD COLUMN product_number INT NULL;
UPDATE matchingSuits m JOIN suits s ON m.suit_id = s.id SET m.product_number = s.product_number;
ALTER TABLE matchingSuits MODIFY COLUMN product_number INT NOT NULL,
    ADD CONSTRAINT fk_matching_suits_product_number FOREIGN KEY (product_number)
    REFERENCES suits(product_number) ON DELETE CASCADE,
    DROP FOREIGN KEY fk_matching_suits_suit,
    DROP COLUMN suit_id;

ALTER TABLE matchingPanties ADD COLUMN product_number INT NULL;
UPDATE matchingPanties m JOIN panties p ON m.panty_id = p.id SET m.product_number = p.product_number;
ALTER TABLE matchingPanties MODIFY COLUMN product_number INT NOT NULL,
    ADD CONSTRAINT fk_matching_panties_product_number FOREIGN KEY (product_number)
    REFERENCES panties(product_number) ON DELETE CASCADE,
    DROP FOREIGN KEY fk_matching_panties_panty,
    DROP COLUMN panty_id;

ALTER TABLE matchingBras ADD COLUMN product_number INT NULL;
UPDATE matchingBras m JOIN bras b ON m.bra_id = b.id SET m.product_number = b.product_number;
ALTER TABLE matchingBras MODIFY COLUMN product_number INT NOT NULL,
    ADD CONSTRAINT fk_matching_bras_product_number FOREIGN KEY (product_number)
    REFERENCES bras(product_number) ON DELETE CASCADE,
    DROP FOREIGN KEY fk_matching_bras_bra,
    DROP COLUMN bra_id;

ALTER TABLE matchingDupattas ADD COLUMN product_number INT NULL;
UPDATE matchingDupattas m JOIN dupattas d ON m.dupatta_id = d.id SET m.product_number = d.product_number;
ALTER TABLE matchingDupattas MODIFY COLUMN product_number INT NOT NULL,
    ADD CONSTRAINT fk_matching_dupattas_product_number FOREIGN KEY (product_number)
    REFERENCES dupattas(product_number) ON DELETE CASCADE,
    DROP FOREIGN KEY fk_matching_dupattas_dupatta,
    DROP COLUMN dupatta_id;

-- matchingSarees.product_number and its foreign key are created by
-- database-migration-update-matching-sarees.sql.
