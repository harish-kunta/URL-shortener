package dev.harish.urlshortener.api;

import dev.harish.urlshortener.service.ShortUrlCreationResult;
import dev.harish.urlshortener.service.UrlShorteningService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/short-urls")
public class ShortUrlController {
    private final UrlShorteningService urlShorteningService;

    public ShortUrlController(UrlShorteningService urlShorteningService) {
        this.urlShorteningService = urlShorteningService;
    }

    @PostMapping
    public ResponseEntity<ShortUrlResponse> createShortUrl(@Valid @RequestBody CreateShortUrlRequest request) {
        ShortUrlCreationResult result = urlShorteningService.shorten(request.longUrl());
        ShortUrlResponse response = new ShortUrlResponse(
                result.longUrl(),
                result.shortCode(),
                "https://sho.rt/" + result.shortCode(),
                null,
                null
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
