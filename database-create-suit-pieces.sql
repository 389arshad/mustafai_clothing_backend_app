USE clothing_store;

CREATE TABLE suit_pieces (
    id BIGINT NOT NULL AUTO_INCREMENT,
    small_overlay_text VARCHAR(100) NOT NULL,
    title VARCHAR(200) NOT NULL,
    description TEXT NOT NULL,
    small_description VARCHAR(500) NOT NULL,
    color VARCHAR(60) NOT NULL,
    color_hexacode VARCHAR(7) NOT NULL,
    fabric_type VARCHAR(100) NOT NULL,
    size VARCHAR(100) NOT NULL,
    image_link VARCHAR(1000) NOT NULL DEFAULT '',
    price DECIMAL(12,2) NOT NULL,
    discount DECIMAL(5,2) NOT NULL DEFAULT 0,
    purpose VARCHAR(255) NOT NULL,
    is_featured BOOLEAN NOT NULL DEFAULT FALSE,
    product_number INT NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_suit_pieces_product_number (product_number)
) ENGINE=InnoDB;
