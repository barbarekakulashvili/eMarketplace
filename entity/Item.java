package com.example.marketplace.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private Double price;

    private String description;

    private String photoUrl;

    private LocalDateTime submissionTime;

    private Instant createdAt;

    @ManyToOne
    private User user;

    @PrePersist
    public void prePersist() {
        createdAt = Instant.now();
    }
}