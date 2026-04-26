package com.example.gestionstockbackend.repositories;

import com.example.gestionstockbackend.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, String> {

    @Query("SELECT p FROM Produit p WHERE p.numProduit LIKE %:keyword% OR p.design LIKE %:keyword%")
    List<Produit> rechercherParCodeOuDesign(@Param("keyword") String keyword);

    List<Produit> findByDesignContaining(String design);
}