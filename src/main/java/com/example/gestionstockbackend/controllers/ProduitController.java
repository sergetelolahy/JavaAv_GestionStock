package com.example.gestionstockbackend.controllers;

import com.example.gestionstockbackend.entities.Produit;
import com.example.gestionstockbackend.services.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
@CrossOrigin(origins = "*")
public class ProduitController {

    @Autowired
    private StockService stockService;

    // GET tous les produits
    @GetMapping
    public List<Produit> getAll() {
        return stockService.getAllProduits();
    }

    // POST avec query params (pas de JSON)
    @PostMapping
    public Produit create(
            @RequestParam String numProduit,
            @RequestParam String design,
            @RequestParam Integer stock) {
        Produit produit = new Produit(numProduit, design, stock);
        return stockService.saveProduit(produit);
    }

    // PUT avec query params (modification)
    @PutMapping("/{numProduit}")
    public ResponseEntity<Produit> update(
            @PathVariable String numProduit,
            @RequestParam String design,
            @RequestParam Integer stock) {
        Produit produitDetails = new Produit(numProduit, design, stock);
        return ResponseEntity.ok(stockService.updateProduit(numProduit, produitDetails));
    }

    // DELETE
    @DeleteMapping("/{numProduit}")
    public ResponseEntity<Void> delete(@PathVariable String numProduit) {
        stockService.deleteProduit(numProduit);
        return ResponseEntity.noContent().build();
    }

    // Recherche (GET avec query param)
    @GetMapping("/recherche")
    public List<Produit> rechercher(@RequestParam String keyword) {
        return stockService.rechercherProduit(keyword);
    }

    // État stock global
    @GetMapping("/etat-stock")
    public List<Object[]> etatStockGlobal() {
        return stockService.getEtatStockGlobal();
    }

    // État stock d'un produit
    @GetMapping("/{numProduit}/etat-stock")
    public Object[] etatStockByProduit(@PathVariable String numProduit) {
        return stockService.getEtatStockByProduit(numProduit);
    }

    // Mouvements
    @GetMapping("/{numProduit}/mouvements")
    public List<Object[]> mouvements(@PathVariable String numProduit) {
        return stockService.getMouvementsStock(numProduit);
    }
}