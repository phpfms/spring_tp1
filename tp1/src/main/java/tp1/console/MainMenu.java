package tp1.console;

import org.springframework.stereotype.Component;

// ============================================================
// RÔLE : Menu PRINCIPAL (boucle infinie jusqu'à 'Quitter').
// ============================================================
//
// AFFICHAGE ATTENDU :
//
//   ===== ADMINISTRATION E-COMMERCE =====
//   1. Gérer les articles
//   2. Gérer les catégories
//   3. Afficher les articles d'une catégorie
//   0. Quitter
//
// COMPORTEMENT :
//  - Choix 1 -> ArticleMenu.afficher()
//  - Choix 2 -> CategoryMenu.afficher()
//  - Choix 3 -> demander l'id de la catégorie, puis boucle de
//              pagination via articleService.findPageByCategory()
//  - Choix 0 -> sortir de la boucle -> fin du programme
//
// DÉPENDANCES À INJECTER (constructeur) :
//   ArticleService, CategoryService, ArticleMenu, CategoryMenu
//
// MÉTHODE PUBLIQUE : public void afficher()
// ============================================================

@Component
public class MainMenu {
    // TODO : injecter les 4 dépendances puis implémenter afficher().
}
