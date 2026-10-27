package com.clothingstore.product;

import java.util.Arrays;

public enum SuitPartType {
    SALWAR("salwar"), PAYZAMA("payzama"), DUPATTA("dupatta");

    private final String path;

    SuitPartType(String path) { this.path = path; }
    public String getPath() { return path; }

    public static SuitPartType fromPath(String value) {
        return Arrays.stream(values())
                .filter(type -> type.path.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported suit part type: " + value));
    }
}
