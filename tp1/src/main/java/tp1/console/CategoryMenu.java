package tp1.console;

import java.util.List;

import org.springframework.stereotype.Component;

import tp1.entities.Category;
import tp1.service.CategoryService;

@Component
public class CategoryMenu {

    private final CategoryService categoryService;

    public CategoryMenu(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    public void afficher() {
        boolean continuer = true;
        while (continuer) {
            ConsoleUtils.titre("CATÉGORIES");
            System.out.println("1. Lister toutes les catégories");
            System.out.println("2. Ajouter une catégorie");
            System.out.println("3. Modifier une catégorie");
            System.out.println("4. Supprimer une catégorie");
            System.out.println("5. Voir une catégorie par id");
            System.out.println("6. Supprimer les doublons");
            System.out.println("0. Retour");

            int choix = ConsoleUtils.lireInt("\nVotre choix : ");
            switch (choix) {
                case 1 -> lister();
                case 2 -> ajouter();
                case 3 -> modifier();
                case 4 -> supprimer();
                case 5 -> voirParId();
                case 6 -> supprimerDoublons();
                case 0 -> continuer = false;
                default -> System.out.println(" Choix invalide.");
            }
        }
    }

    private void lister() {
        ConsoleUtils.titre("LISTE DES CATÉGORIES");
        List<Category> cats = categoryService.findAll();
        if (cats.isEmpty()) {
            System.out.println("  (aucune catégorie en base)");
        } else {
            cats.forEach(System.out::println);
        }
        ConsoleUtils.pause();
    }

    private void ajouter() {
        ConsoleUtils.titre("AJOUTER UNE CATÉGORIE");
        String nom = ConsoleUtils.lireString("Nom : ");
        Category c = categoryService.ajouter(nom);
        System.out.println(" Catégorie créée (id=" + c.getId() + ")");
        ConsoleUtils.pause();
    }

    private void modifier() {
        ConsoleUtils.titre("MODIFIER UNE CATÉGORIE");
        long id = ConsoleUtils.lireLong("Id : ");

        Category existing = categoryService.findById(id).orElse(null);
        if (existing == null) {
            System.out.println(" Catégorie introuvable.");
            ConsoleUtils.pause();
            return;
        }

        String nom = ConsoleUtils.lireStringAvecDefaut("Nouveau nom", existing.getName());
        Category updated = categoryService.mettreAJour(id, nom);
        System.out.println(" Catégorie mise à jour : " + updated);
        ConsoleUtils.pause();
    }

    private void supprimer() {
        ConsoleUtils.titre("SUPPRIMER UNE CATÉGORIE");
        long id = ConsoleUtils.lireLong("Id : ");

        try {
            if (categoryService.supprimer(id)) {
                System.out.println(" Catégorie " + id + " supprimée.");
            } else {
                System.out.println(" Aucune catégorie avec l'id " + id);
            }
        } catch (IllegalStateException e) {
            System.out.println("✘ " + e.getMessage());
        }
        ConsoleUtils.pause();
    }

    private void voirParId() {
        ConsoleUtils.titre("VOIR UNE CATÉGORIE");
        long id = ConsoleUtils.lireLong("Id : ");

        categoryService.findById(id).ifPresentOrElse(
                System.out::println,
                () -> System.out.println(" Catégorie introuvable.")
        );
        ConsoleUtils.pause();
    }
    
    private void supprimerDoublons() {
        ConsoleUtils.titre("SUPPRIMER LES DOUBLONS DE CATÉGORIES");

        List<Category> doublons = categoryService.findDoublons();

        if (doublons.isEmpty()) {
            System.out.println("Aucun doublon détecté.");
            ConsoleUtils.pause();
            return;
        }

        System.out.println("Catégories impliquées dans un doublon :");
        doublons.forEach(c ->
                System.out.println("  [" + c.getId() + "] " + c.getName()));

        System.out.println("\nLa catégorie gardée pour chaque nom est celle");
        System.out.println("avec le plus petit id. Les articles des doublons");
        System.out.println("seront réaffectés vers la catégorie gardée.");

        String reponse = ConsoleUtils.lireString("\nConfirmer ? (o/n) : ");
        if (!reponse.equalsIgnoreCase("o")) {
            System.out.println("Annulé.");
            ConsoleUtils.pause();
            return;
        }

        int nb = categoryService.supprimerDoublons();

        if (nb == 0) {
            System.out.println("Aucune catégorie supprimée.");
        } else {
            System.out.println(nb + " catégorie(s) supprimée(s).");
        }
        ConsoleUtils.pause();
    }
}
