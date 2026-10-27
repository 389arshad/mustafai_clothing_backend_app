package com.clothingstore.product;

import jakarta.persistence.*;
import jakarta.persistence.OneToMany;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "bras")
@AttributeOverride(name = "productNumber", column = @Column(name = "product_number", nullable = false, unique = true))
public class Bra extends ClothingProduct {
    @JsonIgnore @OneToMany(mappedBy = "bra") private List<MatchingBra> matchingBras;
    public List<MatchingBra> getMatchingBras() { return matchingBras; }
    public void setMatchingBras(List<MatchingBra> value) { matchingBras = value; }
}
