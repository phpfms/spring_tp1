package tp1.console;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import tp1.entities.Article;
import tp1.entities.Category;
import tp1.service.ArticleService;
import tp1.service.CategoryService;

@Component
public class MainMenu {

    private final ArticleService articleService;
    private final CategoryService categoryService;
    private final ArticleMenu articleMenu;
    private final CategoryMenu categoryMenu;

    public MainMenu(ArticleService articleService,
                    CategoryService categoryService,
                    ArticleMenu articleMenu,
                    CategoryMenu categoryMenu) {
        this.articleService = articleService;
        this.categoryService = categoryService;
        this.articleMenu = articleMenu;
        this.categoryMenu = categoryMenu;
    }

    public void afficher() {
        boolean continuer = true;
        while (continuer) {
            ConsoleUtils.titre("ADMINISTRATION E-COMMERCE");
            System.out.println("1. Gérer les articles");
            System.out.println("2. Gérer les catégories");
            System.out.println("3. Afficher les articles d'une catégorie");
            System.out.println("0. Quitter");

            int choix = ConsoleUtils.lireInt("\nVotre choix : ");
            switch (choix) {
                case 1 -> articleMenu.afficher();
                case 2 -> categoryMenu.afficher();
                case 3 -> afficherArticlesParCategorie();
                case 0 -> continuer = false;
                default -> System.out.println(" Choix invalide.");
            }
        }
        System.out.println("\nAu revoir !");
    }

    private void afficherArticlesParCategorie() {
        ConsoleUtils.titre("ARTICLES D'UNE CATÉGORIE");
        long id = ConsoleUtils.lireLong("Id de la catégorie : ");

        Category cat = categoryService.findById(id).orElse(null);
        if (cat == null) {
            System.out.println(" Catégorie introuvable.");
            ConsoleUtils.pause();
            return;
        }

        int page = 0;
        while (true) {
            Page<Article> p = articleService.findPageByCategory(cat, page);

            System.out.println("\n--- Catégorie : " + cat.getName() + " ---");
            if (p.isEmpty()) {
                System.out.println("  (aucun article dans cette catégorie)");
            } else {
                p.getContent().forEach(System.out::println);
            }

            System.out.printf("%nPage %d / %d — %d article(s) au total%n",
                    page + 1, Math.max(1, p.getTotalPages()), p.getTotalElements());
            System.out.println("[S]uivant  [P]récédent  [Q]uitter");

            String c = ConsoleUtils.SCANNER.nextLine().trim().toUpperCase();
            if (c.equals("S") && p.hasNext()) page++;
            else if (c.equals("P") && p.hasPrevious()) page--;
            else if (c.equals("Q")) return;
        }
    }
}
