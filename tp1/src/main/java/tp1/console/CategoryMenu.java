package tp1.console;

import org.springframework.stereotype.Component;

// ============================================================
// RÔLE : Sous-menu CRUD pour les catégories (pas de pagination).
// ============================================================
//
//   ===== CATÉGORIES =====
//   1. Lister toutes les catégories
//   2. Ajouter une catégorie
//   3. Modifier une catégorie
//   4. Supprimer une catégorie
//   5. Voir une catégorie par id
//   0. Retour
//
//   OPTION 4 (suppression) :
//   Catcher l'IllegalStateException levée par CategoryService.supprimer()
//   quand la catégorie contient encore des articles, et afficher un
//   message clair à l'utilisateur :
//      try { categoryService.supprimer(id); ... }
//      catch (IllegalStateException e) { System.out.println(e.getMessage()); }
//
// DÉPENDANCE : CategoryService
// MÉTHODE PUBLIQUE : public void afficher()
// ============================================================

@Component
public class CategoryMenu {
    // TODO : implémenter les 5 options.
}
