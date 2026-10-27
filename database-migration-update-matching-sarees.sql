USE clothing_store;

-- The parent key must be unique before it can be referenced by a foreign key.
ALTER TABLE sarees
    ADD UNIQUE KEY uk_sarees_product_number (product_number);

-- matchingSarees already contains image_link, size, and color from the original
-- LIKE sarees migration. Add the product-number relationship key.
ALTER TABLE matchingSarees
    ADD COLUMN product_number INT NULL;

-- Copy the parent product number for existing matching rows created earlier.
UPDATE matchingSarees m
JOIN sarees s ON m.saree_id = s.id
SET m.product_number = s.product_number;

ALTER TABLE matchingSarees
    MODIFY COLUMN product_number INT NOT NULL,
    ADD CONSTRAINT fk_matching_sarees_product_number
        FOREIGN KEY (product_number) REFERENCES sarees(product_number)
        ON DELETE CASCADE;
