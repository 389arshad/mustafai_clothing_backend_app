package com.clothingstore.product;

import jakarta.persistence.*;

@Entity @Table(name = "suitPrats")
public class SuitPrats {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "suit_id", nullable = false, unique = true)
    private Suit suit;
    @Column(nullable = false, length = 1000) private String kurti;
    @Column(nullable = false, length = 1000) private String payjama;
    @Column(nullable = false, length = 1000) private String dupatta;
    public Long getId() { return id; }
    public Suit getSuit() { return suit; }
    public void setSuit(Suit suit) { this.suit = suit; }
    public String getKurti() { return kurti; }
    public void setKurti(String value) { kurti = value; }
    public String getPayjama() { return payjama; }
    public void setPayjama(String value) { payjama = value; }
    public String getDupatta() { return dupatta; }
    public void setDupatta(String value) { dupatta = value; }
}
