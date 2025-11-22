package org.skypro.skyshop.service;

import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> products = new HashMap<>();
    private final Map<UUID, Article> articles = new HashMap<>();

    public StorageService() {
        products.put(UUID.randomUUID(), new SimpleProduct ("Пармезан", UUID.randomUUID(), 170));
        products.put(UUID.randomUUID(), new SimpleProduct ("Спагетти", UUID.randomUUID(),  90));
        products.put(UUID.randomUUID(), new SimpleProduct("Сливки", UUID.randomUUID(),  140));
        products.put(UUID.randomUUID(), new SimpleProduct("Бекон", UUID.randomUUID(),  210));

        articles.put(UUID.randomUUID(), new Article("Пармезан", "Плотная однородная текстура и пряный вкус с тонкими ореховыми нотками", UUID.randomUUID()));
        articles.put(UUID.randomUUID(), new Article("Спагетти", "Из твердых сортов пшеницы. Продукт из Италии", UUID.randomUUID()));
        articles.put(UUID.randomUUID(), new Article("Сливки", "Жирность 15%. Натуральный продукт", UUID.randomUUID()));
        articles.put(UUID.randomUUID(), new Article("Бекон", "Сырокопченый. Без усилителей вкуса", UUID.randomUUID()));
    }

public Collection<Article> getAllArticles() {
        return articles.values();
    }

public  Collection<Product>getAllProducts() {
        return products.values();
    }

    public Optional<Product> getProductById(UUID id) throws NoSuchProductException {
        Optional<Product> product = Optional.ofNullable(products.get(id));
        if (product.isEmpty()) {
            throw new NoSuchProductException("Товар с данным ID не найден");
        }
        return product;
    }
}