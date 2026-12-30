package ma.este.stock.service;

import ma.este.stock.modele.Article;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CatalogueStock {
    private final Map<String, Article> articlesParRef = new HashMap<>();
    private final Set<String> categoriesConsultees = new LinkedHashSet<>();

    public boolean ajouterArticle(Article article) {
        if (article == null) {
            throw new IllegalArgumentException("Article nul interdit");
        }
        if (articlesParRef.containsKey(article.getReference())) {
            return false;
        }
        articlesParRef.put(article.getReference(), article);
        categoriesConsultees.add(article.getCategorie());
        return true;
    }

    public Article rechercher(String reference) {
        if (reference == null) {
            return null;
        }
        Article a = articlesParRef.get(reference.trim());
        if (a != null) {
            categoriesConsultees.add(a.getCategorie());
        }
        return a;
    }

    public boolean reapprovisionner(String reference, int quantite) {
        Article a = rechercher(reference);
        if (a == null) {
            return false;
        }
        a.ajouterStock(quantite);
        return true;
    }

    public int purgerArticlesEpuises() {
        int supprimes = 0;
        var it = articlesParRef.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Article> entry = it.next();
            if (entry.getValue().getStock() == 0) {
                it.remove();
                supprimes++;
            }
        }
        return supprimes;
    }

    public Set<String> getCategoriesConsultees() {
        return new LinkedHashSet<>(categoriesConsultees);
    }

    public List<Article> listerTriesParPrixCroissant() {
        List<Article> liste = new ArrayList<>(articlesParRef.values());
        liste.sort(Comparator.comparingDouble(Article::getPrixUnitaire)
                .thenComparing(Article::getReference));
        return liste;
    }

    public List<Article> listerTriesParStockDecroissant() {
        List<Article> liste = new ArrayList<>(articlesParRef.values());
        liste.sort(Comparator.comparingInt(Article::getStock).reversed()
                .thenComparing(Article::getReference));
        return liste;
    }

    public int taille() {
        return articlesParRef.size();
    }

    public boolean estVide() {
        return articlesParRef.isEmpty();
    }
}