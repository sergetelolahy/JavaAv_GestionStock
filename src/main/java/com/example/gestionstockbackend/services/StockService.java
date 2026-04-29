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

    // =====================================================
    // ================= PRODUITS ===========================
    // =====================================================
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

    // =====================================================
    // ================= BON ENTREE ========================
    // =====================================================
    @Transactional
    public BondeEntree saveBondeEntree(BondeEntree be) {

        Produit produit = produitRepository.findById(be.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        produit.setStock(produit.getStock() + be.getQteEntree());
        produitRepository.save(produit);

        return bondeEntreeRepository.save(be);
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

    // =====================================================
    // ================= BON SORTIE ========================
    // =====================================================
    @Transactional
    public BondeSortie saveBondeSortie(BondeSortie bs) {

        Produit produit = produitRepository.findById(bs.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        if (produit.getStock() < bs.getQteSortie()) {
            throw new RuntimeException("Stock insuffisant");
        }

        produit.setStock(produit.getStock() - bs.getQteSortie());
        produitRepository.save(produit);

        return bondeSortieRepository.save(bs);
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

    // =====================================================
    // ================= UPDATE (AJOUTÉ) ===================
    // =====================================================

    @Transactional
    public BondeEntree updateBondeEntree(BondeEntree be) {

        BondeEntree old = bondeEntreeRepository.findById(be.getNumberEntree())
                .orElseThrow(() -> new RuntimeException("Bon entrée introuvable"));

        Produit produit = produitRepository.findById(be.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        // remettre ancien stock
        Produit oldProduit = produitRepository.findById(old.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit ancien introuvable"));

        oldProduit.setStock(oldProduit.getStock() - old.getQteEntree());

        // appliquer nouveau
        produit.setStock(produit.getStock() + be.getQteEntree());

        produitRepository.save(oldProduit);
        produitRepository.save(produit);

        return bondeEntreeRepository.save(be);
    }

    @Transactional
    public BondeSortie updateBondeSortie(BondeSortie bs) {

        BondeSortie old = bondeSortieRepository.findById(bs.getNumberSortie())
                .orElseThrow(() -> new RuntimeException("Bon sortie introuvable"));

        Produit oldProduit = produitRepository.findById(old.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit ancien introuvable"));

        Produit newProduit = produitRepository.findById(bs.getNumProduit())
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        // restaurer ancien stock
        oldProduit.setStock(oldProduit.getStock() + old.getQteSortie());

        // vérifier nouveau stock
        if (newProduit.getStock() < bs.getQteSortie()) {
            throw new RuntimeException("Stock insuffisant");
        }

        newProduit.setStock(newProduit.getStock() - bs.getQteSortie());

        produitRepository.save(oldProduit);
        produitRepository.save(newProduit);

        return bondeSortieRepository.save(bs);
    }

    // =====================================================
    // ================= MOUVEMENTS =========================
    // =====================================================
    public List<Object[]> getEtatStockGlobal() {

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

        List<Object[]> mouvements = new ArrayList<>();

        for (BondeEntree be : bondeEntreeRepository.findByNumProduit(numProduit)) {
            mouvements.add(new Object[]{
                    be.getNumberEntree(),
                    be.getDateEntree(),
                    be.getQteEntree(),
                    null
            });
        }

        for (BondeSortie bs : bondeSortieRepository.findByNumProduit(numProduit)) {
            mouvements.add(new Object[]{
                    bs.getNumberSortie(),
                    bs.getDateSortie(),
                    null,
                    bs.getQteSortie()
            });
        }

        return mouvements;
    }
}