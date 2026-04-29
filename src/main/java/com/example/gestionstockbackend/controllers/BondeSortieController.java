package com.example.gestionstockbackend.controllers;

import com.example.gestionstockbackend.entities.BondeSortie;
import com.example.gestionstockbackend.services.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bons-sortie")
@CrossOrigin(origins = "*")
public class BondeSortieController {

    @Autowired
    private StockService stockService;

    @GetMapping
    public List<BondeSortie> getAll() {
        return stockService.getAllBonsSortie();
    }

    // POST avec query params
    @PostMapping
    public ResponseEntity<?> create(
            @RequestParam String numberSortie,
            @RequestParam String numProduit,
            @RequestParam Integer qteSortie,
            @RequestParam String dateSortie) {
        try {
            BondeSortie bs = new BondeSortie(numberSortie, numProduit, qteSortie, dateSortie);
            return ResponseEntity.ok(stockService.saveBondeSortie(bs));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{numberSortie}")
    public ResponseEntity<?> delete(@PathVariable String numberSortie) {
        try {
            stockService.deleteBondeSortie(numberSortie);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{numberSortie}")
    public ResponseEntity<?> update(
            @PathVariable String numberSortie,
            @RequestParam String numProduit,
            @RequestParam Integer qteSortie,
            @RequestParam String dateSortie) {
        try {

            BondeSortie bs = new BondeSortie(numberSortie, numProduit, qteSortie, dateSortie);

            return ResponseEntity.ok(
                    stockService.updateBondeSortie(bs)
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}