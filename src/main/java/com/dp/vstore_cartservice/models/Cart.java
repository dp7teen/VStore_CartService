package com.dp.vstore_cartservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity(name = "carts")
@Getter @Setter
public class Cart extends BaseModel {
    private Long userId;
    @OneToMany(mappedBy = "cart")
    private List<CartItem> items;
}
