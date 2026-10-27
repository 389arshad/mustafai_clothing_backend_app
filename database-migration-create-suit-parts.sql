USE clothing_store;

CREATE TABLE IF NOT EXISTS suit_parts (
    id BIGINT NOT NULL AUTO_INCREMENT,
    suit_id BIGINT NOT NULL,
    part_type VARCHAR(20) NOT NULL,
    image_link VARCHAR(1000) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_suit_parts_suit_type (suit_id, part_type),
    CONSTRAINT fk_suit_parts_suit FOREIGN KEY (suit_id) REFERENCES suits(id) ON DELETE CASCADE
) ENGINE=InnoDB;
