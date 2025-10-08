package com.dp.vstore_cartservice.services;

import com.dp.vstore_cartservice.dtos.CartDto;
import com.dp.vstore_cartservice.dtos.CartItemDto;
import com.dp.vstore_cartservice.dtos.ProductDto;
import com.dp.vstore_cartservice.exceptions.CartNotAvailableException;
import com.dp.vstore_cartservice.exceptions.NothingToRemoveException;
import com.dp.vstore_cartservice.exceptions.ProductNotAvailableToAddException;
import com.dp.vstore_cartservice.models.Cart;
import com.dp.vstore_cartservice.models.CartItem;
import com.dp.vstore_cartservice.repositories.CartItemRepository;
import com.dp.vstore_cartservice.repositories.CartRepository;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartServiceImpl implements CartService {
    private final CartRepository cartRepository;
    private final ProductClient productClient;
    private final CartItemRepository cartItemRepository;

    public CartServiceImpl(CartRepository cartRepository, ProductClient productClient,
                           CartItemRepository cartItemRepository) {
        this.cartRepository = cartRepository;
        this.productClient = productClient;
        this.cartItemRepository = cartItemRepository;
    }

    private Optional<Cart> findByUserId(Long userId) {
        return cartRepository.findByUserId(userId);
    }

    @Override
    public String addItem(long userId, long productId, int quantity) throws Exception {
        Optional<Cart> optionalCart = cartRepository.findByUserId(userId);
        if (!productClient.checkProductAvailability(productId, quantity)) {
            throw new ProductNotAvailableToAddException(String.format(
                    "For product : %S, the required quantity %s is not available.",
                    productId, quantity
            ));
        }
        Cart cart = null;
        CartItem cartItem = new CartItem();
        if (optionalCart.isPresent()) {
            cart = optionalCart.get();
            cartItem.setProductId(productId);
            cartItem.setQuantity(quantity);
            cartItem.setCart(optionalCart.get());
            cartItemRepository.save(cartItem);

            cart.setLastModifiedAt(new Date());
            cart.getItems().add(cartItem);
            cartRepository.save(cart);
        }
        else {
            cart = new Cart();
            cart.setUserId(userId);
            cart.setItems(new ArrayList<>());
            cartRepository.save(cart);

            cartItem.setProductId(productId);
            cartItem.setQuantity(quantity);
            cartItem.setCart(cart);
            cartItemRepository.save(cartItem);

            cart.getItems().add(cartItem);
            cartRepository.save(cart);
        }
        return String.format("Successfully added %s", productId);
    }

    @Override
    public String removeItem(long userId, long productId) throws NothingToRemoveException {
        Optional<Cart> optionalCart = cartRepository.findByUserId(userId);
        if (optionalCart.isEmpty()) {
            throw new NothingToRemoveException("Nothing to remove in cart!");
        }
        Cart cart = optionalCart.get();
        for (CartItem cartItem : cart.getItems()) {
            if (cartItem.getProductId() == productId) {
                cart.getItems().remove(cartItem);
                cartItemRepository.delete(cartItem);
                cartRepository.save(cart);
                return String.format("Successfully removed %s", productId);
            }
        }
        return "Nothing to remove in cart!";
    }

    @Override
    public String updateQuantity(long userId, long productId, int quantity) throws CartNotAvailableException {
        Optional<Cart> optionalCart = cartRepository.findByUserId(userId);
        if (optionalCart.isEmpty()) {
            throw new CartNotAvailableException("Cart Not Found!");
        }
        Cart cart = optionalCart.get();
        for (CartItem cartItem : cart.getItems()) {
            if (cartItem.getProductId() == productId) {
                cartItem.setQuantity(quantity);
                cartRepository.save(cart);
                cartItemRepository.save(cartItem);
                return String.format("Successfully updated %s", productId);
            }
        }
        return String.format("Product %s Not Found!", productId);
    }

    @Override
    public CartDto showCart(Long userId) throws Exception {
        Optional<Cart> optionalCart = cartRepository.findByUserId(userId);
        if (optionalCart.isEmpty()) {
            Cart cart = createCart(userId);
            return CartDto.from(cart, new ArrayList<>());
        }
        Cart cart = optionalCart.get();
        if (cart.getItems().isEmpty()) {
            return CartDto.from(cart, new ArrayList<>());
        }
        else {
            List<ProductDto> dtos = new ArrayList<>();
            for (CartItem cartItem : cart.getItems()) {
                CartItemDto dto = productClient.getProduct(cartItem.getProductId());
                dtos.add(new ProductDto(dto, cartItem.getQuantity()));
            }
            return CartDto.from(cart, dtos);
        }
    }

    private Cart createCart(Long userId) {
        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setItems(new ArrayList<>());
        return cartRepository.save(cart);
    }
}
