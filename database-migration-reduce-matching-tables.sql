USE clothing_store;

-- Keep id, product_number, image_link, size, and color only.
ALTER TABLE matchingSarees
    DROP COLUMN small_overlay_text,
    DROP COLUMN title,
    DROP COLUMN description,
    DROP COLUMN small_description,
    DROP COLUMN color_hexacode,
    DROP COLUMN fabric_type,
    DROP COLUMN price,
    DROP COLUMN discount,
    DROP COLUMN purpose,
    DROP COLUMN is_featured;

ALTER TABLE matchingSuits
    DROP COLUMN small_overlay_text,
    DROP COLUMN title,
    DROP COLUMN description,
    DROP COLUMN small_description,
    DROP COLUMN color_hexacode,
    DROP COLUMN fabric_type,
    DROP COLUMN price,
    DROP COLUMN discount,
    DROP COLUMN purpose,
    DROP COLUMN is_featured;

ALTER TABLE matchingPanties
    DROP COLUMN small_overlay_text,
    DROP COLUMN title,
    DROP COLUMN description,
    DROP COLUMN small_description,
    DROP COLUMN color_hexacode,
    DROP COLUMN fabric_type,
    DROP COLUMN price,
    DROP COLUMN discount,
    DROP COLUMN purpose,
    DROP COLUMN is_featured;

ALTER TABLE matchingBras
    DROP COLUMN small_overlay_text,
    DROP COLUMN title,
    DROP COLUMN description,
    DROP COLUMN small_description,
    DROP COLUMN color_hexacode,
    DROP COLUMN fabric_type,
    DROP COLUMN price,
    DROP COLUMN discount,
    DROP COLUMN purpose,
    DROP COLUMN is_featured;

ALTER TABLE matchingDupattas
    DROP COLUMN small_overlay_text,
    DROP COLUMN title,
    DROP COLUMN description,
    DROP COLUMN small_description,
    DROP COLUMN color_hexacode,
    DROP COLUMN fabric_type,
    DROP COLUMN price,
    DROP COLUMN discount,
    DROP COLUMN purpose,
    DROP COLUMN is_featured;
