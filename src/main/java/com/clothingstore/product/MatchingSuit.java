package com.clothingstore.product;

import jakarta.persistence.*;

@Entity @Table(name = "matchingSuits")
public class MatchingSuit extends MatchingClothingProduct {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_number", referencedColumnName = "product_number", insertable = false, updatable = false)
    private Suit suit;
    public Suit getSuit() { return suit; }
    public void setSuit(Suit suit) { this.suit = suit; }
}
