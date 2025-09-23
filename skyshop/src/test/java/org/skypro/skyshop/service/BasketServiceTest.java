package org.skypro.skyshop.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.basket.ProductBasket;
import org.skypro.skyshop.model.basket.UserBasket;
import org.skypro.skyshop.model.exception.NoSuchProductException;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {

    @Mock
    private StorageService storageService;

    @Mock
    private ProductBasket productBasket;

    @InjectMocks
    BasketService basketService;

    @Test
    public void getProductById_NoOjects() {
        UUID z = UUID.randomUUID();
        Mockito.when(storageService.getProductById(z)).thenReturn(Optional.empty());
        NoSuchProductException e = assertThrows(NoSuchProductException.class, () -> basketService.addProduct(z));
        assertNotNull(e);
    }

    @Test
    public void addProduct_ProductBasketAddProductTime() {
        UUID z = UUID.randomUUID();
        Product mockProduct = Mockito.mock(Product.class);
        Mockito.when(storageService.getProductById(z)).thenReturn(Optional.of(mockProduct));
        basketService.addProduct(z);
        Mockito.verify(productBasket).addProduct(z);
    }

    @Test
    public void getProductBasket_ProductBasketIsEmpty() {
        Mockito.when(productBasket.getProductBasket()).thenReturn(Collections.emptyMap());
        UserBasket result = basketService.getUserBasket();
        assertTrue(result.getUserBasket().isEmpty());
    }

    @Test
    public void getProductBasket_ProductBasketFull() {
        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        Product product1 = new SimpleProduct("Бананы", 120, id1);
        Product product2 = new DiscountedProduct("Яблоки", 100, 10, id2);
        Map<UUID, Integer> basketMap = new HashMap<>();
        basketMap.put(id1, 1);
        basketMap.put(id2, 2);

        Mockito.when(productBasket.getProductBasket()).thenReturn(basketMap);
        Mockito.when(storageService.getProductById(id1)).thenReturn(Optional.of(product1));
        Mockito.when(storageService.getProductById(id2)).thenReturn(Optional.of(product2));

        UserBasket result = basketService.getUserBasket();

        assertNotNull(result);
        assertEquals(2, result.getUserBasket().size());
        assertEquals(300, result.getTotal());
    }
}