package edu.itc.shop.security;

import java.util.List;

import edu.itc.shop.service.ProductService;
import edu.itc.shop.web.ProductController;

import io.jsonwebtoken.JwtException;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpHeaders;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.security.test.web.servlet.response.SecurityMockMvcResultMatchers.authenticated;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Proves {@link JwtFilter} inside the real security chain. {@code authenticated()} comes from
 * spring-security-test and needs classic {@code MockMvc}, not {@code MockMvcTester}.
 */
@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, JwtFilter.class})
@ActiveProfiles("test")
class JwtFilterTest {

    @Autowired
    MockMvc mvc;

    @MockitoBean
    ProductService service;

    @MockitoBean
    JwtService jwt;

    @Test
    void noHeaderIs401AndNeverCallsTheJwtService() throws Exception {
        mvc.perform(get("/api/products"))
                .andExpect(status().isUnauthorized());

        verify(jwt, never()).parse(any());
    }

    @Test
    void aValidBearerTokenAuthenticatesTheUser() throws Exception {
        given(jwt.parse("good-token")).willReturn(new JwtClaims("alice", List.of("ROLE_USER")));

        mvc.perform(get("/api/products").header(HttpHeaders.AUTHORIZATION, "Bearer good-token"))
                .andExpect(status().isOk())
                .andExpect(authenticated().withUsername("alice"));
    }

    @Test
    void anExpiredBearerTokenIs401WithTheExceptionMessage() throws Exception {
        willThrow(new JwtException("expired")).given(jwt).parse("old-token");

        mvc.perform(get("/api/products").header(HttpHeaders.AUTHORIZATION, "Bearer old-token"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.detail").value("expired"));
    }
}
