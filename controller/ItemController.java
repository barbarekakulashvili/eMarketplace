package com.example.marketplace.controller;

import com.example.marketplace.entity.Item;
import com.example.marketplace.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@CrossOrigin
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @PostMapping
    public Item createItem(

    @RequestParam String name,
    @RequestParam double price,
    @RequestParam String description,
    @RequestParam MultipartFile photo

    ) throws IOException {
        return itemService.create(name, price, description, photo);
    }

    @GetMapping
    public Object getAll(@RequestParam int page) {
        return itemService.getAll(page);
    }

    @GetMapping("/{id}")
    public Item getById(@PathVariable Long id) {
        return itemService.getById(id);
    }
}