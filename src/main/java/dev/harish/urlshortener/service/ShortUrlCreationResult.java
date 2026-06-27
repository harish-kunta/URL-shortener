package dev.harish.urlshortener.service;

public record ShortUrlCreationResult(
        String longUrl,
        String shortCode
) {
}
