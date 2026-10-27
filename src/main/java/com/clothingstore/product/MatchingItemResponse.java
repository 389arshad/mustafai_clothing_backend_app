package com.clothingstore.product;

public record MatchingItemResponse(Long id, int productNumber, String imageLink, String size, String color, String colorHexaCode) {
    public static MatchingItemResponse from(MatchingClothingProduct item) {
        return new MatchingItemResponse(item.getId(), item.getProductNumber(), item.getImageLink(), item.getSize(), item.getColor(), item.getColorHexaCode());
    }
}
