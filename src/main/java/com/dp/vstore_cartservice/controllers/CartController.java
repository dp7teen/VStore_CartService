package com.dp.vstore_cartservice.controllers;

import com.dp.vstore_cartservice.dtos.CartDto;
import com.dp.vstore_cartservice.exceptions.CartNotAvailableException;
import com.dp.vstore_cartservice.exceptions.NothingToRemoveException;
import com.dp.vstore_cartservice.services.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    public ResponseEntity<String> addItem(@RequestParam(name = "userid") Long userid,
                                          @RequestParam(name = "productid") Long productId,
                                          @RequestParam(name = "quantity") Integer quantity) throws Exception {
        return new ResponseEntity<>(
                cartService.addItem(userid, productId, quantity),
                HttpStatus.CREATED
        );
    }

    @DeleteMapping
    public ResponseEntity<String> removeItem(@RequestParam(name = "userid") Long userid,
                                             @RequestParam(name = "productid") Long productId) throws NothingToRemoveException {
        return new ResponseEntity<>(
                cartService.removeItem(userid, productId),
                HttpStatus.OK
        );
    }

    @PutMapping
    public ResponseEntity<String> updateQuantity(@RequestParam(name = "userid") Long userId,
                                                 @RequestParam(name = "productid") Long productId,
                                                 @RequestParam(name = "quantity") Integer quantity) throws CartNotAvailableException {
        return new ResponseEntity<>(
                cartService.updateQuantity(userId, productId, quantity),
                HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<CartDto> showCart(@RequestParam(name = "userid") Long userId) throws Exception {
        return new ResponseEntity<>(cartService.showCart(userId), HttpStatus.OK);
    }
}
