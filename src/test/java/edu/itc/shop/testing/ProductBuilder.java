package edu.itc.shop.testing;

import java.util.concurrent.atomic.AtomicInteger;

import edu.itc.shop.domain.Product;

/**
 * A test data builder for {@link Product}. Every builder starts with sensible defaults and a
 * unique SKU, so tests only have to set the fields they actually care about.
 */
public final class ProductBuilder {

    private static final AtomicInteger SEQUENCE = new AtomicInteger();

    private String sku = "SKU-" + SEQUENCE.incrementAndGet();
    private String name = "Test product";
    private int priceCents = 999;
    private int stock = 0;

    private ProductBuilder() {
    }

    public static ProductBuilder aProduct() {
        return new ProductBuilder();
    }

    public ProductBuilder withSku(String sku) {
        this.sku = sku;
        return this;
    }

    public ProductBuilder withName(String name) {
        this.name = name;
        return this;
    }

    public ProductBuilder withPriceCents(int priceCents) {
        this.priceCents = priceCents;
        return this;
    }

    public ProductBuilder withStock(int stock) {
        this.stock = stock;
        return this;
    }

    public Product build() {
        return new Product(sku, name, priceCents, stock);
    }
}
