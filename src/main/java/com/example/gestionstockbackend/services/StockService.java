package com.example.gestionstockbackend.services;

import com.example.gestionstockbackend.entities.*;
import com.example.gestionstockbackend.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StockService {

    @Autowired
    private ProduitRepository produitRepository;

    @Autowired
    private BondeEntreeRepository bondeEntreeRepository;

    @Autowired
    private BondeSortieRepository bondeSortieRepository;

    // ---------- Produits ----------
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    public Produit saveProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    public void deleteProduit(String numProduit) {
        produitRepository.deleteById(numProduit);
    }

    public Produit updateProduit(String numProduit, Produit produitDetails) {
        Produit produit = produitRepository.findById(numProduit)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        produit.setDesign(produitDetails.getDesign());
        produit.setStock(produitDetails.getStock());
        return produitRepository.save(produit);
    }

    public List<Produit> rechercherProduit(String keyword) {
        return produitRepository.rechercherParCodeOuDesign(keyword);
    }

    // ---------- Bons d'entrée ----------
    @Transactional
    public BondeEntree saveBondeEntree(BondeEntree bondeEntree) {
        Produit produit = produitRepository.findById(bondeEntree.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        produit.setStock(produit.getStock() + bondeEntree.getQteEntree());
        produitRepository.save(produit);
        return bondeEntreeRepository.save(bondeEntree);
    }

    public void deleteBondeEntree(String numberEntree) {
        BondeEntree be = bondeEntreeRepository.findById(numberEntree)
                .orElseThrow(() -> new RuntimeException("Bon d'entrée non trouvé"));
        Produit produit = produitRepository.findById(be.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        produit.setStock(produit.getStock() - be.getQteEntree());
        produitRepository.save(produit);
        bondeEntreeRepository.deleteById(numberEntree);
    }

    public List<BondeEntree> getAllBonsEntree() {
        return bondeEntreeRepository.findAll();
    }

    // ---------- Bons de sortie ----------
    @Transactional
    public BondeSortie saveBondeSortie(BondeSortie bondeSortie) {
        Produit produit = produitRepository.findById(bondeSortie.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        if (produit.getStock() < bondeSortie.getQteSortie()) {
            throw new RuntimeException("Stock insuffisant");
        }
        produit.setStock(produit.getStock() - bondeSortie.getQteSortie());
        produitRepository.save(produit);
        return bondeSortieRepository.save(bondeSortie);
    }

    public void deleteBondeSortie(String numberSortie) {
        BondeSortie bs = bondeSortieRepository.findById(numberSortie)
                .orElseThrow(() -> new RuntimeException("Bon de sortie non trouvé"));
        Produit produit = produitRepository.findById(bs.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        produit.setStock(produit.getStock() + bs.getQteSortie());
        produitRepository.save(produit);
        bondeSortieRepository.deleteById(numberSortie);
    }

    public List<BondeSortie> getAllBonsSortie() {
        return bondeSortieRepository.findAll();
    }

    // ---------- États et mouvements ----------
    public List<Object[]> getEtatStockGlobal() {
        // Retourne la liste des produits (design, stock)
        List<Produit> produits = produitRepository.findAll();
        List<Object[]> result = new ArrayList<>();
        for (Produit p : produits) {
            result.add(new Object[]{p.getDesign(), p.getStock()});
        }
        return result;
    }

    public Object[] getEtatStockByProduit(String numProduit) {
        Produit produit = produitRepository.findById(numProduit)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        return new Object[]{produit.getDesign(), produit.getStock()};
    }

    public List<Object[]> getMouvementsStock(String numProduit) {
        // Chaque mouvement : [numeroBon, date, qteEntree, qteSortie]
        List<Object[]> mouvements = new ArrayList<>();
        for (BondeEntree be : bondeEntreeRepository.findByNumProduit(numProduit)) {
            mouvements.add(new Object[]{be.getNumberEntree(), be.getDateEntree(), be.getQteEntree(), null});
        }
        for (BondeSortie bs : bondeSortieRepository.findByNumProduit(numProduit)) {
            mouvements.add(new Object[]{bs.getNumberSortie(), bs.getDateSortie(), null, bs.getQteSortie()});
        }
        return mouvements;
    }
}