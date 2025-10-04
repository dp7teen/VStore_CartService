package com.dp.vstore_cartservice.dtos;

import com.dp.vstore_cartservice.models.Cart;
import com.dp.vstore_cartservice.models.CartItem;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter @Setter
public class CartDto {
    private long userId;
    private long cartId;
    private Map<CartItemDto, Integer> items;

    public static CartDto from(Cart cart, Map<CartItemDto, Integer> dto) {
        CartDto cartDto = new CartDto();
        cartDto.userId = cart.getUserId();
        cartDto.cartId = cart.getId();
        cartDto.setItems(new HashMap<>());
        cartDto.getItems().putAll(dto);
        return cartDto;
    }
}
