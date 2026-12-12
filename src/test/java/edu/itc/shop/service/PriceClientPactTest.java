package edu.itc.shop.service;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider;
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.V4Pact;
import au.com.dius.pact.core.model.annotations.Pact;

import edu.itc.shop.domain.Money;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.web.client.RestClient;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * A consumer-driven contract for {@code GET /prices/{sku}}, the only request {@link PriceClient}
 * ever makes of the external price API.
 *
 * <p>The pact body lists only the two fields {@link PriceClient} actually reads from the response,
 * {@code amount} and {@code currency} (both as type matchers, not literal values, so the provider
 * stays free to return any valid price). The real API also returns {@code sku}, but the client
 * ignores it, so the contract does not ask the provider to keep sending it.
 *
 * <p>Running this test produces {@code target/pacts/shop-price-api.json} (consumer "shop",
 * provider "price-api"), which the price-api team can verify against their own implementation.
 */
@ExtendWith(PactConsumerTestExt.class)
@PactTestFor(providerName = "price-api")
class PriceClientPactTest {

    @Pact(consumer = "shop")
    V4Pact priceIsReturnedForAKnownSku(PactDslWithProvider builder) {
        return builder
                .given("a price exists for KB-01")
                .uponReceiving("a request for the current price of KB-01")
                .path("/prices/KB-01")
                .method("GET")
                .willRespondWith()
                .status(200)
                .body(new PactDslJsonBody()
                        .decimalType("amount", 49.90)
                        .stringType("currency", "EUR"))
                .toPact(V4Pact.class);
    }

    @Test
    @PactTestFor(pactMethod = "priceIsReturnedForAKnownSku")
    void parsesThePriceFromTheProvider(MockServer mockServer) {
        PriceClient client = new PriceClient(RestClient.create(mockServer.getUrl()));

        Money price = client.currentPrice("KB-01");

        assertThat(price).isEqualTo(Money.of("49.90"));
    }
}
