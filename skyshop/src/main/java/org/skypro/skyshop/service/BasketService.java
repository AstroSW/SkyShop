package org.skypro.skyshop.service;

import org.skypro.skyshop.model.basket.BasketItem;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BasketService {
    private final ProductBasket productBasket;
    private final StorageService storageService;

    public BasketService(ProductBasket productBasket, StorageService storageService) {
        this.productBasket = productBasket;
        this.storageService = storageService;
    }

    public void addProduct(UUID id) {
        if (storageService.getProductById(id).isEmpty()) {
            throw new NoSuchProductException();
        }
        productBasket.addProduct(id);
    }

    public UserBasket getUserBasket() {
        List<BasketItem> basketItemList = productBasket.getProductBasket().entrySet().stream()
                .map(m -> new BasketItem(storageService.getProductById(m.getKey()).orElseThrow(NoSuchProductException::new), m.getValue()))
                .collect(Collectors.toCollection(ArrayList::new));
        int total = basketItemList.stream()
                .mapToInt(m -> m.getProduct().getPrice() * m.getCount())
                .sum();
        return new UserBasket(basketItemList, total);
    }
}
