package dev.harish.urlshortener.service;

public interface UrlShorteningService {
    ShortUrlCreationResult shorten(String longUrl);
}
