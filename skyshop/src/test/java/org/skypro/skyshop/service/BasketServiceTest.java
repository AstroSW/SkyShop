package org.skypro.skyshop.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.exception.NoSuchProductException;

import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class BasketServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    BasketService basketService;

    @Test
    public void getProductById_NoOjects(){
        UUID z = UUID.randomUUID();
        Mockito.when(storageService.getProductById(z)).thenReturn(null);
        //NoSuchProductException result = basketService.addProduct(z);
        //Assertions.assertEquals(new NoSuchProductException, basketService.addProduct(z));
        //Assertions.assertEquals(Assertions.assertThrows(NoSuchProductException.class), basketService.addProduct(z));
        //Assertions.assertThrows(result.getClass(NoSuchProductException));
    }
}
