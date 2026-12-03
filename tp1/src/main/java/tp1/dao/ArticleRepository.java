package tp1.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import tp1.entities.Article;
import tp1.entities.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


//permet de recuper des methodes deja faites par spring comme find_by_id()

// je peux en ajouter ici

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    // C'est vide ! Et c'est normal.
	
	List<Article> findByBrand (String brand);
	
	// 1. Requête JPQL (par défaut)
    @Query("SELECT a FROM Article a WHERE a.brand = ?1")
    List<Article> findArticlesByBrandJpql(String brand);
	
	// 2. La même requête, mais en SQL NATIF
	@Query(value = "SELECT * FROM article WHERE brand = ?1", nativeQuery = true)
    List<Article> findArticlesByBrandNative(String brand);
	
	List<Article> findByCategory_Id(Long id);
	
	List<Article> findByDescriptionContainingAndBrand(String description, String brand);
	
	long countByBrand(String brand);
	long countByCategory(Category category);
	
	//pagination
	Page<Article> findByCategory(Category category, Pageable pageable);
}