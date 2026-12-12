package edu.itc.shop.testing;

import edu.itc.shop.domain.Product;

import static edu.itc.shop.testing.ProductBuilder.aProduct;

/**
 * An object mother for the products used across several tests, so the same fixture is not
 * rebuilt by hand everywhere.
 */
public final class Products {

    private Products() {
    }

    public static Product keyboard() {
        return aProduct()
                .withSku("KB-01")
                .withName("Mechanical Keyboard")
                .withPriceCents(4990)
                .withStock(5)
                .build();
    }

    public static Product soldOutMouse() {
        return aProduct()
                .withSku("MS-01")
                .withName("Mouse")
                .withPriceCents(1990)
                .withStock(0)
                .build();
    }
}
