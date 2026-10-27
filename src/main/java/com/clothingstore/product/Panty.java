package com.clothingstore.product;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "panties")
@AttributeOverride(name = "productNumber", column = @Column(name = "product_number", nullable = false, unique = true))
public class Panty extends ClothingProduct {
    @JsonIgnore @OneToMany(mappedBy = "panty") private List<MatchingPanty> matchingPanties;
    public List<MatchingPanty> getMatchingPanties() { return matchingPanties; }
    public void setMatchingPanties(List<MatchingPanty> value) { matchingPanties = value; }
}
