package org.skypro.skyshop.controller;

import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.exception.ShopError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ShopControllerAdvice {
    @ExceptionHandler(NoSuchProductException.class)
    public ResponseEntity<ShopError> hendlerNoSuchProductException(NoSuchProductException e) {
        ShopError shopError = new ShopError("NO_SUCH_PRODUCT_ID", "Продукта с таким ID нет");
        return new ResponseEntity<ShopError>(shopError, HttpStatus.NOT_FOUND);
    }
}
