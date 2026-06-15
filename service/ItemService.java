package com.example.marketplace.service;

import com.example.marketplace.entity.Item;
import com.example.marketplace.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;

@Service
public class ItemService {

    @Autowired
    private ItemRepository repository;

    public Item create(String name, double price, String description, MultipartFile photo) throws IOException {

        String fileName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();

        Path path = Paths.get("uploads/" + fileName);
        Files.createDirectories(path.getParent());
        Files.write(path, photo.getBytes());

        Item item = new Item();
        item.setName(name);
        item.setPrice(price);
        item.setDescription(description);
        item.setPhotoUrl("/uploads/" + fileName);
        item.setSubmissionTime(LocalDateTime.now());

        return repository.save(item);
    }

    public Page<Item> getAll(int page) {

        Pageable pageable = PageRequest.of(page, 6, Sort.by("submissionTime").descending());

        return repository.findAll(pageable);
    }

    public Item getById(Long id) {
        return repository.findById(id).orElse(null);
    }
}