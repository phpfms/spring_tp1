package tp1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import tp1.console.MainMenu;
import tp1.dao.ArticleRepository;
import tp1.dao.CategoryRepository;
import tp1.entities.Article;
import tp1.entities.Category;

@SpringBootApplication
public class Tp1Application implements CommandLineRunner {

    private final ArticleRepository  articleRepository;
    private final CategoryRepository categoryRepository;
    private final MainMenu           mainMenu;

    // Spring injecte les 3 dépendances automatiquement (y compris MainMenu)
    public Tp1Application(ArticleRepository articleRepository,
                          CategoryRepository categoryRepository,
                          MainMenu mainMenu) {
        this.articleRepository  = articleRepository;
        this.categoryRepository = categoryRepository;
        this.mainMenu           = mainMenu;
    }

    public static void main(String[] args) {
        SpringApplication.run(Tp1Application.class, args);
    }

    // ================================================================
    // Démarrage : 1) injection des données de test  2) console d'admin
    // ================================================================
    @Override
    public void run(String... args) {
    	if (articleRepository.count() == 0) {
    		uploadCategoriesAndArticles();
            System.out.println("Données de test insérées.");
        } else {
            System.out.println("Base déjà remplie (" + articleRepository.count() + " articles), injection ignorée.");
        }
        mainMenu.afficher();
    }

    // ================================================================
    // insertion des données de test
    // ================================================================
    private void uploadCategoriesAndArticles() {

        Category smartphone = categoryRepository.save(new Category("Smartphone"));
        Category tablette   = categoryRepository.save(new Category("Tablette"));
        Category pc         = categoryRepository.save(new Category("PC"));

        articleRepository.save(new Article("GalaxyS42",   "Samsung", 1000,  "smartphone haut de gamme",   smartphone));
        articleRepository.save(new Article("iPhone 28,5", "Apple",   2000,  "smartphone premium",         smartphone));
        articleRepository.save(new Article("SpaceTab",    "Samsung", 100,   "tablette d'entrée de gamme", tablette));
        articleRepository.save(new Article("ePad",        "Apple",   99.99, "tablette tactile 10 pouces", tablette));
        articleRepository.save(new Article("R510",        "Asus",    2000,  "PC portable bureautique",    pc));
        articleRepository.save(new Article("F2200X",      "MSI",     1000,  "PC portable gaming",         pc));

        System.out.println("Données insérées en base avec succès !");
    }
}