package dev.harish.urlshortener.service;

import org.springframework.stereotype.Service;

@Service
public class SimpleUrlShorteningService implements UrlShorteningService {
    private final ShortCodeGenerator shortCodeGenerator;

    public SimpleUrlShorteningService(ShortCodeGenerator shortCodeGenerator) {
        this.shortCodeGenerator = shortCodeGenerator;
    }

    @Override
    public ShortUrlCreationResult shorten(String longUrl) {
        String shortCode = shortCodeGenerator.nextShortCode();
        return new ShortUrlCreationResult(longUrl, shortCode);
    }
}
