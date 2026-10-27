package com.clothingstore.product;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sarees")
@AttributeOverride(name = "productNumber", column = @Column(name = "product_number", nullable = false, unique = true))
public class Saree extends ClothingProduct {
    @JsonIgnore @OneToMany(mappedBy = "saree") private List<MatchingSaree> matchingSarees;
    public List<MatchingSaree> getMatchingSarees() { return matchingSarees; }
    public void setMatchingSarees(List<MatchingSaree> value) { matchingSarees = value; }

    @JsonProperty("availableColor")
    @Transient
    public List<String> getAvailableColor() {
        List<String> colors = new ArrayList<>();
        if (getColorHexacode() != null) {
            colors.add(getColorHexacode());
        }
        if (matchingSarees != null) {
            matchingSarees.stream()
                    .map(MatchingSaree::getColorHexaCode)
                    .filter(color -> color != null)
                    .forEach(colors::add);
        }
        return colors;
    }
}
