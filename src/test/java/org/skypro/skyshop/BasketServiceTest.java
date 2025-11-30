package org.skypro.skyshop;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.skypro.skyshop.exception.NoSuchProductException;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.service.BasketService;
import org.skypro.skyshop.service.StorageService;

import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BasketServiceTest {
    @Mock
    private ProductBasket mockProductBasket;

    @Mock
    private StorageService mockStorageService;

    @InjectMocks
    private BasketService basketService;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddNonExistingProduct() {
        UUID fakeUuid = UUID.randomUUID();
        when(mockStorageService.getProductById(fakeUuid)).thenThrow(new NoSuchProductException("Нет такого товара"));

        assertThrows(NoSuchProductException.class, () -> basketService.addProductToBasket(fakeUuid));
    }

    @Test
    void testAddValidProduct() {
        UUID validUuid = UUID.randomUUID();
        Product validProduct = new SimpleProduct("Правильный товар", validUuid, 80);
        when(mockStorageService.getProductById(validUuid)).thenReturn(Optional.of(validProduct));

        basketService.addProductToBasket(validUuid);

        verify(mockProductBasket).addProduct(validUuid);
    }

    @Test
    void testGetEmptyBasket() {
        when(mockProductBasket.getBasketItems()).thenReturn(Collections.emptyMap());

        var emptyBasket = basketService.getUserBasket();
        assertEquals(emptyBasket.items().size(), 0);
    }

    @Test
    void testGetFilledBasket() {
        UUID productId = UUID.randomUUID();
        Product product = new SimpleProduct("Заполненный товар", productId, 100);
        Map<UUID, Integer> basketItems = Map.of(productId, 1);

        when(mockProductBasket.getBasketItems()).thenReturn(basketItems);
        when(mockStorageService.getProductById(productId)).thenReturn(Optional.of(product));

        var filledBasket = basketService.getUserBasket();
        assertEquals(filledBasket.items().size(), 1);
        assertEquals(filledBasket.total(), product.getProductPrice());
    }
}
