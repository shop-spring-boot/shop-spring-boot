package edu.itc.shop.e2e;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import edu.itc.shop.repository.ProductRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static edu.itc.shop.testing.ProductBuilder.aProduct;

/**
 * Drives the real, rendered product page ({@code /products/{sku}}) in a headless Chromium browser,
 * started by the embedded server on a random port.
 *
 * <p>Excluded from the default build by the {@code excludedGroups} property in {@code pom.xml}.
 * Run it on its own with:
 * <pre>{@code ./mvnw test -Dtest=ProductPageE2E -DexcludedGroups=}</pre>
 *
 * <p>The browser itself has to be downloaded once, before the first run:
 * <pre>{@code ./mvnw exec:java -Dexec.mainClass=com.microsoft.playwright.CLI -Dexec.args="install chromium"}</pre>
 */
@Tag("e2e")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class ProductPageE2E {

    @LocalServerPort
    int port;

    @Autowired
    ProductRepository products;

    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeEach
    void seedAProductAndOpenABrowser() {
        // The product page reads straight from the repository: it never calls the price API,
        // so there is nothing to start or stub besides the product itself.
        products.save(aProduct()
                .withSku("KB-01")
                .withName("Mechanical Keyboard")
                .withPriceCents(4990)
                .withStock(5)
                .build());

        playwright = Playwright.create();
        browser = playwright.chromium().launch();
        page = browser.newPage();
    }

    @AfterEach
    void closeTheBrowser() {
        browser.close();
        playwright.close();
    }

    @Test
    void showsTheProductAndCountsAddToCartClicks() {
        page.navigate("http://localhost:" + port + "/products/KB-01");

        assertThat(page.getByRole(AriaRole.HEADING)).hasText("Mechanical Keyboard");
        assertThat(page.getByTestId("sku")).hasText("KB-01");
        assertThat(page.getByTestId("price")).hasText("49,90 €");
        assertThat(page.getByTestId("cart-count")).hasText("0");

        page.getByTestId("add-to-cart").click();

        assertThat(page.getByTestId("cart-count")).hasText("1");
    }
}
