package ma.este.stock.app;

import ma.este.stock.modele.Article;
import ma.este.stock.modele.Commande;
import ma.este.stock.modele.LigneCommande;
import ma.este.stock.service.CatalogueStock;
import ma.este.stock.service.GestionCommandes;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        executerTestsLimites();

        CatalogueStock catalogue = new CatalogueStock();
        GestionCommandes commandes = new GestionCommandes();

        catalogue.ajouterArticle(new Article("A01", "Clavier mécanique", "Informatique", 450.0, 5));
        catalogue.ajouterArticle(new Article("A02", "Souris optique", "Informatique", 120.0, 12));
        catalogue.ajouterArticle(new Article("A03", "Cahier A4", "Papeterie", 25.0, 0));
        catalogue.ajouterArticle(new Article("A04", "Lampe bureau", "Maison", 210.0, 3));

        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            afficherMenu();
            if (!sc.hasNextInt()) {
                System.out.println("Entrée invalide.");
                sc.nextLine();
                choix = -1;
                continue;
            }
            choix = sc.nextInt();
            sc.nextLine(); 

            switch (choix) {
                case 1 -> {
                    System.out.println("--- Catalogue (prix croissant) ---");
                    catalogue.listerTriesParPrixCroissant().forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Référence : ");
                    String ref = sc.nextLine();
                    Article a = catalogue.rechercher(ref);
                    System.out.println(a != null ? a : "Article introuvable.");
                }
                case 3 -> {
                    System.out.print("Référence : ");
                    String ref = sc.nextLine();
                    System.out.print("Quantité à ajouter : ");
                    int qte = sc.nextInt();
                    sc.nextLine();
                    System.out.println(catalogue.reapprovisionner(ref, qte) ? "Stock mis à jour." : "Référence absente.");
                }
                case 4 -> {
                    System.out.print("N° commande : ");
                    String num = sc.nextLine();
                    System.out.print("Client : ");
                    String client = sc.nextLine();
                    Commande cmd = new Commande(num, client);
                    System.out.print("Réf article : ");
                    String ref = sc.nextLine();
                    Article art = catalogue.rechercher(ref);
                    if (art == null) {
                        System.out.println("Article inexistant, commande annulée.");
                        break;
                    }
                    System.out.print("Quantité : ");
                    int qte = sc.nextInt();
                    sc.nextLine();
                    cmd.ajouterLigne(new LigneCommande(ref, qte, art.getPrixUnitaire()));
                    commandes.soumettreCommande(cmd);
                    System.out.println("Commande ajoutée en file d'attente.");
                }
                case 5 -> {
                    boolean ok = commandes.traiterProchaineCommande(catalogue);
                    System.out.println(ok ? "Commande traitée avec succès." : "File vide ou stock insuffisant.");
                }
                case 6 -> System.out.println("Articles épuisés supprimés : " + catalogue.purgerArticlesEpuises());
                case 7 -> System.out.println("Catégories consultées : " + catalogue.getCategoriesConsultees());
                case 0 -> System.out.println("Fermeture.");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        sc.close();
    }

    private static void afficherMenu() {
        System.out.println("\n1. Lister articles (prix croissant)");
        System.out.println("2. Rechercher article");
        System.out.println("3. Réapprovisionner");
        System.out.println("4. Créer commande");
        System.out.println("5. Traiter prochaine commande (FIFO)");
        System.out.println("6. Purger articles épuisés (Iterator)");
        System.out.println("7. Afficher catégories consultées");
        System.out.println("0. Quitter");
        System.out.print("Choix : ");
    }

    private static void executerTestsLimites() {
        CatalogueStock cat = new CatalogueStock();
        GestionCommandes gest = new GestionCommandes();

        System.out.println("[TEST] Catalogue vide : " + cat.estVide());
        System.out.println("[TEST] Traitement file vide : " + gest.traiterProchaineCommande(cat));
        System.out.println("[TEST] Recherche absente : " + cat.rechercher("INEXISTANT"));

        Article a1 = new Article("X1", "Stylo", "Bureau", 5.0, 2);
        System.out.println("[TEST] Ajout X1 : " + cat.ajouterArticle(a1));
        System.out.println("[TEST] Doublon X1 refusé : " + !cat.ajouterArticle(new Article("X1", "Autre", "Bureau", 9.0, 1)));

        Commande cmdTropGrande = new Commande("C1", "Sara");
        cmdTropGrande.ajouterLigne(new LigneCommande("X1", 10, 5.0));
        gest.soumettreCommande(cmdTropGrande);
        System.out.println("[TEST] Commande stock insuffisant rejetée : " + !gest.traiterProchaineCommande(cat));
        System.out.println("[TEST] Stock X1 intact (2) : " + (cat.rechercher("X1").getStock() == 2));
    }
}