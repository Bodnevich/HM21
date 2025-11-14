package org.skypro.skyshop.controller;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.service.StorageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
public class ShopController {
    private final StorageService storageService;
    private ShopController searchService;

    public ShopController(StorageService storageService) {
        this.storageService = storageService;
    }

    @GetMapping ("/products")
    public Collection<Product>getAllProducts() {
        return  storageService.getAllProducts();
    }

    @GetMapping ("/articles")
    public Collection<Article>getAllArticles() {
        return  storageService.getAllArticles();
    }

    @GetMapping ("/search")
    public Collection<SearchResult>search(@RequestParam String pattern) {
        return searchService.search(pattern);
    }
}
