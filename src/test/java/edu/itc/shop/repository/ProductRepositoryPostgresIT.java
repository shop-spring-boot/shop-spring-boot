package edu.itc.shop.repository;

import edu.itc.shop.domain.Product;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * The same derived query as {@code ProductRepositoryTest}, run on real PostgreSQL through
 * Testcontainers, plus a native {@code ILIKE} query that H2 cannot answer. Without Docker this
 * class is reported as skipped, not failed.
 */
@DataJpaTest
@Testcontainers(disabledWithoutDocker = true)
class ProductRepositoryPostgresIT {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:17-alpine");

    @Autowired
    ProductRepository repo;

    @Test
    void derivedQueryRunsOnRealPostgres() {
        repo.save(aProduct().withSku("KB-01").withName("Mechanical Keyboard").build());

        assertThat(repo.findByNameContainingIgnoreCase("KEYBOARD"))
                .extracting(Product::sku)
                .containsExactly("KB-01");
    }

    @Test
    void searchByPatternUsesPostgresIlike() {
        repo.save(aProduct().withSku("KB-01").withName("Mechanical Keyboard").build());
        repo.save(aProduct().withSku("MS-01").withName("Mouse").build());

        assertThat(repo.searchByPattern("%key%"))
                .extracting(Product::sku)
                .containsExactly("KB-01");
    }
}
