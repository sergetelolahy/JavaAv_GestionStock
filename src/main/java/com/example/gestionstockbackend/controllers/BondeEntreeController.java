package com.example.gestionstockbackend.controllers;

import com.example.gestionstockbackend.entities.BondeEntree;
import com.example.gestionstockbackend.services.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bons-entree")
@CrossOrigin(origins = "*")
public class BondeEntreeController {

    @Autowired
    private StockService stockService;

    @GetMapping
    public List<BondeEntree> getAll() {
        return stockService.getAllBonsEntree();
    }

    // POST avec query params
    @PostMapping
    public ResponseEntity<?> create(
            @RequestParam String numberEntree,
            @RequestParam String numProduit,
            @RequestParam Integer qteEntree,
            @RequestParam String dateEntree) {
        try {
            BondeEntree be = new BondeEntree(numberEntree, numProduit, qteEntree, dateEntree);
            return ResponseEntity.ok(stockService.saveBondeEntree(be));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{numberEntree}")
    public ResponseEntity<?> delete(@PathVariable String numberEntree) {
        try {
            stockService.deleteBondeEntree(numberEntree);
            return ResponseEntity.ok().body(Map.of("message", "Bon d'entrée supprimé avec succès", "numberEntree", numberEntree));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{numberEntree}")
    public ResponseEntity<?> update(
            @PathVariable String numberEntree,
            @RequestParam String numProduit,
            @RequestParam Integer qteEntree,
            @RequestParam String dateEntree) {

        try {
            BondeEntree be = new BondeEntree(numberEntree, numProduit, qteEntree, dateEntree);
            return ResponseEntity.ok(stockService.saveBondeEntree(be));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}