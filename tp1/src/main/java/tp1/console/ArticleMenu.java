package tp1.console;

import org.springframework.stereotype.Component;

// ============================================================
// RÔLE : Sous-menu CRUD + PAGINATION pour les articles.
// ============================================================
//
//   ===== ARTICLES =====
//   1. Lister tous les articles (paginé, 5 par page)
//   2. Ajouter un article
//   3. Modifier un article
//   4. Supprimer un article
//   5. Voir un article par id
//   0. Retour
//
// PAGINATION (option 1) :
//   int page = 0;
//   while (true) {
//       Page<Article> p = articleService.findPage(page);
//       p.getContent().forEach(System.out::println);
//       System.out.printf("Page %d/%d — %d articles au total%n",
//                         page + 1, p.getTotalPages(), p.getTotalElements());
//       System.out.println("[S]uivant [P]récédent [Q]uitter");
//       String c = ConsoleUtils.SCANNER.nextLine().trim().toUpperCase();
//       if (c.equals("S") && p.hasNext())    page++;
//       else if (c.equals("P") && p.hasPrevious()) page--;
//       else if (c.equals("Q"))              return;
//   }
//
// DÉPENDANCES : ArticleService, CategoryService
//   (CategoryService pour la liste des catégories à l'ajout/modif)
//
// MÉTHODE PUBLIQUE : public void afficher()
// ============================================================

@Component
public class ArticleMenu {
    // TODO : implémenter les 5 options.
}
