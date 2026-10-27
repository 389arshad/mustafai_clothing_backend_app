package com.clothingstore.product;

import jakarta.persistence.*;

@Entity @Table(name = "matchingPanties")
public class MatchingPanty extends MatchingClothingProduct {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_number", referencedColumnName = "product_number", insertable = false, updatable = false)
    private Panty panty;
    public Panty getPanty() { return panty; }
    public void setPanty(Panty panty) { this.panty = panty; }
}
