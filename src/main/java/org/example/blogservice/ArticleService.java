package org.example.blogservice;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public Article create(Articledto dto) {
        Article a = new Article();
        a.setTitre(dto.getTitre());
        a.setContenu(dto.getContenu());
        a.setStatut(dto.getStatut());
        a.setAuteurId(dto.getAuteurId());
        a.setDateCreation(LocalDateTime.now());
        return articleRepository.save(a);
    }

    public List<Article> getAll() {
        return articleRepository.findAll();
    }

    public Article getById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));
    }

    public Article update(Long id, Articledto dto) {
        Article a = getById(id);
        a.setTitre(dto.getTitre());
        a.setContenu(dto.getContenu());
        a.setStatut(dto.getStatut());
        a.setAuteurId(dto.getAuteurId());
        return articleRepository.save(a);
    }

    public void delete(Long id) {
        articleRepository.deleteById(id);
    }
}