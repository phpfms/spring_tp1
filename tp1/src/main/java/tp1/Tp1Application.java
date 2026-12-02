package tp1;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tp1.dao.ArticleRepository;
import tp1.dao.CategoryRepository;
import tp1.entities.Article;
import tp1.entities.Category;

import org.springframework.data.domain.Sort;

@SpringBootApplication
public class Tp1Application implements CommandLineRunner {

    // 1. On déclare les dépendances (elles sont "final")
    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;

    // 2. Le constructeur : Spring va automatiquement nous donner les repositories ici
    public Tp1Application(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
        this.articleRepository = articleRepository;
        this.categoryRepository = categoryRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(Tp1Application.class, args);
    }

    // 3. La méthode qui s'exécute au démarrage
    @Override
    public void run(String... args) throws Exception {
        // On sauvegarde une catégorie
    	Category smartphone = categoryRepository.save(new Category("Smartphone"));
        Category tablette = categoryRepository.save(new Category("Tablette"));
        Category pc = categoryRepository.save(new Category("PC"));
        
        // On sauvegarde un article
        articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, "smartphone haut de gamme", smartphone));
        articleRepository.save(new Article("iPhone 28,5", "Apple", 2000, "smartphone premium", smartphone));
        articleRepository.save(new Article("SpaceTab", "Samsung", 100, "tablette d'entrée de gamme", tablette));
        articleRepository.save(new Article("ePad", "Apple", 99.99, "tablette tactile 10 pouces", tablette));
        articleRepository.save(new Article("R510", "Asus", 2000, "PC portable bureautique", pc));
        articleRepository.save(new Article("F2200X", "MSI", 1000, "PC portable gaming", pc));
        System.out.println("Données insérées en base avec succès !");
        
    	
        System.out.println("--- Articles de la catégorie Smartphone ---");
        for (Article a : articleRepository.findByCategory_Id(smartphone.getId())) {
            System.out.println(a); // On affiche juste l'article
        }
        
        
        // ==========================================
        // Exercice 1.2 — Étape 1 : récupérer UN article
        // ==========================================

        // --- Moyen 1 : via JPQL ---
        List<Article> jpqlResults = articleRepository.findArticlesByBrandJpql("Apple");
        if (!jpqlResults.isEmpty()) {
            System.out.println("Moyen 1 (JPQL)    : " + jpqlResults.get(0));
        }

        // --- Moyen 2 : via SQL natif ---
        List<Article> nativeResults = articleRepository.findArticlesByBrandNative("Apple");
        if (!nativeResults.isEmpty()) {
            System.out.println("Moyen 2 (Native)  : " + nativeResults.get(0));
        }

        // (Alternative souvent attendue aussi : findById)
        articleRepository.findById(smartphone.getId())
                .ifPresent(a -> System.out.println("Moyen 3 (findById) : " + a));

        // ==========================================
        // Exercice 1.2 — Étape 2 : TOUS les articles
        // ==========================================
        System.out.println("\n");
        System.out.println("--- Tous les articles ---");
        articleRepository.findAll().forEach(System.out::println);
        
        // ================================================================
        // Exercice 1.3 : TOUS les articles avec marque et description
        // ================================================================
        System.out.println("\n");
        System.out.println("--- Articles Apple dont la description contient 'tablette' ---");
        articleRepository.findByDescriptionContainingAndBrand("tablette", "Apple")
                         .forEach(System.out::println);
        
        // ================================================================
        // Exercice 1.4 : supprimer un article à partir de l’id
        // ================================================================
        long idASupprimer = 9;
        if (articleRepository.existsById(idASupprimer)) {

            // --- deleteById() : suppression par id ---
            articleRepository.deleteById(idASupprimer);
            System.out.println("✔ Article " + idASupprimer + " supprimé");

        } else {
            System.out.println("✘ Aucun article avec l'id " + idASupprimer);
        }
        
        // ================================================================
        // Exercice 1.5 : mettre à jour un article à partir de l’id
        // ================================================================
        long idAModifier = 6;

        articleRepository.findById(idAModifier).ifPresent(article -> {

            // 1. On modifie les champs voulus
            article.setName("GalaxyS42 blingbling");
            article.setPrice(1500.0);
            article.setDescription("smartphone super cher");

            // 2. On sauvegarde : Spring fait un UPDATE car l'id existe déjà
            articleRepository.save(article);

            System.out.println("Article " + idAModifier + " mis à jour : " + article);
        });
        
        // ================================================================
        // Exercice 1.6 : catégories classés par ordre croissant puis décroissant
        // ================================================================
        System.out.println("--- Catégories (ordre croissant) ---");
        categoryRepository.findAll(Sort.by("name").ascending())
                          .forEach(c -> System.out.println(c.getName()));

        System.out.println("--- Catégories (ordre décroissant) ---");
        categoryRepository.findAll(Sort.by("name").descending())
                          .forEach(c -> System.out.println(c.getName()));
        
        
        // ================================================================
        // Exercice 1.7 : compter les articles par marque
        // ================================================================
        
        System.out.println("--- Nombre d'articles par marque ---");
        System.out.println("Samsung : " + articleRepository.countByBrand("Samsung"));
        System.out.println("Apple   : " + articleRepository.countByBrand("Apple"));
        System.out.println("Asus    : " + articleRepository.countByBrand("Asus"));

        System.out.println("--- Nombre d'articles par catégorie ---");
        System.out.println("Smartphone : " + articleRepository.countByCategory(smartphone));
        System.out.println("Tablette   : " + articleRepository.countByCategory(tablette));
        
    }
}