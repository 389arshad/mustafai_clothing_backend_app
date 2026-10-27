package com.clothingstore.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductRequest(
        @NotBlank @Size(max = 100) String smallOverlayText,
        @NotBlank @Size(max = 200) String title,
        @NotBlank String description,
        @NotBlank @Size(max = 500) String smallDescription,
        @NotBlank @Size(max = 60) String color,
        @NotBlank @Pattern(regexp = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$", message = "must be a hexadecimal color, e.g. #112233") String colorHexacode,
        @NotBlank @Size(max = 100) String fabricType,
        @NotBlank @Size(max = 100) String size,
        @NotNull @DecimalMin("0.00") BigDecimal price,
        @NotNull @DecimalMin("0.00") @DecimalMax("100.00") BigDecimal discount,
        @NotBlank @Size(max = 255) String purpose,
        String isFeatured,
        @Min(0) int productNumber) { }
