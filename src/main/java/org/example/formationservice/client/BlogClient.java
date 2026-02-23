package org.example.formationservice.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "BLOG-SERVICE")
public interface BlogClient {

    @GetMapping("/articles")
    List<ArticleDto> getAllArticles();
}