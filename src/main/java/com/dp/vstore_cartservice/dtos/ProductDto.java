package com.dp.vstore_cartservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProductDto {
    private CartItemDto product;
    private int quantity;

    public ProductDto(CartItemDto cartItemDto, int quantity) {
        this.product = cartItemDto;
        this.quantity = quantity;
    }
}
