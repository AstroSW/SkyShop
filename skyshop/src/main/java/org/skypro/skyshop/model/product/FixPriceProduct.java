package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {
    private static final int price = 10000;

    public FixPriceProduct(String productName, UUID id) {
        super(productName, id);
    }

    @Override
    public String toString() {
        return getName() + ": фиксированная цена " + price + " р.";
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }
}
