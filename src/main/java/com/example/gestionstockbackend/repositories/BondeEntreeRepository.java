package com.example.gestionstockbackend.repositories;

import com.example.gestionstockbackend.entities.BondeEntree;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BondeEntreeRepository extends JpaRepository<BondeEntree, String> {
    List<BondeEntree> findByNumProduit(String numProduit);
}