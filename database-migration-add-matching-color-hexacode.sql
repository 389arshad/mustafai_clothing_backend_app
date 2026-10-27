USE clothing_store;

DROP PROCEDURE IF EXISTS add_matching_color_hexacode;
DELIMITER $$
CREATE PROCEDURE add_matching_color_hexacode()
BEGIN
    IF NOT EXISTS (SELECT 1 FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'matchingSarees' AND column_name = 'color_hexacode') THEN
        ALTER TABLE matchingSarees ADD COLUMN color_hexacode VARCHAR(20) NOT NULL DEFAULT '#000000';
    END IF;
    IF NOT EXISTS (SELECT 1 FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'matchingSuits' AND column_name = 'color_hexacode') THEN
        ALTER TABLE matchingSuits ADD COLUMN color_hexacode VARCHAR(20) NOT NULL DEFAULT '#000000';
    END IF;
    IF NOT EXISTS (SELECT 1 FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'matchingPanties' AND column_name = 'color_hexacode') THEN
        ALTER TABLE matchingPanties ADD COLUMN color_hexacode VARCHAR(20) NOT NULL DEFAULT '#000000';
    END IF;
    IF NOT EXISTS (SELECT 1 FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'matchingBras' AND column_name = 'color_hexacode') THEN
        ALTER TABLE matchingBras ADD COLUMN color_hexacode VARCHAR(20) NOT NULL DEFAULT '#000000';
    END IF;
    IF NOT EXISTS (SELECT 1 FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = 'matchingDupattas' AND column_name = 'color_hexacode') THEN
        ALTER TABLE matchingDupattas ADD COLUMN color_hexacode VARCHAR(20) NOT NULL DEFAULT '#000000';
    END IF;
END$$
DELIMITER ;
CALL add_matching_color_hexacode();
DROP PROCEDURE add_matching_color_hexacode;
