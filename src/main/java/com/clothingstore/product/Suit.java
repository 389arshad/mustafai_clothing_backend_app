package com.clothingstore.product;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "suits")
@AttributeOverride(name = "productNumber", column = @Column(name = "product_number", nullable = false, unique = true))
public class Suit extends ClothingProduct {
    @JsonIgnore @OneToMany(mappedBy = "suit") private List<MatchingSuit> matchingSuits;
    @JsonIgnore @OneToMany(mappedBy = "suit", cascade = CascadeType.ALL, orphanRemoval = true) private List<SuitPart> suitParts;
    public List<MatchingSuit> getMatchingSuits() { return matchingSuits; }
    public void setMatchingSuits(List<MatchingSuit> value) { matchingSuits = value; }
    public List<SuitPart> getSuitParts() { return suitParts; }
    public void setSuitParts(List<SuitPart> value) { suitParts = value; }

    @JsonProperty("availableColor")
    @Transient
    public List<String> getAvailableColor() {
        List<String> colors = new ArrayList<>();
        if (getColorHexacode() != null) {
            colors.add(getColorHexacode());
        }
        if (matchingSuits != null) {
            matchingSuits.stream()
                    .map(MatchingSuit::getColorHexaCode)
                    .filter(color -> color != null)
                    .forEach(colors::add);
        }
        return colors;
    }
}
