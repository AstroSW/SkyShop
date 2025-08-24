package org.skypro.skyshop.model.basket;

import java.util.List;

public final class UserBasket {
    private final List<BasketItem> basketItems;
    private final int total;

    public UserBasket(List<BasketItem> basketItems, int total) {
        this.basketItems = basketItems;
        this.total = total;
    }

    public int getTotal() {
        return total;
    }

    public List<BasketItem> getUserBasket() {
        return basketItems;
    }

    @Override
    public String toString() {
        return "Сумма корзины: " + total + " " + basketItems;
    }
}