package com.example.getshortlink.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@FieldDefaults(level = AccessLevel.PRIVATE)
@Builder
@Entity
public class UrlEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false, length = 2048)
    String originalUrl;

    @Column(unique = true, length = 16)
    String shortCode;

    @Column(nullable = false)
    LocalDateTime createdAt;
    LocalDateTime expiresAt;
}

