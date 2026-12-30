package ma.este.stock.modele;

import java.util.Objects;

public class Article implements Comparable<Article> {
    private final String reference;
    private String libelle;
    private String categorie;
    private double prixUnitaire;
    private int stock;

    public Article(String reference, String libelle, String categorie, double prixUnitaire, int stock) {
        if (reference == null || reference.isBlank()) {
            throw new IllegalArgumentException("Référence obligatoire");
        }
        if (libelle == null || libelle.isBlank()) {
            throw new IllegalArgumentException("Libellé obligatoire");
        }
        if (categorie == null || categorie.isBlank()) {
            throw new IllegalArgumentException("Catégorie obligatoire");
        }
        if (prixUnitaire < 0 || Double.isNaN(prixUnitaire) || Double.isInfinite(prixUnitaire)) {
            throw new IllegalArgumentException("Prix unitaire invalide");
        }
        if (stock < 0) {
            throw new IllegalArgumentException("Stock initial négatif interdit");
        }
        this.reference = reference.trim();
        this.libelle = libelle.trim();
        this.categorie = categorie.trim();
        this.prixUnitaire = prixUnitaire;
        this.stock = stock;
    }

    public String getReference() {
        return reference;
    }

    public String getLibelle() {
        return libelle;
    }

    public String getCategorie() {
        return categorie;
    }

    public double getPrixUnitaire() {
        return prixUnitaire;
    }

    public int getStock() {
        return stock;
    }

    public void ajouterStock(int quantite) {
        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantité à ajouter doit être > 0");
        }
        this.stock += quantite;
    }

    public boolean retirerStock(int quantite) {
        if (quantite <= 0 || quantite > this.stock) {
            return false;
        }
        this.stock -= quantite;
        return true;
    }

    @Override
    public int compareTo(Article autre) {
        return this.reference.compareTo(autre.reference);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(reference, article.reference);
    }

    @Override
    public int hashCode() {
        return Objects.hash(reference);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %.2f DH | stock: %d",
                reference, libelle, categorie, prixUnitaire, stock);
    }
}