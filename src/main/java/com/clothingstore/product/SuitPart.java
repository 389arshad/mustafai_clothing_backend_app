package com.clothingstore.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "suit_parts", uniqueConstraints = @UniqueConstraint(name = "uk_suit_parts_suit_type", columnNames = {"suit_id", "part_type"}))
public class SuitPart {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "suit_id", nullable = false)
    private Suit suit;

    @Enumerated(EnumType.STRING)
    @Column(name = "part_type", nullable = false, length = 20)
    private SuitPartType partType;

    @Column(name = "image_link", nullable = false, length = 1000)
    private String imageLink;

    public Long getId() { return id; }
    public Suit getSuit() { return suit; }
    public void setSuit(Suit suit) { this.suit = suit; }
    public SuitPartType getPartType() { return partType; }
    public void setPartType(SuitPartType partType) { this.partType = partType; }
    public String getImageLink() { return imageLink; }
    public void setImageLink(String imageLink) { this.imageLink = imageLink; }
}
