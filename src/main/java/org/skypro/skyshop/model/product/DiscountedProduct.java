package org.skypro.skyshop.model.product;

import java.util.UUID;

public class DiscountedProduct extends Product {
    private final int basePrice;
    private final int discount;

    public DiscountedProduct(String name, UUID id, int basePrice, int discount) {
        super(name, id);
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Недопустимая цена!");
        }

        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Недопустимая скидка!");
        }

        this.basePrice = basePrice;
        this.discount = discount;
    }

    @Override
    public int getProductPrice() {
        return (int)(basePrice * (100 - discount)/100);
    }

    @Override
    public String toString() {
        return getProductName() + ": Цена со скидкой " + getProductPrice() + ", скидка " + discount + "%)";
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public String getName() {
        return getProductName();
    }
}