package com.dp.vstore_cartservice.services;

import com.dp.vstore_cartservice.dtos.CartItemDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class ProductClient {
    private final RestTemplate restTemplate;

    public ProductClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }


    public CartItemDto getProduct(Long productId) throws Exception {
        String url = "http://localhost:9091/api/products/" + productId;

        return restTemplate.getForObject(url, CartItemDto.class);
    }

    public Boolean checkProductAvailability(Long productId, int quantity) throws Exception {
        String url = "http://localhost:9091/api/products/stock/" + productId;

        Map<String, Integer> availability = restTemplate.getForObject(url, Map.class);
        return  availability.get("stock") >= quantity;
    }
}
