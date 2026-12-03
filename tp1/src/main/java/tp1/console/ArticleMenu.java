package tp1.console;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import tp1.entities.Article;
import tp1.entities.Category;
import tp1.service.ArticleService;
import tp1.service.CategoryService;

@Component
public class ArticleMenu {

    private final ArticleService articleService;
    private final CategoryService categoryService;

    public ArticleMenu(ArticleService articleService, CategoryService categoryService) {
        this.articleService = articleService;
        this.categoryService = categoryService;
    }

    public void afficher() {
        boolean continuer = true;
        while (continuer) {
            ConsoleUtils.titre("ARTICLES");
            System.out.println("1. Lister tous les articles (paginé)");
            System.out.println("2. Ajouter un article");
            System.out.println("3. Modifier un article");
            System.out.println("4. Supprimer un article");
            System.out.println("5. Voir un article par id");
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
        int page = 0;
        while (true) {
            Page<Article> p = articleService.findPage(page);

            ConsoleUtils.titre("LISTE DES ARTICLES (page " + (page + 1) + ")");
            if (p.isEmpty()) {
                System.out.println("  (aucun article en base)");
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

    private void ajouter() {
        ConsoleUtils.titre("AJOUTER UN ARTICLE");

        String name = ConsoleUtils.lireString("Nom         : ");
        String brand = ConsoleUtils.lireString("Marque      : ");
        double price = ConsoleUtils.lireDouble("Prix        : ");
        String desc = ConsoleUtils.lireString("Description : ");

        List<Category> cats = categoryService.findAll();
        if (cats.isEmpty()) {
            System.out.println("  ✘ Aucune catégorie en base. Créez-en une d'abord.");
            ConsoleUtils.pause();
            return;
        }

        System.out.println("\nCatégories disponibles :");
        cats.forEach(c -> System.out.println("  [" + c.getId() + "] " + c.getName()));

        long catId = ConsoleUtils.lireLong("Id catégorie : ");
        Category cat = categoryService.findById(catId).orElse(null);
        if (cat == null) {
            System.out.println(" Catégorie " + catId + " introuvable.");
            ConsoleUtils.pause();
            return;
        }

        Article created = articleService.ajouter(
                new Article(name, brand, price, desc, cat));
        System.out.println(" Article créé (id=" + created.getId() + ")");
        ConsoleUtils.pause();
    }

    private void modifier() {
        ConsoleUtils.titre("MODIFIER UN ARTICLE");
        long id = ConsoleUtils.lireLong("Id de l'article à modifier : ");

        Article existing = articleService.findById(id).orElse(null);
        if (existing == null) {
            System.out.println(" Article introuvable.");
            ConsoleUtils.pause();
            return;
        }

        System.out.println("Article actuel : " + existing);
        System.out.println("(Entrée = conserver la valeur actuelle)\n");

        String name = ConsoleUtils.lireStringAvecDefaut("Nom        ", existing.getName());
        String brand = ConsoleUtils.lireStringAvecDefaut("Marque     ", existing.getBrand());
        double price = ConsoleUtils.lireDoubleAvecDefaut("Prix       ", existing.getPrice());
        String desc = ConsoleUtils.lireStringAvecDefaut("Description", existing.getDescription());

        List<Category> cats = categoryService.findAll();
        System.out.println("\nCatégories disponibles :");
        cats.forEach(c -> System.out.println("  [" + c.getId() + "] " + c.getName()));

        long catId = ConsoleUtils.lireLongAvecDefaut(
                "Id catégorie", existing.getCategory().getId());

        Category cat = categoryService.findById(catId).orElse(null);
        if (cat == null) {
            System.out.println(" Catégorie " + catId + " introuvable.");
            ConsoleUtils.pause();
            return;
        }

        Article updated = articleService.mettreAJour(id, name, brand, price, desc, cat);
        System.out.println(" Article mis à jour : " + updated);
        ConsoleUtils.pause();
    }

    private void supprimer() {
        ConsoleUtils.titre("SUPPRIMER UN ARTICLE");
        long id = ConsoleUtils.lireLong("Id de l'article à supprimer : ");

        if (articleService.supprimer(id)) {
            System.out.println(" Article " + id + " supprimé.");
        } else {
            System.out.println(" Aucun article avec l'id " + id);
        }
        ConsoleUtils.pause();
    }

    private void voirParId() {
        ConsoleUtils.titre("VOIR UN ARTICLE");
        long id = ConsoleUtils.lireLong("Id : ");

        articleService.findById(id).ifPresentOrElse(
                System.out::println,
                () -> System.out.println(" Article introuvable.")
        );
        ConsoleUtils.pause();
    }
    
    private void supprimerDoublons() {
        ConsoleUtils.titre("SUPPRIMER LES DOUBLONS D'ARTICLES");

        List<Article> doublons = articleService.findDoublons();

        if (doublons.isEmpty()) {
            System.out.println("Aucun doublon détecté.");
            ConsoleUtils.pause();
            return;
        }

        System.out.println("Articles concernés par un doublon :");
        doublons.forEach(a -> System.out.println("  [" + a.getId() + "] " + a));

        System.out.println("\nPour chaque groupe, l'article gardé est celui");
        System.out.println("avec le plus petit id. Les autres seront supprimés.");

        String reponse = ConsoleUtils.lireString("\nConfirmer ? (o/n) : ");
        if (!reponse.equalsIgnoreCase("o")) {
            System.out.println("Annulé.");
            ConsoleUtils.pause();
            return;
        }

        int nb = articleService.supprimerDoublons();

        if (nb == 0) {
            System.out.println("Aucun article supprimé.");
        } else {
            System.out.println(nb + " article(s) supprimé(s).");
        }
        ConsoleUtils.pause();
    }
}
