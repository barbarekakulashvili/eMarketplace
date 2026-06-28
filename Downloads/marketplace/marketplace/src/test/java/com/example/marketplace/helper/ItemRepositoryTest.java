package com.example.marketplace.helper;

import com.example.marketplace.repository.ItemRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest
class ItemRepositoryTest {

    @Autowired
    private ItemRepository itemRepository;

    @MockitoBean
    private ItemRepository mockRepository;

    @Test
    void testContext() {
        assertNotNull(itemRepository);
    }

    @Test
    void testCount() {

        when(mockRepository.count()).thenReturn(5L);
        long count = mockRepository.count();
        assertEquals(5L, count);
        verify(mockRepository).count();
    }
}