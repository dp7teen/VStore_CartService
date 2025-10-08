package com.dp.vstore_cartservice.controllers;

import com.dp.vstore_cartservice.dtos.CartDto;
import com.dp.vstore_cartservice.exceptions.CartNotAvailableException;
import com.dp.vstore_cartservice.exceptions.NothingToRemoveException;
import com.dp.vstore_cartservice.security.UserPrincipal;
import com.dp.vstore_cartservice.services.CartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    private Long getUserIdFromContext() {
        UserPrincipal details = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return Long.parseLong(details.id());
    }

    @PostMapping
    public ResponseEntity<String> addItem(@RequestParam(name = "productid") Long productId,
                                          @RequestParam(name = "quantity") Integer quantity) throws Exception {

        Long userid = getUserIdFromContext();
        return new ResponseEntity<>(
                cartService.addItem(userid, productId, quantity),
                HttpStatus.CREATED
        );
    }

    @DeleteMapping
    public ResponseEntity<String> removeItem(@RequestParam(name = "productid") Long productId) throws NothingToRemoveException {
        Long userid = getUserIdFromContext();
        return new ResponseEntity<>(
                cartService.removeItem(userid, productId),
                HttpStatus.OK
        );
    }

    @PutMapping
    public ResponseEntity<String> updateQuantity(@RequestParam(name = "productid") Long productId,
                                                 @RequestParam(name = "quantity") Integer quantity) throws CartNotAvailableException {
        Long userId = getUserIdFromContext();
        return new ResponseEntity<>(
                cartService.updateQuantity(userId, productId, quantity),
                HttpStatus.OK
        );
    }

    @GetMapping
    public ResponseEntity<CartDto> showCart() throws Exception {
        Long userId = getUserIdFromContext();
        return new ResponseEntity<>(cartService.showCart(userId), HttpStatus.OK);
    }
}
