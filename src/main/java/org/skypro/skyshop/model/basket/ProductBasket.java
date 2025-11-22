package org.skypro.skyshop.model.basket;

import org.skypro.skyshop.model.product.Product;

import java.util.*;

public class ProductBasket {
    private final Map<UUID, Integer> basketItems = new HashMap<>();

    public void addProduct(UUID productId) {
        basketItems.merge(productId, 1, Integer::sum);
    }

    public Map<UUID, Integer> getBasketItems() {
        return Collections.unmodifiableMap(basketItems);
    }
}
