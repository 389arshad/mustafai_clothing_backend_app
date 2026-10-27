package com.clothingstore.product;

import jakarta.persistence.*;

@Entity @Table(name = "matchingSarees")
public class MatchingSaree extends MatchingClothingProduct {
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_number", referencedColumnName = "product_number", insertable = false, updatable = false)
    private Saree saree;
    public Saree getSaree() { return saree; }
    public void setSaree(Saree saree) { this.saree = saree; }
}
