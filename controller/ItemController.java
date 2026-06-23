package com.example.marketplace.controller;

import com.example.marketplace.entity.Item;
import com.example.marketplace.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@RestController
@CrossOrigin("*")
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping(consumes = "multipart/form-data")
    public Item createItem(
            @RequestParam String userId,
            @RequestParam String name,
            @RequestParam double price,
            @RequestParam String description,
            @RequestParam MultipartFile photo
    ) throws IOException {

        try {
            return itemService.create(
                    UUID.fromString(userId),
                    name,
                    price,
                    description,
                    photo
            );
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }
    @GetMapping
    public Page<Item> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "dateDesc") String sort
    ) {
        return itemService.getAll(page, sort);
    }

    @GetMapping("/{id}")
    public Item getById(
            @PathVariable UUID id
    ) {

        return itemService.getById(id);
    }


}