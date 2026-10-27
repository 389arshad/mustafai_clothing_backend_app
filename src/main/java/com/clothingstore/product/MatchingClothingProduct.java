package com.clothingstore.product;

import jakarta.persistence.*;

@MappedSuperclass
public abstract class MatchingClothingProduct {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(name = "product_number", nullable = false) private int productNumber;
    @Column(nullable = false, length = 1000) private String imageLink;
    @Column(nullable = false, length = 100) private String size;
    @Column(nullable = false, length = 60) private String color;
    @Column(name = "color_hexacode", nullable = false, length = 20) private String colorHexaCode;

    public Long getId() { return id; }
    public int getProductNumber() { return productNumber; }
    public void setProductNumber(int value) { productNumber = value; }
    public String getImageLink() { return imageLink; }
    public void setImageLink(String value) { imageLink = value; }
    public String getSize() { return size; }
    public void setSize(String value) { size = value; }
    public String getColor() { return color; }
    public void setColor(String value) { color = value; }
    public String getColorHexaCode() { return colorHexaCode; }
    public void setColorHexaCode(String value) { colorHexaCode = value; }
}
