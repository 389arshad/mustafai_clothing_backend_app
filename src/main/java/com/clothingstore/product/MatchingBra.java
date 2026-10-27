package com.clothingstore.product;

import jakarta.persistence.*;

@Entity @Table(name = "matchingBras")
public class MatchingBra extends MatchingClothingProduct {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_number", referencedColumnName = "product_number", insertable = false, updatable = false)
    private Bra bra;
    public Bra getBra() { return bra; }
    public void setBra(Bra bra) { this.bra = bra; }
}
