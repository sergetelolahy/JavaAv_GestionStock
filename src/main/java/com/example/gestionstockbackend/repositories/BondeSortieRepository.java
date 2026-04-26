package com.example.gestionstockbackend.repositories;

import com.example.gestionstockbackend.entities.BondeSortie;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BondeSortieRepository extends JpaRepository<BondeSortie, String> {
    List<BondeSortie> findByNumProduit(String numProduit);
}