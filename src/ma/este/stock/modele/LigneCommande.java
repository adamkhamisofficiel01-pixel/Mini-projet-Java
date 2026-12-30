package ma.este.stock.modele;

import java.util.Objects;

public class LigneCommande {
    private final String referenceArticle;
    private final int quantite;
    private final double prixUnitaireSnapshot;

    public LigneCommande(String referenceArticle, int quantite, double prixUnitaireSnapshot) {
        if (referenceArticle == null || referenceArticle.isBlank()) {
            throw new IllegalArgumentException("Référence article obligatoire");
        }
        if (quantite <= 0) {
            throw new IllegalArgumentException("Quantité doit être > 0");
        }
        if (prixUnitaireSnapshot < 0) {
            throw new IllegalArgumentException("Prix unitaire invalide");
        }
        this.referenceArticle = referenceArticle.trim();
        this.quantite = quantite;
        this.prixUnitaireSnapshot = prixUnitaireSnapshot;
    }

    public String getReferenceArticle() {
        return referenceArticle;
    }

    public int getQuantite() {
        return quantite;
    }

    public double getPrixUnitaireSnapshot() {
        return prixUnitaireSnapshot;
    }

    public double sousTotal() {
        return quantite * prixUnitaireSnapshot;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        LigneCommande that = (LigneCommande) o;
        return quantite == that.quantite
                && Double.compare(that.prixUnitaireSnapshot, prixUnitaireSnapshot) == 0
                && Objects.equals(referenceArticle, that.referenceArticle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(referenceArticle, quantite, prixUnitaireSnapshot);
    }

    @Override
    public String toString() {
        return String.format("%s x%d @ %.2f = %.2f DH",
                referenceArticle, quantite, prixUnitaireSnapshot, sousTotal());
    }
}