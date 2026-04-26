package com.example.gestionstockbackend.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name ="bonde_entree")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BondeEntree {
    @Id
    @Column(name = "number_entree", length = 50)
    private String numberEntree;

    @Column(name = "num_produit", length = 50, nullable = false)
    private String numProduit;

    @Column(name = "qte_entree", nullable = false)
    private Integer qteEntree;

    @Column(name = "date_entree", length = 20, nullable = false)
    private String dateEntree;
}
