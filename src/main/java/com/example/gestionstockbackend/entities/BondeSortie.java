package com.example.gestionstockbackend.entities;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bonde_sortie")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BondeSortie {

    @Id
    @Column(name = "number_sortie", length = 50)
    private String numberSortie;

    @Column(name = "num_produit", length = 50, nullable = false)
    private String numProduit;

    @Column(name = "qte_sortie", nullable = false)
    private Integer qteSortie;

    @Column(name = "date_sortie", length = 20, nullable = false)
    private String dateSortie;
}
