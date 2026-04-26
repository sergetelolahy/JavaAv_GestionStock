package com.example.gestionstockbackend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="produit")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Produit {
    @Id
    @Column(name = "num_produit" , length = 50)
    private String numProduit;

    @Column(name = "design", length = 100, nullable = false)
    private String design;

    @Column(name = "stock", nullable = false)
    private Integer stock = 0;

}
