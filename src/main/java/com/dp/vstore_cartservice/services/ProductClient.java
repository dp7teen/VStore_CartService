package com.dp.vstore_cartservice.services;

import com.dp.vstore_cartservice.dtos.CartItemDto;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
@Service
public class ProductClient {
    private final RestTemplate restTemplate;

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    private HttpHeaders getHttpHeaders() {
        HttpHeaders headers = new HttpHeaders();
        String token = (String) SecurityContextHolder.getContext().getAuthentication().getCredentials();
        log.info("token : " + token);
        headers.set("Authorization", token);
        return headers;
    }

    @Cacheable(value = "products", key = "#productId")
    public CartItemDto getProduct(Long productId) throws Exception {
        String url = "http://product-service:9091/api/products/" + productId;
        HttpEntity<?> entity = new HttpEntity<>(getHttpHeaders());
        return restTemplate.exchange(url, HttpMethod.GET, entity, CartItemDto.class).getBody();
    }

    public Boolean checkProductAvailability(Long productId, int quantity) throws Exception {
        String url = "http://product-service:9091/api/products/stock/" + productId;
        HttpEntity<?> entity = new HttpEntity<>(getHttpHeaders());
        Map<String, Integer> availability = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class).getBody();
        return  availability.get("stock") >= quantity;
    }
}
