package dev.harish.urlshortener.api;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateShortUrlRequest(
        @JsonProperty("long_url")
        @NotBlank
        @Size(max = 128)
        String longUrl
) {
}
