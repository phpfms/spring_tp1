package tp1.service;

import org.springframework.stereotype.Service;

// ============================================================
// RÔLE : Toute la logique MÉTIER des articles.
// ============================================================
//
// MÉTHODES À IMPLÉMENTER :
//  - List<Article> findAll()                        -> articleRepository.findAll()
//  - Page<Article> findPage(int numPage)            -> page de 5 articles
//        PageRequest.of(numPage, 5, Sort.by("id"))
//  - Page<Article> findPageByCategory(Category, int)
//        nécessite Page<Article> findByCategory(Category, Pageable)
//        ajoutée dans ArticleRepository
//  - Optional<Article> findById(Long id)
//  - Article ajouter(Article a)                     -> save
//  - Article mettreAJour(Long id, ...)              -> findById + setters + save
//  - boolean supprimer(Long id)                     -> existsById puis deleteById
//
// ne pas mettre ici : Scanner, System.out.println, menus.
// ============================================================

@Service
public class ArticleService {
    // TODO : injecter ArticleRepository via constructeur,
    //        puis implémenter les méthodes listées ci-dessus.
}
