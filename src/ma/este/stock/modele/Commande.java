package ma.este.stock.modele;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Commande {
    private final String numero;
    private final String client;
    private final List<LigneCommande> lignes = new ArrayList<>();
    private boolean traitee = false;

    public Commande(String numero, String client) {
        if (numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("Numéro de commande obligatoire");
        }
        if (client == null || client.isBlank()) {
            throw new IllegalArgumentException("Nom client obligatoire");
        }
        this.numero = numero.trim();
        this.client = client.trim();
    }

    public String getNumero() {
        return numero;
    }

    public String getClient() {
        return client;
    }

    public boolean isTraitee() {
        return traitee;
    }

    public void marquerTraitee() {
        this.traitee = true;
    }

    public void ajouterLigne(LigneCommande ligne) {
        if (ligne == null) {
            throw new IllegalArgumentException("Ligne nulle interdite");
        }
        for (int i = 0; i < lignes.size(); i++) {
            LigneCommande existante = lignes.get(i);
            if (existante.getReferenceArticle().equals(ligne.getReferenceArticle())) {
                int nouvelleQte = existante.getQuantite() + ligne.getQuantite();
                lignes.set(i, new LigneCommande(
                        existante.getReferenceArticle(),
                        nouvelleQte,
                        existante.getPrixUnitaireSnapshot()
                ));
                return;
            }
        }
        lignes.add(ligne);
    }

    public List<LigneCommande> getLignes() {
        return Collections.unmodifiableList(lignes);
    }

    public double total() {
        double somme = 0.0;
        for (LigneCommande ligne : lignes) {
            somme += ligne.sousTotal();
        }
        return somme;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Commande commande = (Commande) o;
        return Objects.equals(numero, commande.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numero);
    }

    @Override
    public String toString() {
        return String.format("Commande %s (%s) - %.2f DH [%s]",
                numero, client, total(), traitee ? "TRAITEE" : "EN_ATTENTE");
    }
}