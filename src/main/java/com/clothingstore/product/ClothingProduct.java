package com.clothingstore.product;

import jakarta.persistence.*;
import java.math.BigDecimal;

@MappedSuperclass
public abstract class ClothingProduct {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 100) private String smallOverlayText;
    @Column(nullable = false, length = 200) private String title;
    @Column(nullable = false, columnDefinition = "TEXT") private String description;
    @Column(nullable = false, length = 500) private String smallDescription;
    @Column(nullable = false, length = 60) private String color;
    @Column(nullable = false, length = 20) private String colorHexacode;
    @Column(nullable = false, length = 100) private String fabricType;
    @Column(nullable = false, length = 100) private String size;
    @Column(nullable = false, length = 1000) private String imageLink;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal price;
    @Column(nullable = false, precision = 5, scale = 2) private BigDecimal discount;
    @Column(nullable = false, length = 255) private String purpose;
    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE") private boolean isFeatured = false;
    @Column(name = "product_number", nullable = false, unique = true) private int productNumber;

    public Long getId() { return id; }
    public String getSmallOverlayText() { return smallOverlayText; }
    public void setSmallOverlayText(String smallOverlayText) { this.smallOverlayText = smallOverlayText; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getSmallDescription() { return smallDescription; }
    public void setSmallDescription(String smallDescription) { this.smallDescription = smallDescription; }
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public String getColorHexacode() { return colorHexacode; }
    public void setColorHexacode(String colorHexacode) { this.colorHexacode = colorHexacode; }
    public String getFabricType() { return fabricType; }
    public void setFabricType(String fabricType) { this.fabricType = fabricType; }
    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }
    public String getImageLink() { return imageLink; }
    public void setImageLink(String imageLink) { this.imageLink = imageLink; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public BigDecimal getDiscount() { return discount; }
    public void setDiscount(BigDecimal discount) { this.discount = discount; }
    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }
    public boolean isFeatured() { return isFeatured; }
    public void setFeatured(boolean featured) { isFeatured = featured; }
    public int getProductNumber() { return productNumber; }
    public void setProductNumber(int productNumber) { this.productNumber = productNumber; }
}
