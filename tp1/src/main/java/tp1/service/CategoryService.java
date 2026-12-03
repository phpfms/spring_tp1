package tp1.service;

import org.springframework.stereotype.Service;

// ============================================================
// RÔLE : Toute la logique MÉTIER des catégories.
// ============================================================
//
// MÉTHODES À IMPLÉMENTER :
//  - List<Category> findAll()
//  - List<Category> findAllSorted(boolean asc)
//        categoryRepository.findAll(Sort.by("name").ascending()/descending())
//  - Optional<Category> findById(Long id)
//  - Category ajouter(Category c)                  -> save
//  - Category mettreAJour(Long id, String nom)     -> findById + setName + save
//  - boolean supprimer(Long id)
//        ⚠️ VÉRIFIER que la catégorie n'a AUCUN article avant
//        (sinon MariaDB refusera à cause de la FK).
//        Lever IllegalStateException("Catégorie non vide").
// ============================================================

@Service
public class CategoryService {
    // TODO : injecter CategoryRepository via constructeur,
    //        puis implémenter les méthodes listées ci-dessus.
}
