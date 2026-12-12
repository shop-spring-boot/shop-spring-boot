package edu.itc.shop.repository;

import edu.itc.shop.domain.Product;

import jakarta.persistence.PersistenceException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import static edu.itc.shop.testing.ProductBuilder.aProduct;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@ActiveProfiles("test")
class ProductRepositoryTest {

    @Autowired
    TestEntityManager em;

    @Autowired
    ProductRepository repo;

    @Test
    void findsByNameIgnoringCase() {
        em.persist(aProduct().withSku("KB-01").withName("Mechanical Keyboard").build());
        em.persist(aProduct().withSku("MS-01").withName("Mouse").build());
        em.flush();
        em.clear();

        assertThat(repo.findByNameContainingIgnoreCase("KEYBOARD"))
                .extracting(Product::sku)
                .containsExactly("KB-01");
    }

    @Test
    void findBySkuIsEmptyWhenNoProductMatches() {
        em.persist(aProduct().withSku("KB-01").withName("Mechanical Keyboard").build());
        em.flush();
        em.clear();

        assertThat(repo.findBySku("nope")).isEmpty();
    }

    @Test
    void aSecondProductWithTheSameSkuIsRejected() {
        em.persistAndFlush(aProduct().withSku("KB-01").build());

        assertThatThrownBy(() -> em.persistAndFlush(aProduct().withSku("KB-01").build()))
                .isInstanceOf(PersistenceException.class);
    }
}
