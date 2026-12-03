package tp1.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import tp1.dao.ArticleRepository;
import tp1.entities.Article;
import tp1.entities.Category;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.transaction.annotation.Transactional;

@Service
public class ArticleService {

    private static final int PAGE_SIZE = 5;

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public List<Article> findAll() {
        return articleRepository.findAll(Sort.by("id").ascending());
    }

    public Page<Article> findPage(int numPage) {
        Pageable pageable = PageRequest.of(numPage, PAGE_SIZE, Sort.by("id").ascending());
        return articleRepository.findAll(pageable);
    }

    public Page<Article> findPageByCategory(Category category, int numPage) {
        Pageable pageable = PageRequest.of(numPage, PAGE_SIZE, Sort.by("id").ascending());
        return articleRepository.findByCategory(category, pageable);
    }

    public Optional<Article> findById(Long id) {
        return articleRepository.findById(id);
    }

    public Article ajouter(Article article) {
        return articleRepository.save(article);
    }

    public Article mettreAJour(Long id, String name, String brand,
                               double price, String description, Category category) {

        Article article = articleRepository.findById(id).orElse(null);
        if (article == null) {
            return null;
        }

        article.setName(name);
        article.setBrand(brand);
        article.setPrice(price);
        article.setDescription(description);
        article.setCategory(category);

        return articleRepository.save(article);
    }

    public boolean supprimer(Long id) {
        if (!articleRepository.existsById(id)) {
            return false;
        }
        articleRepository.deleteById(id);
        return true;
    }
    
    public List<Article> findDoublons() {
        List<Article> tous = articleRepository.findAll(Sort.by("id").ascending());

        Map<String, List<Article>> parCle = new LinkedHashMap<>();
        for (Article a : tous) {
            String cle = a.getName()
                    + "|" + a.getBrand()
                    + "|" + a.getPrice()
                    + "|" + (a.getDescription() == null ? "" : a.getDescription())
                    + "|" + (a.getCategory() == null ? "" : a.getCategory().getId());

            parCle.computeIfAbsent(cle, k -> new ArrayList<>()).add(a);
        }
    
        List<Article> doublons = new ArrayList<>();
        for (List<Article> groupe : parCle.values()) {
            if (groupe.size() > 1) {
                doublons.addAll(groupe);
            }
        }
        return doublons;
    }
    
    @Transactional
    public int supprimerDoublons() {
        List<Article> tous = articleRepository.findAll(Sort.by("id").ascending());

        Map<String, Article> gardes = new LinkedHashMap<>();
        int supprimes = 0;

        for (Article a : tous) {
            String cle = a.getName()
                    + "|" + a.getBrand()
                    + "|" + a.getPrice()
                    + "|" + (a.getDescription() == null ? "" : a.getDescription())
                    + "|" + (a.getCategory() == null ? "" : a.getCategory().getId());

            if (!gardes.containsKey(cle)) {
                // Premier de son "groupe" : on le garde
                gardes.put(cle, a);
            } else {
                // Doublon : on supprime
                articleRepository.delete(a);
                supprimes++;
            }
        }
        return supprimes;
    }
    
}
