package com.clothingstore.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record MatchingItemRequest(@NotBlank String size, @NotBlank String color,
                                  @NotBlank @Pattern(regexp = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$", message = "must be a hexadecimal color, e.g. #112233") String colorHexaCode) { }
