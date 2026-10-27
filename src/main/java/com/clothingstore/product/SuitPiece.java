package com.clothingstore.product;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "suit_pieces")
@AttributeOverride(name = "productNumber", column = @Column(name = "product_number", nullable = false, unique = true))
public class SuitPiece extends ClothingProduct { }
