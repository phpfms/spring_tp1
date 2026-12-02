package tp1;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tp1.dao.ArticleRepository;
import tp1.dao.CategoryRepository;
import tp1.entities.Article;
import tp1.entities.Category;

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
        articleRepository.save(new Article("GalaxyS42", "Samsung", 1000, smartphone));
        articleRepository.save(new Article("iPhone 28,5", "Apple", 2000, smartphone));
        articleRepository.save(new Article("SpaceTab", "Samsung", 100, tablette));
        articleRepository.save(new Article("ePad", "Apple", 99.99, tablette));
        articleRepository.save(new Article("R510", "Asus", 2000, pc));
        articleRepository.save(new Article("F2200X", "MSI", 1000, pc));
        System.out.println("Données insérées en base avec succès !");
        
    	
        System.out.println("--- Articles de la catégorie Smartphone ---");
        for (Article a : articleRepository.findByCategory_Id(1L)) {
            System.out.println(a); // On affiche juste l'article
        }
    }
}