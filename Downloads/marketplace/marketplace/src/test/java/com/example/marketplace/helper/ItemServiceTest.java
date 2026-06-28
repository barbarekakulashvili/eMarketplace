package com.example.marketplace.helper;

import com.example.marketplace.entity.Item;
import com.example.marketplace.entity.User;
import com.example.marketplace.repository.ItemRepository;
import com.example.marketplace.repository.UserRepository;
import com.example.marketplace.service.ItemService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @Mock
    private UserRepository userRepository;

    @Spy
    @InjectMocks
    private ItemService itemService;

    @Test
    void testCreate() throws Exception {
        UUID id = UUID.randomUUID();
        User user = new User();
        user.setId(id);
        MultipartFile image = mock(MultipartFile.class);
        when(image.getOriginalFilename()).thenReturn("test.png");
        when(image.getBytes()).thenReturn(new byte[]{1, 2, 3});
        when(userRepository.findById(id)).thenReturn(Optional.of(user));
        Item item = new Item();
        item.setName("SchoolBag");
        item.setPrice(100.00);
        when(itemRepository.save(any(Item.class))).thenReturn(item);
        Item result = itemService.create(id, "SchoolBag", 100, "desc", image);
        assertNotNull(result);
        assertEquals("SchoolBag", result.getName());
        assertEquals(100, result.getPrice());
        verify(userRepository).findById(id);
        verify(itemRepository).save(any(Item.class));
    }

    @Test
    void createWithoutUser() {
        UUID id = UUID.randomUUID();
        MultipartFile image = mock(MultipartFile.class);
        when(userRepository.findById(id)).thenThrow(new RuntimeException("User not found"));
        RuntimeException exception = assertThrows(RuntimeException.class, () -> itemService.create(id, "SchoolBag", 100, "desc", image));
        assertTrue(exception.getMessage().contains("User not found"));
    }

    @Test
    void getAllItems() {
        Item item = new Item();
        item.setName("Laptop");
        Page<Item> page = new PageImpl<>(List.of(item));
        when(itemRepository.findAll(any(Pageable.class))).thenReturn(page);
        Page<Item> result = itemService.getAll(0, "dateDesc");
        assertEquals(1, result.getContent().size());
        assertEquals("Laptop", result.getContent().get(0).getName());
        verify(itemRepository).findAll(any(Pageable.class));
    }

    @Test
    void getItemById() {
        UUID id = UUID.randomUUID();
        Item item = new Item();
        item.setName("Book");
        when(itemRepository.findById(id)).thenReturn(Optional.of(item));
        Item result = itemService.getById(id);
        assertNotNull(result);
        assertEquals("Book", result.getName());
        verify(itemRepository).findById(id);
    }

    @Test
    void itemNotFound() {
        UUID id = UUID.randomUUID();
        when(itemRepository.findById(id)).thenReturn(Optional.empty());
        Item result = itemService.getById(id);
        assertNull(result);
        verify(itemRepository).findById(id);
    }
}