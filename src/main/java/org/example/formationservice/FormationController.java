package org.example.formationservice;

import org.example.formationservice.client.BlogClient;
import org.example.formationservice.client.ArticleDto;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/formations")
public class FormationController {

    private final FormationService formationService;
    private final BlogClient blogClient;

    public FormationController(FormationService formationService, BlogClient blogClient) {
        this.formationService = formationService;
        this.blogClient = blogClient;
    }

    @PostMapping
    public Formation create(@RequestBody Formationdto dto) {
        return formationService.create(dto);
    }

    @GetMapping
    public List<Formation> getAll() {
        return formationService.getAll();
    }

    @GetMapping("/{id}")
    public Formation getById(@PathVariable Long id) {
        return formationService.getById(id);
    }

    @GetMapping("/with-articles")
    public Map<String, Object> getWithArticles() {

        List<ArticleDto> articles = blogClient.getAllArticles();

        Map<String, Object> response = new HashMap<>();
        response.put("formations", formationService.getAll());
        response.put("articlesFromBlogService", articles);
        response.put("message", "Communication OK via OpenFeign");

        return response;
    }
}