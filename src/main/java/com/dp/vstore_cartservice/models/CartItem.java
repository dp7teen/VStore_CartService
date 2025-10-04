package com.dp.vstore_cartservice.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity(name = "cart_items")
@Getter
@Setter
public class CartItem extends BaseModel {
    private Long productId;
    private Integer quantity;

    @ManyToOne(cascade = {CascadeType.PERSIST})
    private Cart cart;
}
