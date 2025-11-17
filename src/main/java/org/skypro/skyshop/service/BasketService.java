package org.skypro.skyshop.service;

import java.util.*;

import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;
    private java.util.stream.Collectors Collectors;

    @Autowired
    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProductToBasket (UUID productId) {
        Optional<Product> productOpt = storageService.getProductById(productId);

        if (productOpt.isPresent()) {
            productBasket.addProduct(productId);
        } else {
            throw new IllegalArgumentException("Нет продукта с таким ID.");
        }

    }

    public UserBasket getUserBasket() {
        Map<UUID, Integer> basketItems = productBasket.getBasketItems();

        List<BasketItem> userBasketItems = basketItems.entrySet().stream()
                .map(entry -> {
                    UUID productId = entry.getKey();
                    int quantity = entry.getValue();

                    Optional<Product> productOpt = storageService.getProductById(productId);
                    if (productOpt.isPresent()) {
                        Product product = productOpt.get();
                        return new BasketItem(product, quantity);
                    } else {
                        throw new RuntimeException("Ошибка загрузки продукта");
                    }
                })
                .collect(Collectors.toList());

        int total = userBasketItems.stream()
                .mapToInt(item -> item.quantity() * item.product().getProductPrice())
                .sum();
        return new UserBasket(userBasketItems, total);
    }

    public record BasketItem(Product product, int quantity) {}

    public record UserBasket(List<BasketItem> items, int total) {}
}
