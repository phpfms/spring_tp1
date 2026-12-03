package tp1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import tp1.dao.ArticleRepository;
import tp1.dao.CategoryRepository;
import tp1.entities.Category;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;

import tp1.entities.Article;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ArticleRepository articleRepository;

    public CategoryService(CategoryRepository categoryRepository,
                           ArticleRepository articleRepository) {
        this.categoryRepository = categoryRepository;
        this.articleRepository = articleRepository;
    }

    public List<Category> findAll() {
        return categoryRepository.findAll(Sort.by("name").ascending());
    }

    public List<Category> findAllSorted(boolean asc) {
        Sort sort = asc
                ? Sort.by("name").ascending()
                : Sort.by("name").descending();
        return categoryRepository.findAll(sort);
    }

    public Optional<Category> findById(Long id) {
        return categoryRepository.findById(id);
    }

    public Category ajouter(String nom) {
        return categoryRepository.save(new Category(nom));
    }

    public Category mettreAJour(Long id, String nom) {
        Category category = categoryRepository.findById(id).orElse(null);
        if (category == null) {
            return null;
        }
        category.setName(nom);
        return categoryRepository.save(category);
    }

    public boolean supprimer(Long id) {
        Category category = categoryRepository.findById(id).orElse(null);
        if (category == null) {
            return false;
        }

        long nbArticles = articleRepository.countByCategory(category);
        if (nbArticles > 0) {
            throw new IllegalStateException(
                    "Suppression impossible : cette categorie contient "
                            + nbArticles + " article(s)");
        }

        categoryRepository.delete(category);
        return true;
    }
    
    public List<Category> findDoublons() {
        List<Category> toutes = categoryRepository.findAll(Sort.by("id").ascending());

        Map<String, List<Category>> parNom = new LinkedHashMap<>();
        for (Category c : toutes) {
            parNom.computeIfAbsent(c.getName(), k -> new ArrayList<>()).add(c);
        }

        List<Category> doublons = new ArrayList<>();
        for (List<Category> groupe : parNom.values()) {
            if (groupe.size() > 1) {
                doublons.addAll(groupe);
            }
        }
        return doublons;
    }
    
    @Transactional
    public int supprimerDoublons() {
        List<Category> toutes = categoryRepository.findAll(Sort.by("id").ascending());

        Map<String, Category> gardees = new LinkedHashMap<>();
        int supprimees = 0;

        for (Category c : toutes) {
            Category gardee = gardees.get(c.getName());

            if (gardee == null) {
                // Première de son nom : on la garde
                gardees.put(c.getName(), c);
                continue;
            }

            // Doublon : on transfère ses articles vers la catégorie gardée
            List<Article> articles = articleRepository.findByCategory_Id(c.getId());
            for (Article a : articles) {
                a.setCategory(gardee);
                articleRepository.save(a);
            }

            categoryRepository.delete(c);
            supprimees++;
        }

        return supprimees;
    }
    
    
}
