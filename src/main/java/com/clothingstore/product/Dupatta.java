package com.clothingstore.product;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Entity
@Table(name = "dupattas")
@AttributeOverride(name = "productNumber", column = @Column(name = "product_number", nullable = false, unique = true))
public class Dupatta extends ClothingProduct {
    @JsonIgnore @OneToMany(mappedBy = "dupatta") private List<MatchingDupatta> matchingDupattas;
    public List<MatchingDupatta> getMatchingDupattas() { return matchingDupattas; }
    public void setMatchingDupattas(List<MatchingDupatta> value) { matchingDupattas = value; }
}
