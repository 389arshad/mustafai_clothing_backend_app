package com.clothingstore.product;

import jakarta.persistence.*;

@Entity @Table(name = "matchingDupattas")
public class MatchingDupatta extends MatchingClothingProduct {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_number", referencedColumnName = "product_number", insertable = false, updatable = false)
    private Dupatta dupatta;
    public Dupatta getDupatta() { return dupatta; }
    public void setDupatta(Dupatta dupatta) { this.dupatta = dupatta; }
}
