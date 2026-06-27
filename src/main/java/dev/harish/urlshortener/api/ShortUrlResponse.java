package dev.harish.urlshortener.api;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

public record ShortUrlResponse(
        @JsonProperty("long_url")
        String longUrl,
        @JsonProperty("short_code")
        String shortCode,
        @JsonProperty("short_url")
        String shortUrl,
        @JsonProperty("created_at")
        Instant createdAt,
        @JsonProperty("expires_at")
        Instant expiresAt
) {
}
