package com.theBinaryCafe.theBinaryCafeShop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@Table(name = "orders")
public class Order {
    @Id @Column(length = 36) private String id = UUID.randomUUID().toString();
    @Column(name = "user_id", nullable = false, length = 36) private String userId;
    @Column(name = "coffee_type", nullable = false, length = 40) private String coffeeType;
    @Column(name = "music_mood", nullable = false, length = 40) private String musicMood;
    @Column(name = "playlist_id", nullable = false, length = 40) private String playlistId;
    @Column(nullable = false, length = 20) private String status = "PLACED";
    @Column(name = "created_at", nullable = false) private Instant createdAt = Instant.now();

    public Order() {}
    public Order(String userId, String coffeeType, String musicMood, String playlistId) {
        this.userId = userId; this.coffeeType = coffeeType; this.musicMood = musicMood; this.playlistId = playlistId;
    }
    public String getId() { return id; }
}