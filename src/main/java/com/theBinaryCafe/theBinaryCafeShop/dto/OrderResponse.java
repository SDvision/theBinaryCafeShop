package com.theBinaryCafe.theBinaryCafeShop.dto;

import java.time.Instant;

public record OrderResponse(
    String id,
    String coffeeType,
    String musicMood,
    String playlistId,
    String status,
    Instant createdAt
) {}