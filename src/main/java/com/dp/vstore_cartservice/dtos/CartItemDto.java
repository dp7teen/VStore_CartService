package com.dp.vstore_cartservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CartItemDto {
    private long productId;
    private String productName;
    private Double productPrice;
    private Double rating;
}
