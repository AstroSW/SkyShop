package org.skypro.skyshop.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class SearchServiceTest {

    @Mock
    private StorageService storageService;

    @InjectMocks
    private SearchService searchService;

    Searchable s = new SimpleProduct("Сахар", 170, UUID.randomUUID());

    @Test
    public void testSearch_NoObjects() {
        Mockito.when(storageService.getSearchabls()).thenReturn(Collections.emptyList());
        List<Searchable> result = searchService.search("Хлеб");
        assertTrue(result.isEmpty());
    }

    @Test
    public void testSearch_NoObject() {
        Mockito.when(storageService.getSearchabls()).thenReturn(Collections.singletonList(s));
        List<Searchable> result = searchService.search("Хлеб");
        assertTrue(result.isEmpty());
    }

    @Test
    public void testSearch_Object() {
        Mockito.when(storageService.getSearchabls()).thenReturn(Collections.singletonList(s));
        List<Searchable> result = searchService.search("Сахар");
        Assertions.assertEquals(Collections.singletonList(s), result);
    }

}
