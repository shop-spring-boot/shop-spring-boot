package edu.itc.shop.web;

import java.net.URI;
import java.util.List;

import edu.itc.shop.domain.Money;
import edu.itc.shop.security.JwtService;
import edu.itc.shop.service.PriceClient;
import edu.itc.shop.web.dto.ProductDto;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.TestRestTemplate;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;

/**
 * A full-stack test on a random port, with H2 (the "test" profile). {@link PriceClient} is mocked:
 * this IT is not about the external price API, which {@code PriceClientTest} already covers.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestRestTemplate
@ActiveProfiles("test")
class ProductApiIT {

    @Autowired
    TestRestTemplate rest;

    @Autowired
    JwtService jwt;

    @MockitoBean
    PriceClient priceClient;

    @Test
    void creatingAProductRoundTripsThroughTheApi() {
        given(priceClient.currentPrice(anyString())).willReturn(Money.of("49.90"));
        HttpHeaders headers = adminHeaders();
        HttpEntity<String> request = new HttpEntity<>("""
                {"sku": "HS-01", "name": "Headset"}
                """, headers);

        ResponseEntity<ProductDto> created = rest.postForEntity("/api/products", request, ProductDto.class);

        assertThat(created.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        URI location = created.getHeaders().getLocation();
        assertThat(location).isNotNull();

        ResponseEntity<ProductDto> fetched =
                rest.exchange(location, HttpMethod.GET, new HttpEntity<>(headers), ProductDto.class);

        assertThat(fetched.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(fetched.getBody().name()).isEqualTo("Headset");
    }

    @Test
    void unknownProductIs404WithAProblemDetail() {
        HttpEntity<Void> request = new HttpEntity<>(userHeaders());

        ResponseEntity<ProblemDetail> response =
                rest.exchange("/api/products/999", HttpMethod.GET, request, ProblemDetail.class);

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody().getDetail()).isEqualTo("Product 999 not found");
    }

    private HttpHeaders adminHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwt.issue("admin", List.of("ROLE_ADMIN")));
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    private HttpHeaders userHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(jwt.issue("alice", List.of("ROLE_USER")));
        return headers;
    }
}
