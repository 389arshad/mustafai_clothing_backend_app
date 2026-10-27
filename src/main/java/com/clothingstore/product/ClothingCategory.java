package com.clothingstore.product;

import java.util.Arrays;

public enum ClothingCategory {
    SAREES("sarees"), SUITS("suits"), SUIT_PIECES("suit-pieces"), PANTIES("panties"), BRAS("bras"), DUPATTAS("dupattas");

    private final String path;

    ClothingCategory(String path) { this.path = path; }
    public String getPath() { return path; }

    public static ClothingCategory fromPath(String path) {
        return Arrays.stream(values()).filter(category -> category.path.equalsIgnoreCase(path))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Unsupported clothing category: " + path));
    }
}
