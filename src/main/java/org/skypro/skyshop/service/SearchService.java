package org.skypro.skyshop.service;

import org.skypro.skyshop.model.search.SearchResult;
import org.skypro.skyshop.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SearchService {
    private final StorageService storageService;
    public SearchService(StorageService storageService) {
        this.storageService = storageService;
    }
    public Collection<Searchable> getAllSearchables() {
        List<Searchable> searchables = new ArrayList<>();
        searchables.addAll(storageService.getAllProducts());
        searchables.addAll(storageService.getAllArticles());
        return searchables;
    }
    public Collection<SearchResult> search(String pattern) {
        return getAllSearchables().stream()
                .filter(searchable -> searchable.getName().contains(pattern))
                .map(SearchResult::fromSearchable)
                .collect(Collectors.toList());
    }
}