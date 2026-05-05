package com.example.historyservice.model;

import java.time.Instant;

public record AlertDto(Long cityId, String type, String message, Instant timestamp) {
}


