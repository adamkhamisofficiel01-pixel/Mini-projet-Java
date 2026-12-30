package ma.este.stock.service;

import ma.este.stock.modele.Article;
import ma.este.stock.modele.Commande;
import ma.este.stock.modele.LigneCommande;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class GestionCommandes {
    private final Queue<Commande> fileAttente = new ArrayDeque<>();
    private final List<Commande> historiqueTraitees = new ArrayList<>();

    public void soumettreCommande(Commande commande) {
        if (commande == null) {
            throw new IllegalArgumentException("Commande nulle interdite");
        }
        fileAttente.offer(commande);
    }

    public Commande apercuProchaineCommande() {
        return fileAttente.peek();
    }

    public boolean traiterProchaineCommande(CatalogueStock catalogue) {
        Commande cmd = fileAttente.poll();
        if (cmd == null) {
            return false;
        }

        for (LigneCommande ligne : cmd.getLignes()) {
            Article art = catalogue.rechercher(ligne.getReferenceArticle());
            if (art == null || art.getStock() < ligne.getQuantite()) {
                return false; // Commande rejetée sans toucher au stock
            }
        }

   
        for (LigneCommande ligne : cmd.getLignes()) {
            Article art = catalogue.rechercher(ligne.getReferenceArticle());
            boolean ok = art.retirerStock(ligne.getQuantite());
            if (!ok) {
                throw new IllegalStateException("Incohérence de stock sur " + ligne.getReferenceArticle());
            }
        }

        cmd.marquerTraitee();
        historiqueTraitees.add(cmd);
        return true;
    }

    public int nombreEnAttente() {
        return fileAttente.size();
    }

    public List<Commande> getHistoriqueTraitees() {
        return new ArrayList<>(historiqueTraitees);
    }
}