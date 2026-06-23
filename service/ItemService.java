package com.example.marketplace.service;

import com.example.marketplace.entity.Item;
import com.example.marketplace.entity.User;
import com.example.marketplace.repository.ItemRepository;
import com.example.marketplace.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.UUID;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;

@Service
public class ItemService {

    @Autowired
    private ItemRepository repository;

    @Autowired
    private UserRepository userRepository;

    public Item create(
            UUID userId,
            String name,
            double price,
            String description,
            MultipartFile photo
    ) throws IOException {

        String fileName = System.currentTimeMillis() + "_" + photo.getOriginalFilename();

        Path path = Paths.get("uploads/" + fileName);

        Files.createDirectories(path.getParent());

        Files.write(path, photo.getBytes());

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found: " + userId));

        Item item = new Item();

        item.setName(name);
        item.setPrice(price);
        item.setDescription(description);
        item.setPhotoUrl("/uploads/" + fileName);
        item.setSubmissionTime(LocalDateTime.now());
        item.setUser(user);

        return repository.save(item);
    }

    public Page<Item> getAll(int page, String sort){

        Sort sorting;

        switch (sort) {
            case "dateAsc":
                sorting = Sort.by("submissionTime").ascending();
                break;

            case "priceAsc":
                sorting = Sort.by("price").ascending();
                break;

            case "priceDesc":
                sorting = Sort.by("price").descending();
                break;

            default:
                sorting = Sort.by("submissionTime").descending();
        }

        Pageable pageable = PageRequest.of(page, 6, sorting);

        return repository.findAll(pageable);
    }

    public Item getById(UUID id) {
        return repository.findById(id).orElse(null);
    }
}