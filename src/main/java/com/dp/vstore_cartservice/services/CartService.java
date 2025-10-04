package com.dp.vstore_cartservice.services;

import com.dp.vstore_cartservice.dtos.CartDto;
import com.dp.vstore_cartservice.exceptions.CartNotAvailableException;
import com.dp.vstore_cartservice.exceptions.NothingToRemoveException;
import org.springframework.stereotype.Service;

@Service
public interface CartService {

    String addItem(long userId, long productId, int quantity) throws Exception;

    String removeItem(long userId, long productId) throws NothingToRemoveException;

    String updateQuantity(long userId, long productId, int quantity) throws CartNotAvailableException;

    CartDto showCart(Long userid) throws Exception;

}
