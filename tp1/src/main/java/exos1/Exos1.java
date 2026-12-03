package exos1;

import java.util.List;

import org.springframework.data.domain.Sort;

import tp1.dao.ArticleRepository;
import tp1.dao.CategoryRepository;
import tp1.entities.Article;
import tp1.entities.Category;

// ================================================================
// Mémo des exercices 1.2 à 1.7 — CLASSE NON APPELÉE.
// Sert de référence. Aucune annotation Spring, jamais exécutée.
// Pour la lancer ponctuellement, appeler une méthode depuis
// Tp1Application.run() (voir l'exemple en bas du fichier).
// ================================================================
public class Exos1 {

    private Exos1() { }   // utilitaire : pas d'instanciation

    // ------------------------------------------------------------
    // Exercice 1.2 : récupérer UN article (2 moyens) puis TOUS
    // ------------------------------------------------------------
    public static void ex12(ArticleRepository articleRepo, Category smartphone) {

        System.out.println("\n=== Exercice 1.2 ===");

        List<Article> jpql = articleRepo.findArticlesByBrandJpql("Apple");
        if (!jpql.isEmpty()) System.out.println("Moyen 1 (JPQL)   : " + jpql.get(0));

        List<Article> natif = articleRepo.findArticlesByBrandNative("Apple");
        if (!natif.isEmpty()) System.out.println("Moyen 2 (Native) : " + natif.get(0));

        articleRepo.findById(smartphone.getId())
                .ifPresent(a -> System.out.println("Moyen 3 (findById) : " + a));

        System.out.println("--- Tous les articles ---");
        articleRepo.findAll().forEach(System.out::println);
    }

    // ------------------------------------------------------------
    // Exercice 1.3 : articles d'une marque dont la description contient X
    // ------------------------------------------------------------
    public static void ex13(ArticleRepository articleRepo) {
        System.out.println("\n=== Exercice 1.3 ===");
        articleRepo.findByDescriptionContainingAndBrand("tablette", "Apple")
                .forEach(System.out::println);
    }

    // ------------------------------------------------------------
    // Exercice 1.4 : supprimer un article par id
    // ------------------------------------------------------------
    public static void ex14(ArticleRepository articleRepo, long id) {
        System.out.println("\n=== Exercice 1.4 ===");
        if (articleRepo.existsById(id)) {
            articleRepo.deleteById(id);
            System.out.println("✔ Article " + id + " supprimé");
        } else {
            System.out.println("✘ Aucun article avec l'id " + id);
        }
    }

    // ------------------------------------------------------------
    // Exercice 1.5 : mettre à jour un article par id
    // ------------------------------------------------------------
    public static void ex15(ArticleRepository articleRepo, long id) {
        System.out.println("\n=== Exercice 1.5 ===");
        articleRepo.findById(id).ifPresent(a -> {
            a.setName("GalaxyS42 blingbling");
            a.setPrice(1500.0);
            a.setDescription("smartphone super cher");
            articleRepo.save(a);
            System.out.println("✔ Article " + id + " mis à jour : " + a);
        });
    }

    // ------------------------------------------------------------
    // Exercice 1.6 : tri des catégories (croissant puis décroissant)
    // ------------------------------------------------------------
    public static void ex16(CategoryRepository categoryRepo) {
        System.out.println("\n=== Exercice 1.6 ===");
        System.out.println("--- Ordre croissant ---");
        categoryRepo.findAll(Sort.by("name").ascending())
                .forEach(c -> System.out.println(c.getName()));
        System.out.println("--- Ordre décroissant ---");
        categoryRepo.findAll(Sort.by("name").descending())
                .forEach(c -> System.out.println(c.getName()));
    }

    // ------------------------------------------------------------
    // Exercice 1.7 : compter les articles par marque et catégorie
    // ------------------------------------------------------------
    public static void ex17(ArticleRepository articleRepo, Category smartphone) {
        System.out.println("\n=== Exercice 1.7 ===");
        System.out.println("Samsung : " + articleRepo.countByBrand("Samsung"));
        System.out.println("Apple   : " + articleRepo.countByBrand("Apple"));
        System.out.println("Asus    : " + articleRepo.countByBrand("Asus"));
        System.out.println("Smartphone : " + articleRepo.countByCategory(smartphone));
    }
}