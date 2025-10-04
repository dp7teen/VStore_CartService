package com.dp.vstore_cartservice.controllerAdvices;

import com.dp.vstore_cartservice.exceptions.CartNotAvailableException;
import com.dp.vstore_cartservice.exceptions.NothingToRemoveException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<Map<String, String>> handle(String message, HttpStatus status) {
        Map<String, String> map = new HashMap<>();
        map.put("message", message);
        return new ResponseEntity<>(map, status);
    }

    @ExceptionHandler(CartNotAvailableException.class)
    public ResponseEntity<Map<String, String>> handleException(CartNotAvailableException ex) {
        return handle(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(NothingToRemoveException.class)
    public ResponseEntity<Map<String, String>> handleException(NothingToRemoveException ex) {
        return handle(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception ex) {
        return handle(ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
