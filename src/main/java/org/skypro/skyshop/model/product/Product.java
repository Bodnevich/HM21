package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    protected String productName;
    private final UUID id;

    public Product(String productName, UUID id) {
        if (productName == null || productName.trim().isBlank()) {
            throw new IllegalArgumentException("Продукт не может быть пустым, заполните название!");
        }
        this.productName = productName;
        this.id = id;
    }

    public String getProductName () {
        return productName;
    }

    public abstract int getProductPrice();

    public abstract boolean isSpecial();

        @Override
        @JsonIgnore
        public String getSearchTerm() {
        return productName;
        }

        @Override
        @JsonIgnore
        public String getContentType() {
        return "Product";
        }

        @Override
        public String getObjectName() {
        return productName;
        }

        @Override
        public String toString() {
            return "Product{" +
                    "productName='" + productName + '\'' +
                    '}';
        }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(productName, product.productName);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(productName);
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public  String getName() {
            return productName;
    }
}
