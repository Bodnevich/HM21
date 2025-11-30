package org.skypro.skyshop;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.SearchService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collections;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

class SearchServiceTest {
    @Mock
    private StorageService mockStorageService;

    @InjectMocks
    private SearchService searchService;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSearchWhenNoDataInStorage() {
        when(mockStorageService.getAllProducts()).thenReturn(Collections.emptyList());
        when(mockStorageService.getAllArticles()).thenReturn(Collections.emptyList());

        var result = searchService.search("любое слово");
        assertTrue(result.isEmpty());
    }

    @Test
    void testSearchWithUnmatchedData() {
        Product product = new SimpleProduct("Булка", UUID.randomUUID(), 50);
        Article article = new Article("Газета", "", UUID.randomUUID());

        when(mockStorageService.getAllProducts()).thenReturn(Collections.singletonList(product));
        when(mockStorageService.getAllArticles()).thenReturn(Collections.singletonList(article));

        var result = searchService.search("неподходящее слово");
        assertTrue(result.isEmpty());
    }

    @Test
    void testSearchFindsMatchingElement() {
        Product matchingProduct = new SimpleProduct("Пармезан", UUID.randomUUID(), 80);
        Article nonMatchingArticle = new Article("Ореховыми", "", UUID.randomUUID());

        when(mockStorageService.getAllProducts()).thenReturn(Collections.singletonList(matchingProduct));
        when(mockStorageService.getAllArticles()).thenReturn(Collections.singletonList(nonMatchingArticle));

        var result = searchService.search("Пармезан");
        assertEquals(1, result.size());
        assertEquals("Пармезан", result.iterator().next().getName());
    }
}
