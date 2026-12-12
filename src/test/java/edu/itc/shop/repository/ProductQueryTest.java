package edu.itc.shop.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import static org.assertj.core.api.Assertions.assertThat;

/** Drives its data from a SQL fixture instead of {@code TestEntityManager}; no test depends on another's data. */
@DataJpaTest
@ActiveProfiles("test")
@Sql("/fixtures/products.sql")
class ProductQueryTest {

    @Autowired
    ProductRepository repo;

    @Test
    void countsProductsCheaperThanAGivenPrice() {
        assertThat(repo.countByPriceCentsLessThan(2000)).isEqualTo(2);
    }
}
