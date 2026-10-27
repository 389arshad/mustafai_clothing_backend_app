USE clothing_store;

CREATE TABLE matchingSarees LIKE sarees;
ALTER TABLE matchingSarees ADD COLUMN saree_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_matching_sarees_saree FOREIGN KEY (saree_id) REFERENCES sarees(id) ON DELETE CASCADE;

CREATE TABLE matchingSuits LIKE suits;
ALTER TABLE matchingSuits ADD COLUMN suit_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_matching_suits_suit FOREIGN KEY (suit_id) REFERENCES suits(id) ON DELETE CASCADE;

CREATE TABLE matchingPanties LIKE panties;
ALTER TABLE matchingPanties ADD COLUMN panty_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_matching_panties_panty FOREIGN KEY (panty_id) REFERENCES panties(id) ON DELETE CASCADE;

CREATE TABLE matchingBras LIKE bras;
ALTER TABLE matchingBras ADD COLUMN bra_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_matching_bras_bra FOREIGN KEY (bra_id) REFERENCES bras(id) ON DELETE CASCADE;

CREATE TABLE matchingDupattas LIKE dupattas;
ALTER TABLE matchingDupattas ADD COLUMN dupatta_id BIGINT NOT NULL,
    ADD CONSTRAINT fk_matching_dupattas_dupatta FOREIGN KEY (dupatta_id) REFERENCES dupattas(id) ON DELETE CASCADE;

CREATE TABLE suitPrats (
    id BIGINT NOT NULL AUTO_INCREMENT,
    suit_id BIGINT NOT NULL,
    kurti VARCHAR(1000) NOT NULL,
    payjama VARCHAR(1000) NOT NULL,
    dupatta VARCHAR(1000) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_suit_prats_suit (suit_id),
    CONSTRAINT fk_suit_prats_suit FOREIGN KEY (suit_id) REFERENCES suits(id) ON DELETE CASCADE
) ENGINE=InnoDB;
